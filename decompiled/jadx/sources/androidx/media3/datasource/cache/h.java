package androidx.media3.datasource.cache;

import android.os.ConditionVariable;
import androidx.media3.datasource.cache.Cache;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import y0.n;

/* loaded from: classes.dex */
public final class h implements Cache {

    /* renamed from: l, reason: collision with root package name */
    private static final HashSet f6034l = new HashSet();
    private final File a;

    /* renamed from: b, reason: collision with root package name */
    private final b f6035b;

    /* renamed from: c, reason: collision with root package name */
    private final f f6036c;

    /* renamed from: d, reason: collision with root package name */
    private final d f6037d;

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f6038e;

    /* renamed from: f, reason: collision with root package name */
    private final Random f6039f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f6040g;

    /* renamed from: h, reason: collision with root package name */
    private long f6041h;

    /* renamed from: i, reason: collision with root package name */
    private long f6042i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6043j;

    /* renamed from: k, reason: collision with root package name */
    private Cache.CacheException f6044k;

    /* loaded from: classes.dex */
    class a extends Thread {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ConditionVariable f6045b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f6045b = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (h.this) {
                this.f6045b.open();
                h.this.p();
                h.this.f6035b.e();
            }
        }
    }

    public h(File file, b bVar, a1.a aVar) {
        this(file, bVar, aVar, null, false, false);
    }

    public h(File file, b bVar, a1.a aVar, byte[] bArr, boolean z4, boolean z5) {
        this(file, bVar, new f(aVar, file, bArr, z4, z5), (aVar == null || z5) ? null : new d(aVar));
    }

    h(File file, b bVar, f fVar, d dVar) {
        if (!s(file)) {
            throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file);
        }
        this.a = file;
        this.f6035b = bVar;
        this.f6036c = fVar;
        this.f6037d = dVar;
        this.f6038e = new HashMap();
        this.f6039f = new Random();
        this.f6040g = bVar.b();
        this.f6041h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
        conditionVariable.block();
    }

    private void k(i iVar) {
        this.f6036c.k(iVar.f8751b).a(iVar);
        this.f6042i += iVar.f8753d;
        t(iVar);
    }

    private static void m(File file) {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = "Failed to create cache directory: " + file;
        n.c("SimpleCache", str);
        throw new Cache.CacheException(str);
    }

    private static long n(File file) {
        long nextLong = new SecureRandom().nextLong();
        long abs = nextLong == Long.MIN_VALUE ? 0L : Math.abs(nextLong);
        File file2 = new File(file, Long.toString(abs, 16) + ".uid");
        if (file2.createNewFile()) {
            return abs;
        }
        throw new IOException("Failed to create UID file: " + file2);
    }

    private i o(String str, long j2, long j4) {
        i d3;
        e f4 = this.f6036c.f(str);
        if (f4 == null) {
            return i.h(str, j2, j4);
        }
        while (true) {
            d3 = f4.d(j2, j4);
            if (!d3.f8754e || ((File) y0.a.e(d3.f8755f)).length() == d3.f8753d) {
                break;
            }
            y();
        }
        return d3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        if (!this.a.exists()) {
            try {
                m(this.a);
            } catch (Cache.CacheException e4) {
                this.f6044k = e4;
                return;
            }
        }
        File[] listFiles = this.a.listFiles();
        if (listFiles == null) {
            String str = "Failed to list cache directory files: " + this.a;
            n.c("SimpleCache", str);
            this.f6044k = new Cache.CacheException(str);
            return;
        }
        long r4 = r(listFiles);
        this.f6041h = r4;
        if (r4 == -1) {
            try {
                this.f6041h = n(this.a);
            } catch (IOException e5) {
                String str2 = "Failed to create cache UID: " + this.a;
                n.d("SimpleCache", str2, e5);
                this.f6044k = new Cache.CacheException(str2, e5);
                return;
            }
        }
        try {
            this.f6036c.l(this.f6041h);
            d dVar = this.f6037d;
            if (dVar != null) {
                dVar.e(this.f6041h);
                Map b2 = this.f6037d.b();
                q(this.a, true, listFiles, b2);
                this.f6037d.g(b2.keySet());
            } else {
                q(this.a, true, listFiles, null);
            }
            this.f6036c.p();
            try {
                this.f6036c.q();
            } catch (IOException e6) {
                n.d("SimpleCache", "Storing index file failed", e6);
            }
        } catch (IOException e7) {
            String str3 = "Failed to initialize cache indices: " + this.a;
            n.d("SimpleCache", str3, e7);
            this.f6044k = new Cache.CacheException(str3, e7);
        }
    }

    private void q(File file, boolean z4, File[] fileArr, Map map) {
        long j2;
        long j4;
        if (fileArr == null || fileArr.length == 0) {
            if (z4) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z4 && name.indexOf(46) == -1) {
                q(file2, false, file2.listFiles(), map);
            } else if (!z4 || (!f.m(name) && !name.endsWith(".uid"))) {
                c cVar = map != null ? (c) map.remove(name) : null;
                if (cVar != null) {
                    j4 = cVar.a;
                    j2 = cVar.f6010b;
                } else {
                    j2 = -9223372036854775807L;
                    j4 = -1;
                }
                i f4 = i.f(file2, j4, j2, this.f6036c);
                if (f4 != null) {
                    k(f4);
                } else {
                    file2.delete();
                }
            }
        }
    }

    private static long r(File[] fileArr) {
        int length = fileArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            File file = fileArr[i4];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return w(name);
                } catch (NumberFormatException unused) {
                    n.c("SimpleCache", "Malformed UID file: " + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private static synchronized boolean s(File file) {
        boolean add;
        synchronized (h.class) {
            add = f6034l.add(file.getAbsoluteFile());
        }
        return add;
    }

    private void t(i iVar) {
        ArrayList arrayList = (ArrayList) this.f6038e.get(iVar.f8751b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.a) arrayList.get(size)).d(this, iVar);
            }
        }
        this.f6035b.d(this, iVar);
    }

    private void u(c1.d dVar) {
        ArrayList arrayList = (ArrayList) this.f6038e.get(dVar.f8751b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.a) arrayList.get(size)).a(this, dVar);
            }
        }
        this.f6035b.a(this, dVar);
    }

    private void v(i iVar, c1.d dVar) {
        ArrayList arrayList = (ArrayList) this.f6038e.get(iVar.f8751b);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((Cache.a) arrayList.get(size)).f(this, iVar, dVar);
            }
        }
        this.f6035b.f(this, iVar, dVar);
    }

    private static long w(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    private void x(c1.d dVar) {
        e f4 = this.f6036c.f(dVar.f8751b);
        if (f4 == null || !f4.j(dVar)) {
            return;
        }
        this.f6042i -= dVar.f8753d;
        if (this.f6037d != null) {
            String name = ((File) y0.a.e(dVar.f8755f)).getName();
            try {
                this.f6037d.f(name);
            } catch (IOException unused) {
                n.h("SimpleCache", "Failed to remove file index entry for: " + name);
            }
        }
        this.f6036c.n(f4.f6013b);
        u(dVar);
    }

    private void y() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f6036c.g().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((e) it.next()).e().iterator();
            while (it2.hasNext()) {
                c1.d dVar = (c1.d) it2.next();
                if (((File) y0.a.e(dVar.f8755f)).length() != dVar.f8753d) {
                    arrayList.add(dVar);
                }
            }
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            x((c1.d) arrayList.get(i4));
        }
    }

    private i z(String str, i iVar) {
        boolean z4;
        if (!this.f6040g) {
            return iVar;
        }
        String name = ((File) y0.a.e(iVar.f8755f)).getName();
        long j2 = iVar.f8753d;
        long currentTimeMillis = System.currentTimeMillis();
        d dVar = this.f6037d;
        if (dVar != null) {
            try {
                dVar.h(name, j2, currentTimeMillis);
            } catch (IOException unused) {
                n.h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z4 = false;
        } else {
            z4 = true;
        }
        i k4 = ((e) y0.a.e(this.f6036c.f(str))).k(iVar, currentTimeMillis, z4);
        v(iVar, k4);
        return k4;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized File a(String str, long j2, long j4) {
        e f4;
        File file;
        try {
            y0.a.g(!this.f6043j);
            l();
            f4 = this.f6036c.f(str);
            y0.a.e(f4);
            y0.a.g(f4.g(j2, j4));
            if (!this.a.exists()) {
                m(this.a);
                y();
            }
            this.f6035b.c(this, str, j2, j4);
            file = new File(this.a, Integer.toString(this.f6039f.nextInt(10)));
            if (!file.exists()) {
                m(file);
            }
        } catch (Throwable th) {
            throw th;
        }
        return i.j(file, f4.a, j2, System.currentTimeMillis());
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void b(c1.d dVar) {
        y0.a.g(!this.f6043j);
        x(dVar);
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized c1.f c(String str) {
        y0.a.g(!this.f6043j);
        return this.f6036c.h(str);
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void d(String str, c1.g gVar) {
        y0.a.g(!this.f6043j);
        l();
        this.f6036c.d(str, gVar);
        try {
            this.f6036c.q();
        } catch (IOException e4) {
            throw new Cache.CacheException(e4);
        }
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized c1.d e(String str, long j2, long j4) {
        y0.a.g(!this.f6043j);
        l();
        i o2 = o(str, j2, j4);
        if (o2.f8754e) {
            return z(str, o2);
        }
        if (this.f6036c.k(str).i(j2, o2.f8753d)) {
            return o2;
        }
        return null;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void f(c1.d dVar) {
        y0.a.g(!this.f6043j);
        e eVar = (e) y0.a.e(this.f6036c.f(dVar.f8751b));
        eVar.l(dVar.f8752c);
        this.f6036c.n(eVar.f6013b);
        notifyAll();
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized c1.d g(String str, long j2, long j4) {
        c1.d e4;
        y0.a.g(!this.f6043j);
        l();
        while (true) {
            e4 = e(str, j2, j4);
            if (e4 == null) {
                wait();
            }
        }
        return e4;
    }

    @Override // androidx.media3.datasource.cache.Cache
    public synchronized void h(File file, long j2) {
        y0.a.g(!this.f6043j);
        if (file.exists()) {
            if (j2 == 0) {
                file.delete();
                return;
            }
            i iVar = (i) y0.a.e(i.g(file, j2, this.f6036c));
            e eVar = (e) y0.a.e(this.f6036c.f(iVar.f8751b));
            y0.a.g(eVar.g(iVar.f8752c, iVar.f8753d));
            long a3 = c1.e.a(eVar.c());
            if (a3 != -1) {
                y0.a.g(iVar.f8752c + iVar.f8753d <= a3);
            }
            if (this.f6037d != null) {
                try {
                    this.f6037d.h(file.getName(), iVar.f8753d, iVar.f8756g);
                } catch (IOException e4) {
                    throw new Cache.CacheException(e4);
                }
            }
            k(iVar);
            try {
                this.f6036c.q();
                notifyAll();
            } catch (IOException e5) {
                throw new Cache.CacheException(e5);
            }
        }
    }

    public synchronized void l() {
        Cache.CacheException cacheException = this.f6044k;
        if (cacheException != null) {
            throw cacheException;
        }
    }
}
