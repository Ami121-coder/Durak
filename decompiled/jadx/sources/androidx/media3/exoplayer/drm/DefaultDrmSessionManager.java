package androidx.media3.exoplayer.drm;

import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.DrmInitData;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.h;
import androidx.media3.exoplayer.drm.i;
import androidx.media3.exoplayer.drm.m;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import e1.s3;
import i1.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import v0.u;
import y0.n0;

/* loaded from: classes.dex */
public class DefaultDrmSessionManager implements i {

    /* renamed from: b, reason: collision with root package name */
    private final UUID f6398b;

    /* renamed from: c, reason: collision with root package name */
    private final m.c f6399c;

    /* renamed from: d, reason: collision with root package name */
    private final p f6400d;

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f6401e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f6402f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f6403g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f6404h;

    /* renamed from: i, reason: collision with root package name */
    private final f f6405i;

    /* renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f6406j;

    /* renamed from: k, reason: collision with root package name */
    private final g f6407k;

    /* renamed from: l, reason: collision with root package name */
    private final long f6408l;

    /* renamed from: m, reason: collision with root package name */
    private final List f6409m;

    /* renamed from: n, reason: collision with root package name */
    private final Set f6410n;

    /* renamed from: o, reason: collision with root package name */
    private final Set f6411o;

    /* renamed from: p, reason: collision with root package name */
    private int f6412p;

    /* renamed from: q, reason: collision with root package name */
    private m f6413q;

    /* renamed from: r, reason: collision with root package name */
    private DefaultDrmSession f6414r;

    /* renamed from: s, reason: collision with root package name */
    private DefaultDrmSession f6415s;

    /* renamed from: t, reason: collision with root package name */
    private Looper f6416t;

    /* renamed from: u, reason: collision with root package name */
    private Handler f6417u;

    /* renamed from: v, reason: collision with root package name */
    private int f6418v;

    /* renamed from: w, reason: collision with root package name */
    private byte[] f6419w;

    /* renamed from: x, reason: collision with root package name */
    private s3 f6420x;

    /* renamed from: y, reason: collision with root package name */
    volatile d f6421y;

    /* loaded from: classes.dex */
    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: d, reason: collision with root package name */
        private boolean f6424d;
        private final HashMap a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        private UUID f6422b = v0.g.f13927d;

        /* renamed from: c, reason: collision with root package name */
        private m.c f6423c = n.f6450d;

        /* renamed from: e, reason: collision with root package name */
        private int[] f6425e = new int[0];

        /* renamed from: f, reason: collision with root package name */
        private boolean f6426f = true;

        /* renamed from: g, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f6427g = new androidx.media3.exoplayer.upstream.a();

        /* renamed from: h, reason: collision with root package name */
        private long f6428h = 300000;

        public DefaultDrmSessionManager a(p pVar) {
            return new DefaultDrmSessionManager(this.f6422b, this.f6423c, pVar, this.a, this.f6424d, this.f6425e, this.f6426f, this.f6427g, this.f6428h);
        }

        public b b(androidx.media3.exoplayer.upstream.b bVar) {
            this.f6427g = (androidx.media3.exoplayer.upstream.b) y0.a.e(bVar);
            return this;
        }

        public b c(boolean z4) {
            this.f6424d = z4;
            return this;
        }

        public b d(boolean z4) {
            this.f6426f = z4;
            return this;
        }

        public b e(int... iArr) {
            for (int i4 : iArr) {
                boolean z4 = true;
                if (i4 != 2 && i4 != 1) {
                    z4 = false;
                }
                y0.a.a(z4);
            }
            this.f6425e = (int[]) iArr.clone();
            return this;
        }

        public b f(UUID uuid, m.c cVar) {
            this.f6422b = (UUID) y0.a.e(uuid);
            this.f6423c = (m.c) y0.a.e(cVar);
            return this;
        }
    }

    /* loaded from: classes.dex */
    private class c implements m.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.drm.m.b
        public void a(m mVar, byte[] bArr, int i4, int i5, byte[] bArr2) {
            ((d) y0.a.e(DefaultDrmSessionManager.this.f6421y)).obtainMessage(i4, bArr).sendToTarget();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f6409m) {
                if (defaultDrmSession.s(bArr)) {
                    defaultDrmSession.A(message.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e implements i.b {

        /* renamed from: b, reason: collision with root package name */
        private final h.a f6429b;

        /* renamed from: c, reason: collision with root package name */
        private DrmSession f6430c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f6431d;

        public e(h.a aVar) {
            this.f6429b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(androidx.media3.common.a aVar) {
            if (DefaultDrmSessionManager.this.f6412p == 0 || this.f6431d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            this.f6430c = defaultDrmSessionManager.s((Looper) y0.a.e(defaultDrmSessionManager.f6416t), this.f6429b, aVar, false);
            DefaultDrmSessionManager.this.f6410n.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            if (this.f6431d) {
                return;
            }
            DrmSession drmSession = this.f6430c;
            if (drmSession != null) {
                drmSession.f(this.f6429b);
            }
            DefaultDrmSessionManager.this.f6410n.remove(this);
            this.f6431d = true;
        }

        public void c(final androidx.media3.common.a aVar) {
            ((Handler) y0.a.e(DefaultDrmSessionManager.this.f6417u)).post(new Runnable() { // from class: androidx.media3.exoplayer.drm.d
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.e.this.d(aVar);
                }
            });
        }

        @Override // androidx.media3.exoplayer.drm.i.b
        public void release() {
            n0.O0((Handler) y0.a.e(DefaultDrmSessionManager.this.f6417u), new Runnable() { // from class: androidx.media3.exoplayer.drm.e
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.e.this.e();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements DefaultDrmSession.a {
        private final Set a = new HashSet();

        /* renamed from: b, reason: collision with root package name */
        private DefaultDrmSession f6433b;

        public f() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void a(Exception exc, boolean z4) {
            this.f6433b = null;
            ImmutableList copyOf = ImmutableList.copyOf(this.a);
            this.a.clear();
            UnmodifiableIterator it = copyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).C(exc, z4);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void b() {
            this.f6433b = null;
            ImmutableList copyOf = ImmutableList.copyOf(this.a);
            this.a.clear();
            UnmodifiableIterator it = copyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).B();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void c(DefaultDrmSession defaultDrmSession) {
            this.a.add(defaultDrmSession);
            if (this.f6433b != null) {
                return;
            }
            this.f6433b = defaultDrmSession;
            defaultDrmSession.G();
        }

        public void d(DefaultDrmSession defaultDrmSession) {
            this.a.remove(defaultDrmSession);
            if (this.f6433b == defaultDrmSession) {
                this.f6433b = null;
                if (this.a.isEmpty()) {
                    return;
                }
                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) this.a.iterator().next();
                this.f6433b = defaultDrmSession2;
                defaultDrmSession2.G();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class g implements DefaultDrmSession.b {
        private g() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.b
        public void a(DefaultDrmSession defaultDrmSession, int i4) {
            if (DefaultDrmSessionManager.this.f6408l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f6411o.remove(defaultDrmSession);
                ((Handler) y0.a.e(DefaultDrmSessionManager.this.f6417u)).removeCallbacksAndMessages(defaultDrmSession);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.b
        public void b(final DefaultDrmSession defaultDrmSession, int i4) {
            if (i4 == 1 && DefaultDrmSessionManager.this.f6412p > 0 && DefaultDrmSessionManager.this.f6408l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f6411o.add(defaultDrmSession);
                ((Handler) y0.a.e(DefaultDrmSessionManager.this.f6417u)).postAtTime(new Runnable() { // from class: androidx.media3.exoplayer.drm.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultDrmSession.this.f(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f6408l);
            } else if (i4 == 0) {
                DefaultDrmSessionManager.this.f6409m.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f6414r == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f6414r = null;
                }
                if (DefaultDrmSessionManager.this.f6415s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f6415s = null;
                }
                DefaultDrmSessionManager.this.f6405i.d(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f6408l != -9223372036854775807L) {
                    ((Handler) y0.a.e(DefaultDrmSessionManager.this.f6417u)).removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f6411o.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.B();
        }
    }

    private DefaultDrmSessionManager(UUID uuid, m.c cVar, p pVar, HashMap hashMap, boolean z4, int[] iArr, boolean z5, androidx.media3.exoplayer.upstream.b bVar, long j2) {
        y0.a.e(uuid);
        y0.a.b(!v0.g.f13925b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f6398b = uuid;
        this.f6399c = cVar;
        this.f6400d = pVar;
        this.f6401e = hashMap;
        this.f6402f = z4;
        this.f6403g = iArr;
        this.f6404h = z5;
        this.f6406j = bVar;
        this.f6405i = new f();
        this.f6407k = new g();
        this.f6418v = 0;
        this.f6409m = new ArrayList();
        this.f6410n = Sets.newIdentityHashSet();
        this.f6411o = Sets.newIdentityHashSet();
        this.f6408l = j2;
    }

    private void A(Looper looper) {
        if (this.f6421y == null) {
            this.f6421y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        if (this.f6413q != null && this.f6412p == 0 && this.f6409m.isEmpty() && this.f6410n.isEmpty()) {
            ((m) y0.a.e(this.f6413q)).release();
            this.f6413q = null;
        }
    }

    private void C() {
        UnmodifiableIterator it = ImmutableSet.copyOf(this.f6411o).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).f(null);
        }
    }

    private void D() {
        UnmodifiableIterator it = ImmutableSet.copyOf(this.f6410n).iterator();
        while (it.hasNext()) {
            ((e) it.next()).release();
        }
    }

    private void F(DrmSession drmSession, h.a aVar) {
        drmSession.f(aVar);
        if (this.f6408l != -9223372036854775807L) {
            drmSession.f(null);
        }
    }

    private void G(boolean z4) {
        if (z4 && this.f6416t == null) {
            y0.n.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        if (Thread.currentThread() != ((Looper) y0.a.e(this.f6416t)).getThread()) {
            y0.n.i("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f6416t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public DrmSession s(Looper looper, h.a aVar, androidx.media3.common.a aVar2, boolean z4) {
        List list;
        A(looper);
        DrmInitData drmInitData = aVar2.f5730r;
        if (drmInitData == null) {
            return z(u.i(aVar2.f5726n), z4);
        }
        DefaultDrmSession defaultDrmSession = null;
        Object[] objArr = 0;
        if (this.f6419w == null) {
            list = x((DrmInitData) y0.a.e(drmInitData), this.f6398b, false);
            if (list.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f6398b);
                y0.n.d("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.l(missingSchemeDataException);
                }
                return new l(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            list = null;
        }
        if (this.f6402f) {
            Iterator it = this.f6409m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession defaultDrmSession2 = (DefaultDrmSession) it.next();
                if (n0.c(defaultDrmSession2.a, list)) {
                    defaultDrmSession = defaultDrmSession2;
                    break;
                }
            }
        } else {
            defaultDrmSession = this.f6415s;
        }
        if (defaultDrmSession == null) {
            defaultDrmSession = w(list, false, aVar, z4);
            if (!this.f6402f) {
                this.f6415s = defaultDrmSession;
            }
            this.f6409m.add(defaultDrmSession);
        } else {
            defaultDrmSession.d(aVar);
        }
        return defaultDrmSession;
    }

    private static boolean t(DrmSession drmSession) {
        if (drmSession.getState() != 1) {
            return false;
        }
        Throwable cause = ((DrmSession.DrmSessionException) y0.a.e(drmSession.getError())).getCause();
        return (cause instanceof ResourceBusyException) || j.c(cause);
    }

    private boolean u(DrmInitData drmInitData) {
        if (this.f6419w != null) {
            return true;
        }
        if (x(drmInitData, this.f6398b, true).isEmpty()) {
            if (drmInitData.f5675e != 1 || !drmInitData.e(0).d(v0.g.f13925b)) {
                return false;
            }
            y0.n.h("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f6398b);
        }
        String str = drmInitData.f5674d;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? n0.a >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private DefaultDrmSession v(List list, boolean z4, h.a aVar) {
        y0.a.e(this.f6413q);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f6398b, this.f6413q, this.f6405i, this.f6407k, list, this.f6418v, this.f6404h | z4, z4, this.f6419w, this.f6401e, this.f6400d, (Looper) y0.a.e(this.f6416t), this.f6406j, (s3) y0.a.e(this.f6420x));
        defaultDrmSession.d(aVar);
        if (this.f6408l != -9223372036854775807L) {
            defaultDrmSession.d(null);
        }
        return defaultDrmSession;
    }

    private DefaultDrmSession w(List list, boolean z4, h.a aVar, boolean z5) {
        DefaultDrmSession v4 = v(list, z4, aVar);
        if (t(v4) && !this.f6411o.isEmpty()) {
            C();
            F(v4, aVar);
            v4 = v(list, z4, aVar);
        }
        if (!t(v4) || !z5 || this.f6410n.isEmpty()) {
            return v4;
        }
        D();
        if (!this.f6411o.isEmpty()) {
            C();
        }
        F(v4, aVar);
        return v(list, z4, aVar);
    }

    private static List x(DrmInitData drmInitData, UUID uuid, boolean z4) {
        ArrayList arrayList = new ArrayList(drmInitData.f5675e);
        for (int i4 = 0; i4 < drmInitData.f5675e; i4++) {
            DrmInitData.SchemeData e4 = drmInitData.e(i4);
            if ((e4.d(uuid) || (v0.g.f13926c.equals(uuid) && e4.d(v0.g.f13925b))) && (e4.f5680f != null || z4)) {
                arrayList.add(e4);
            }
        }
        return arrayList;
    }

    private synchronized void y(Looper looper) {
        try {
            Looper looper2 = this.f6416t;
            if (looper2 == null) {
                this.f6416t = looper;
                this.f6417u = new Handler(looper);
            } else {
                y0.a.g(looper2 == looper);
                y0.a.e(this.f6417u);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private DrmSession z(int i4, boolean z4) {
        m mVar = (m) y0.a.e(this.f6413q);
        if ((mVar.g() == 2 && q.f9476d) || n0.E0(this.f6403g, i4) == -1 || mVar.g() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f6414r;
        if (defaultDrmSession == null) {
            DefaultDrmSession w2 = w(ImmutableList.of(), true, null, z4);
            this.f6409m.add(w2);
            this.f6414r = w2;
        } else {
            defaultDrmSession.d(null);
        }
        return this.f6414r;
    }

    public void E(int i4, byte[] bArr) {
        y0.a.g(this.f6409m.isEmpty());
        if (i4 == 1 || i4 == 3) {
            y0.a.e(bArr);
        }
        this.f6418v = i4;
        this.f6419w = bArr;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public void a(Looper looper, s3 s3Var) {
        y(looper);
        this.f6420x = s3Var;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public DrmSession b(h.a aVar, androidx.media3.common.a aVar2) {
        G(false);
        y0.a.g(this.f6412p > 0);
        y0.a.i(this.f6416t);
        return s(this.f6416t, aVar, aVar2, true);
    }

    @Override // androidx.media3.exoplayer.drm.i
    public int c(androidx.media3.common.a aVar) {
        G(false);
        int g4 = ((m) y0.a.e(this.f6413q)).g();
        DrmInitData drmInitData = aVar.f5730r;
        if (drmInitData != null) {
            if (u(drmInitData)) {
                return g4;
            }
            return 1;
        }
        if (n0.E0(this.f6403g, u.i(aVar.f5726n)) != -1) {
            return g4;
        }
        return 0;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public i.b d(h.a aVar, androidx.media3.common.a aVar2) {
        y0.a.g(this.f6412p > 0);
        y0.a.i(this.f6416t);
        e eVar = new e(aVar);
        eVar.c(aVar2);
        return eVar;
    }

    @Override // androidx.media3.exoplayer.drm.i
    public final void prepare() {
        G(true);
        int i4 = this.f6412p;
        this.f6412p = i4 + 1;
        if (i4 != 0) {
            return;
        }
        if (this.f6413q == null) {
            m a3 = this.f6399c.a(this.f6398b);
            this.f6413q = a3;
            a3.l(new c());
        } else if (this.f6408l != -9223372036854775807L) {
            for (int i5 = 0; i5 < this.f6409m.size(); i5++) {
                ((DefaultDrmSession) this.f6409m.get(i5)).d(null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.i
    public final void release() {
        G(true);
        int i4 = this.f6412p - 1;
        this.f6412p = i4;
        if (i4 != 0) {
            return;
        }
        if (this.f6408l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f6409m);
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((DefaultDrmSession) arrayList.get(i5)).f(null);
            }
        }
        D();
        B();
    }
}
