package androidx.media3.datasource.cache;

import android.net.Uri;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.a;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.CacheDataSink;
import b1.d;
import b1.m;
import b1.n;
import java.io.File;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;
import v0.z;
import y0.n0;

/* loaded from: classes.dex */
public final class a implements androidx.media3.datasource.a {
    private final Cache a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.media3.datasource.a f5984b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.media3.datasource.a f5985c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.media3.datasource.a f5986d;

    /* renamed from: e, reason: collision with root package name */
    private final c1.c f5987e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f5988f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f5989g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f5990h;

    /* renamed from: i, reason: collision with root package name */
    private Uri f5991i;

    /* renamed from: j, reason: collision with root package name */
    private b1.h f5992j;

    /* renamed from: k, reason: collision with root package name */
    private b1.h f5993k;

    /* renamed from: l, reason: collision with root package name */
    private androidx.media3.datasource.a f5994l;

    /* renamed from: m, reason: collision with root package name */
    private long f5995m;

    /* renamed from: n, reason: collision with root package name */
    private long f5996n;

    /* renamed from: o, reason: collision with root package name */
    private long f5997o;

    /* renamed from: p, reason: collision with root package name */
    private c1.d f5998p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f5999q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6000r;

    /* renamed from: s, reason: collision with root package name */
    private long f6001s;

    /* renamed from: t, reason: collision with root package name */
    private long f6002t;

    /* loaded from: classes.dex */
    public interface b {
    }

    /* loaded from: classes.dex */
    public static final class c implements a.InterfaceC0050a {
        private Cache a;

        /* renamed from: c, reason: collision with root package name */
        private d.a f6004c;

        /* renamed from: e, reason: collision with root package name */
        private boolean f6006e;

        /* renamed from: f, reason: collision with root package name */
        private a.InterfaceC0050a f6007f;

        /* renamed from: g, reason: collision with root package name */
        private int f6008g;

        /* renamed from: h, reason: collision with root package name */
        private int f6009h;

        /* renamed from: b, reason: collision with root package name */
        private a.InterfaceC0050a f6003b = new FileDataSource.b();

        /* renamed from: d, reason: collision with root package name */
        private c1.c f6005d = c1.c.a;

        private a b(androidx.media3.datasource.a aVar, int i4, int i5) {
            b1.d dVar;
            Cache cache = (Cache) y0.a.e(this.a);
            if (this.f6006e || aVar == null) {
                dVar = null;
            } else {
                d.a aVar2 = this.f6004c;
                dVar = aVar2 != null ? aVar2.a() : new CacheDataSink.a().b(cache).a();
            }
            return new a(cache, aVar, this.f6003b.createDataSource(), dVar, this.f6005d, i4, null, i5, null);
        }

        @Override // androidx.media3.datasource.a.InterfaceC0050a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a createDataSource() {
            a.InterfaceC0050a interfaceC0050a = this.f6007f;
            return b(interfaceC0050a != null ? interfaceC0050a.createDataSource() : null, this.f6009h, this.f6008g);
        }

        public c c(Cache cache) {
            this.a = cache;
            return this;
        }

        public c d(a.InterfaceC0050a interfaceC0050a) {
            this.f6007f = interfaceC0050a;
            return this;
        }
    }

    private a(Cache cache, androidx.media3.datasource.a aVar, androidx.media3.datasource.a aVar2, b1.d dVar, c1.c cVar, int i4, z zVar, int i5, b bVar) {
        this.a = cache;
        this.f5984b = aVar2;
        this.f5987e = cVar == null ? c1.c.a : cVar;
        this.f5988f = (i4 & 1) != 0;
        this.f5989g = (i4 & 2) != 0;
        this.f5990h = (i4 & 4) != 0;
        if (aVar != null) {
            this.f5986d = aVar;
            this.f5985c = dVar != null ? new m(aVar, dVar) : null;
        } else {
            this.f5986d = androidx.media3.datasource.f.a;
            this.f5985c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k() {
        androidx.media3.datasource.a aVar = this.f5994l;
        if (aVar == null) {
            return;
        }
        try {
            aVar.close();
        } finally {
            this.f5993k = null;
            this.f5994l = null;
            c1.d dVar = this.f5998p;
            if (dVar != null) {
                this.a.f(dVar);
                this.f5998p = null;
            }
        }
    }

    private static Uri l(Cache cache, String str, Uri uri) {
        Uri b2 = c1.e.b(cache.c(str));
        return b2 != null ? b2 : uri;
    }

    private void m(Throwable th) {
        if (o() || (th instanceof Cache.CacheException)) {
            this.f5999q = true;
        }
    }

    private boolean n() {
        return this.f5994l == this.f5986d;
    }

    private boolean o() {
        return this.f5994l == this.f5984b;
    }

    private boolean p() {
        return !o();
    }

    private boolean q() {
        return this.f5994l == this.f5985c;
    }

    private void r() {
    }

    private void s(int i4) {
    }

    private void t(b1.h hVar, boolean z4) {
        c1.d g4;
        long j2;
        b1.h a;
        androidx.media3.datasource.a aVar;
        String str = (String) n0.h(hVar.f8692i);
        if (this.f6000r) {
            g4 = null;
        } else if (this.f5988f) {
            try {
                g4 = this.a.g(str, this.f5996n, this.f5997o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            g4 = this.a.e(str, this.f5996n, this.f5997o);
        }
        if (g4 == null) {
            aVar = this.f5986d;
            a = hVar.a().h(this.f5996n).g(this.f5997o).a();
        } else if (g4.f8754e) {
            Uri fromFile = Uri.fromFile((File) n0.h(g4.f8755f));
            long j4 = g4.f8752c;
            long j5 = this.f5996n - j4;
            long j6 = g4.f8753d - j5;
            long j7 = this.f5997o;
            if (j7 != -1) {
                j6 = Math.min(j6, j7);
            }
            a = hVar.a().i(fromFile).k(j4).h(j5).g(j6).a();
            aVar = this.f5984b;
        } else {
            if (g4.c()) {
                j2 = this.f5997o;
            } else {
                j2 = g4.f8753d;
                long j8 = this.f5997o;
                if (j8 != -1) {
                    j2 = Math.min(j2, j8);
                }
            }
            a = hVar.a().h(this.f5996n).g(j2).a();
            aVar = this.f5985c;
            if (aVar == null) {
                aVar = this.f5986d;
                this.a.f(g4);
                g4 = null;
            }
        }
        this.f6002t = (this.f6000r || aVar != this.f5986d) ? Long.MAX_VALUE : this.f5996n + 102400;
        if (z4) {
            y0.a.g(n());
            if (aVar == this.f5986d) {
                return;
            }
            try {
                k();
            } finally {
            }
        }
        if (g4 != null && g4.b()) {
            this.f5998p = g4;
        }
        this.f5994l = aVar;
        this.f5993k = a;
        this.f5995m = 0L;
        long open = aVar.open(a);
        c1.g gVar = new c1.g();
        if (a.f8691h == -1 && open != -1) {
            this.f5997o = open;
            c1.g.g(gVar, this.f5996n + open);
        }
        if (p()) {
            Uri uri = aVar.getUri();
            this.f5991i = uri;
            c1.g.h(gVar, hVar.a.equals(uri) ? null : this.f5991i);
        }
        if (q()) {
            this.a.d(str, gVar);
        }
    }

    private void u(String str) {
        this.f5997o = 0L;
        if (q()) {
            c1.g gVar = new c1.g();
            c1.g.g(gVar, this.f5996n);
            this.a.d(str, gVar);
        }
    }

    private int v(b1.h hVar) {
        if (this.f5989g && this.f5999q) {
            return 0;
        }
        return (this.f5990h && hVar.f8691h == -1) ? 1 : -1;
    }

    @Override // androidx.media3.datasource.a
    public void addTransferListener(n nVar) {
        y0.a.e(nVar);
        this.f5984b.addTransferListener(nVar);
        this.f5986d.addTransferListener(nVar);
    }

    @Override // androidx.media3.datasource.a
    public void close() {
        this.f5992j = null;
        this.f5991i = null;
        this.f5996n = 0L;
        r();
        try {
            k();
        } catch (Throwable th) {
            m(th);
            throw th;
        }
    }

    @Override // androidx.media3.datasource.a
    public Map getResponseHeaders() {
        return p() ? this.f5986d.getResponseHeaders() : Collections.emptyMap();
    }

    @Override // androidx.media3.datasource.a
    public Uri getUri() {
        return this.f5991i;
    }

    @Override // androidx.media3.datasource.a
    public long open(b1.h hVar) {
        try {
            String a = this.f5987e.a(hVar);
            b1.h a3 = hVar.a().f(a).a();
            this.f5992j = a3;
            this.f5991i = l(this.a, a, a3.a);
            this.f5996n = hVar.f8690g;
            int v4 = v(hVar);
            boolean z4 = v4 != -1;
            this.f6000r = z4;
            if (z4) {
                s(v4);
            }
            if (this.f6000r) {
                this.f5997o = -1L;
            } else {
                long a5 = c1.e.a(this.a.c(a));
                this.f5997o = a5;
                if (a5 != -1) {
                    long j2 = a5 - hVar.f8690g;
                    this.f5997o = j2;
                    if (j2 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            long j4 = hVar.f8691h;
            if (j4 != -1) {
                long j5 = this.f5997o;
                if (j5 != -1) {
                    j4 = Math.min(j5, j4);
                }
                this.f5997o = j4;
            }
            long j6 = this.f5997o;
            if (j6 > 0 || j6 == -1) {
                t(a3, false);
            }
            long j7 = hVar.f8691h;
            return j7 != -1 ? j7 : this.f5997o;
        } catch (Throwable th) {
            m(th);
            throw th;
        }
    }

    @Override // v0.i
    public int read(byte[] bArr, int i4, int i5) {
        if (i5 == 0) {
            return 0;
        }
        if (this.f5997o == 0) {
            return -1;
        }
        b1.h hVar = (b1.h) y0.a.e(this.f5992j);
        b1.h hVar2 = (b1.h) y0.a.e(this.f5993k);
        try {
            if (this.f5996n >= this.f6002t) {
                t(hVar, true);
            }
            int read = ((androidx.media3.datasource.a) y0.a.e(this.f5994l)).read(bArr, i4, i5);
            if (read == -1) {
                if (p()) {
                    long j2 = hVar2.f8691h;
                    if (j2 == -1 || this.f5995m < j2) {
                        u((String) n0.h(hVar.f8692i));
                    }
                }
                long j4 = this.f5997o;
                if (j4 <= 0) {
                    if (j4 == -1) {
                    }
                }
                k();
                t(hVar, false);
                return read(bArr, i4, i5);
            }
            if (o()) {
                this.f6001s += read;
            }
            long j5 = read;
            this.f5996n += j5;
            this.f5995m += j5;
            long j6 = this.f5997o;
            if (j6 != -1) {
                this.f5997o = j6 - j5;
            }
            return read;
        } catch (Throwable th) {
            m(th);
            throw th;
        }
    }
}
