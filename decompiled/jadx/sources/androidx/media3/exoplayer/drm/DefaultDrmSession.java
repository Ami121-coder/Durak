package androidx.media3.exoplayer.drm;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.h;
import androidx.media3.exoplayer.drm.m;
import androidx.media3.exoplayer.upstream.b;
import e1.s3;
import i1.x;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class DefaultDrmSession implements DrmSession {
    public final List a;

    /* renamed from: b, reason: collision with root package name */
    private final m f6369b;

    /* renamed from: c, reason: collision with root package name */
    private final a f6370c;

    /* renamed from: d, reason: collision with root package name */
    private final b f6371d;

    /* renamed from: e, reason: collision with root package name */
    private final int f6372e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f6373f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f6374g;

    /* renamed from: h, reason: collision with root package name */
    private final HashMap f6375h;

    /* renamed from: i, reason: collision with root package name */
    private final y0.i f6376i;

    /* renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f6377j;

    /* renamed from: k, reason: collision with root package name */
    private final s3 f6378k;

    /* renamed from: l, reason: collision with root package name */
    private final p f6379l;

    /* renamed from: m, reason: collision with root package name */
    private final UUID f6380m;

    /* renamed from: n, reason: collision with root package name */
    private final Looper f6381n;

    /* renamed from: o, reason: collision with root package name */
    private final e f6382o;

    /* renamed from: p, reason: collision with root package name */
    private int f6383p;

    /* renamed from: q, reason: collision with root package name */
    private int f6384q;

    /* renamed from: r, reason: collision with root package name */
    private HandlerThread f6385r;

    /* renamed from: s, reason: collision with root package name */
    private c f6386s;

    /* renamed from: t, reason: collision with root package name */
    private d1.b f6387t;

    /* renamed from: u, reason: collision with root package name */
    private DrmSession.DrmSessionException f6388u;

    /* renamed from: v, reason: collision with root package name */
    private byte[] f6389v;

    /* renamed from: w, reason: collision with root package name */
    private byte[] f6390w;

    /* renamed from: x, reason: collision with root package name */
    private m.a f6391x;

    /* renamed from: y, reason: collision with root package name */
    private m.d f6392y;

    /* loaded from: classes.dex */
    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(Throwable th) {
            super(th);
        }
    }

    /* loaded from: classes.dex */
    public interface a {
        void a(Exception exc, boolean z4);

        void b();

        void c(DefaultDrmSession defaultDrmSession);
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(DefaultDrmSession defaultDrmSession, int i4);

        void b(DefaultDrmSession defaultDrmSession, int i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c extends Handler {
        private boolean a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            d dVar = (d) message.obj;
            if (!dVar.f6394b) {
                return false;
            }
            int i4 = dVar.f6397e + 1;
            dVar.f6397e = i4;
            if (i4 > DefaultDrmSession.this.f6377j.b(3)) {
                return false;
            }
            long a = DefaultDrmSession.this.f6377j.a(new b.c(new n1.i(dVar.a, mediaDrmCallbackException.dataSpec, mediaDrmCallbackException.uriAfterRedirects, mediaDrmCallbackException.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f6395c, mediaDrmCallbackException.bytesLoaded), new n1.j(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), dVar.f6397e));
            if (a == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.a) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), a);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void b(int i4, Object obj, boolean z4) {
            obtainMessage(i4, new d(n1.i.a(), z4, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.a = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Throwable th;
            d dVar = (d) message.obj;
            try {
                int i4 = message.what;
                if (i4 == 1) {
                    th = DefaultDrmSession.this.f6379l.b(DefaultDrmSession.this.f6380m, (m.d) dVar.f6396d);
                } else {
                    if (i4 != 2) {
                        throw new RuntimeException();
                    }
                    th = DefaultDrmSession.this.f6379l.a(DefaultDrmSession.this.f6380m, (m.a) dVar.f6396d);
                }
            } catch (MediaDrmCallbackException e4) {
                boolean a = a(message, e4);
                th = e4;
                if (a) {
                    return;
                }
            } catch (Exception e5) {
                y0.n.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e5);
                th = e5;
            }
            DefaultDrmSession.this.f6377j.c(dVar.a);
            synchronized (this) {
                try {
                    if (!this.a) {
                        DefaultDrmSession.this.f6382o.obtainMessage(message.what, Pair.create(dVar.f6396d, th)).sendToTarget();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class d {
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f6394b;

        /* renamed from: c, reason: collision with root package name */
        public final long f6395c;

        /* renamed from: d, reason: collision with root package name */
        public final Object f6396d;

        /* renamed from: e, reason: collision with root package name */
        public int f6397e;

        public d(long j2, boolean z4, long j4, Object obj) {
            this.a = j2;
            this.f6394b = z4;
            this.f6395c = j4;
            this.f6396d = obj;
        }
    }

    /* loaded from: classes.dex */
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i4 = message.what;
            if (i4 == 1) {
                DefaultDrmSession.this.D(obj, obj2);
            } else {
                if (i4 != 2) {
                    return;
                }
                DefaultDrmSession.this.x(obj, obj2);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, m mVar, a aVar, b bVar, List list, int i4, boolean z4, boolean z5, byte[] bArr, HashMap hashMap, p pVar, Looper looper, androidx.media3.exoplayer.upstream.b bVar2, s3 s3Var) {
        if (i4 == 1 || i4 == 3) {
            y0.a.e(bArr);
        }
        this.f6380m = uuid;
        this.f6370c = aVar;
        this.f6371d = bVar;
        this.f6369b = mVar;
        this.f6372e = i4;
        this.f6373f = z4;
        this.f6374g = z5;
        if (bArr != null) {
            this.f6390w = bArr;
            this.a = null;
        } else {
            this.a = Collections.unmodifiableList((List) y0.a.e(list));
        }
        this.f6375h = hashMap;
        this.f6379l = pVar;
        this.f6376i = new y0.i();
        this.f6377j = bVar2;
        this.f6378k = s3Var;
        this.f6383p = 2;
        this.f6381n = looper;
        this.f6382o = new e(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(Object obj, Object obj2) {
        if (obj == this.f6392y) {
            if (this.f6383p == 2 || t()) {
                this.f6392y = null;
                if (obj2 instanceof Exception) {
                    this.f6370c.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f6369b.f((byte[]) obj2);
                    this.f6370c.b();
                } catch (Exception e4) {
                    this.f6370c.a(e4, true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean E() {
        /*
            r4 = this;
            boolean r0 = r4.t()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            androidx.media3.exoplayer.drm.m r0 = r4.f6369b     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            byte[] r0 = r0.d()     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r4.f6389v = r0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            androidx.media3.exoplayer.drm.m r2 = r4.f6369b     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            e1.s3 r3 = r4.f6378k     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r2.c(r0, r3)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            androidx.media3.exoplayer.drm.m r0 = r4.f6369b     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            byte[] r2 = r4.f6389v     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            d1.b r0 = r0.h(r2)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r4.f6387t = r0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r0 = 3
            r4.f6383p = r0     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            androidx.media3.exoplayer.drm.b r2 = new androidx.media3.exoplayer.drm.b     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r2.<init>()     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            r4.p(r2)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            byte[] r0 = r4.f6389v     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            y0.a.e(r0)     // Catch: java.lang.NoSuchMethodError -> L32 java.lang.Exception -> L34 android.media.NotProvisionedException -> L45
            return r1
        L32:
            r0 = move-exception
            goto L35
        L34:
            r0 = move-exception
        L35:
            boolean r2 = androidx.media3.exoplayer.drm.j.b(r0)
            if (r2 == 0) goto L41
            androidx.media3.exoplayer.drm.DefaultDrmSession$a r0 = r4.f6370c
            r0.c(r4)
            goto L4a
        L41:
            r4.w(r0, r1)
            goto L4a
        L45:
            androidx.media3.exoplayer.drm.DefaultDrmSession$a r0 = r4.f6370c
            r0.c(r4)
        L4a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.drm.DefaultDrmSession.E():boolean");
    }

    private void F(byte[] bArr, int i4, boolean z4) {
        try {
            this.f6391x = this.f6369b.m(bArr, this.a, i4, this.f6375h);
            ((c) n0.h(this.f6386s)).b(2, y0.a.e(this.f6391x), z4);
        } catch (Exception | NoSuchMethodError e4) {
            y(e4, true);
        }
    }

    private boolean H() {
        try {
            this.f6369b.e(this.f6389v, this.f6390w);
            return true;
        } catch (Exception | NoSuchMethodError e4) {
            w(e4, 1);
            return false;
        }
    }

    private void I() {
        if (Thread.currentThread() != this.f6381n.getThread()) {
            y0.n.i("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f6381n.getThread().getName(), new IllegalStateException());
        }
    }

    private void p(y0.h hVar) {
        Iterator it = this.f6376i.elementSet().iterator();
        while (it.hasNext()) {
            hVar.accept((h.a) it.next());
        }
    }

    private void q(boolean z4) {
        if (this.f6374g) {
            return;
        }
        byte[] bArr = (byte[]) n0.h(this.f6389v);
        int i4 = this.f6372e;
        if (i4 != 0 && i4 != 1) {
            if (i4 == 2) {
                if (this.f6390w == null || H()) {
                    F(bArr, 2, z4);
                    return;
                }
                return;
            }
            if (i4 != 3) {
                return;
            }
            y0.a.e(this.f6390w);
            y0.a.e(this.f6389v);
            F(this.f6390w, 3, z4);
            return;
        }
        if (this.f6390w == null) {
            F(bArr, 1, z4);
            return;
        }
        if (this.f6383p == 4 || H()) {
            long r4 = r();
            if (this.f6372e != 0 || r4 > 60) {
                if (r4 <= 0) {
                    w(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f6383p = 4;
                    p(new i1.c());
                    return;
                }
            }
            y0.n.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + r4);
            F(bArr, 2, z4);
        }
    }

    private long r() {
        if (!v0.g.f13927d.equals(this.f6380m)) {
            return Long.MAX_VALUE;
        }
        Pair pair = (Pair) y0.a.e(x.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean t() {
        int i4 = this.f6383p;
        return i4 == 3 || i4 == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(Throwable th, h.a aVar) {
        aVar.l((Exception) th);
    }

    private void w(final Throwable th, int i4) {
        this.f6388u = new DrmSession.DrmSessionException(th, j.a(th, i4));
        y0.n.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            p(new y0.h() { // from class: androidx.media3.exoplayer.drm.c
                @Override // y0.h
                public final void accept(Object obj) {
                    DefaultDrmSession.u(th, (h.a) obj);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!j.c(th) && !j.b(th)) {
                throw ((Error) th);
            }
        }
        if (this.f6383p != 4) {
            this.f6383p = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Object obj, Object obj2) {
        if (obj == this.f6391x && t()) {
            this.f6391x = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                y((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (this.f6372e == 3) {
                    this.f6369b.k((byte[]) n0.h(this.f6390w), bArr);
                    p(new i1.a());
                    return;
                }
                byte[] k4 = this.f6369b.k(this.f6389v, bArr);
                int i4 = this.f6372e;
                if ((i4 == 2 || (i4 == 0 && this.f6390w != null)) && k4 != null && k4.length != 0) {
                    this.f6390w = k4;
                }
                this.f6383p = 4;
                p(new i1.b());
            } catch (Exception e4) {
                e = e4;
                y(e, true);
            } catch (NoSuchMethodError e5) {
                e = e5;
                y(e, true);
            }
        }
    }

    private void y(Throwable th, boolean z4) {
        if ((th instanceof NotProvisionedException) || j.b(th)) {
            this.f6370c.c(this);
        } else {
            w(th, z4 ? 1 : 2);
        }
    }

    private void z() {
        if (this.f6372e == 0 && this.f6383p == 4) {
            n0.h(this.f6389v);
            q(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(int i4) {
        if (i4 != 2) {
            return;
        }
        z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B() {
        if (E()) {
            q(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C(Exception exc, boolean z4) {
        w(exc, z4 ? 1 : 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G() {
        this.f6392y = this.f6369b.b();
        ((c) n0.h(this.f6386s)).b(1, y0.a.e(this.f6392y), true);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID a() {
        I();
        return this.f6380m;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean b() {
        I();
        return this.f6373f;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final d1.b c() {
        I();
        return this.f6387t;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void d(h.a aVar) {
        I();
        if (this.f6384q < 0) {
            y0.n.c("DefaultDrmSession", "Session reference count less than zero: " + this.f6384q);
            this.f6384q = 0;
        }
        if (aVar != null) {
            this.f6376i.a(aVar);
        }
        int i4 = this.f6384q + 1;
        this.f6384q = i4;
        if (i4 == 1) {
            y0.a.g(this.f6383p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f6385r = handlerThread;
            handlerThread.start();
            this.f6386s = new c(this.f6385r.getLooper());
            if (E()) {
                q(true);
            }
        } else if (aVar != null && t() && this.f6376i.count(aVar) == 1) {
            aVar.k(this.f6383p);
        }
        this.f6371d.a(this, this.f6384q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public Map e() {
        I();
        byte[] bArr = this.f6389v;
        if (bArr == null) {
            return null;
        }
        return this.f6369b.a(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void f(h.a aVar) {
        I();
        int i4 = this.f6384q;
        if (i4 <= 0) {
            y0.n.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i5 = i4 - 1;
        this.f6384q = i5;
        if (i5 == 0) {
            this.f6383p = 0;
            ((e) n0.h(this.f6382o)).removeCallbacksAndMessages(null);
            ((c) n0.h(this.f6386s)).c();
            this.f6386s = null;
            ((HandlerThread) n0.h(this.f6385r)).quit();
            this.f6385r = null;
            this.f6387t = null;
            this.f6388u = null;
            this.f6391x = null;
            this.f6392y = null;
            byte[] bArr = this.f6389v;
            if (bArr != null) {
                this.f6369b.j(bArr);
                this.f6389v = null;
            }
        }
        if (aVar != null) {
            this.f6376i.b(aVar);
            if (this.f6376i.count(aVar) == 0) {
                aVar.m();
            }
        }
        this.f6371d.b(this, this.f6384q);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean g(String str) {
        I();
        return this.f6369b.i((byte[]) y0.a.i(this.f6389v), str);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final DrmSession.DrmSessionException getError() {
        I();
        if (this.f6383p == 1) {
            return this.f6388u;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int getState() {
        I();
        return this.f6383p;
    }

    public boolean s(byte[] bArr) {
        I();
        return Arrays.equals(this.f6389v, bArr);
    }
}
