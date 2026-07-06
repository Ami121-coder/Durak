package androidx.media3.exoplayer.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import r1.l;
import y0.h0;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
public final class Loader implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final c f7114d = h(false, -9223372036854775807L);

    /* renamed from: e, reason: collision with root package name */
    public static final c f7115e = h(true, -9223372036854775807L);

    /* renamed from: f, reason: collision with root package name */
    public static final c f7116f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f7117g;
    private final ExecutorService a;

    /* renamed from: b, reason: collision with root package name */
    private d f7118b;

    /* renamed from: c, reason: collision with root package name */
    private IOException f7119c;

    /* loaded from: classes.dex */
    public static final class UnexpectedLoaderException extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public UnexpectedLoaderException(java.lang.Throwable r4) {
            /*
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Unexpected "
                r0.append(r1)
                java.lang.Class r1 = r4.getClass()
                java.lang.String r1 = r1.getSimpleName()
                r0.append(r1)
                java.lang.String r1 = r4.getMessage()
                if (r1 == 0) goto L31
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = ": "
                r1.append(r2)
                java.lang.String r2 = r4.getMessage()
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                goto L33
            L31:
                java.lang.String r1 = ""
            L33:
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r3.<init>(r0, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.upstream.Loader.UnexpectedLoaderException.<init>(java.lang.Throwable):void");
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        c f(e eVar, long j2, long j4, IOException iOException, int i4);

        void k(e eVar, long j2, long j4);

        void l(e eVar, long j2, long j4, boolean z4);
    }

    /* loaded from: classes.dex */
    public static final class c {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final long f7120b;

        private c(int i4, long j2) {
            this.a = i4;
            this.f7120b = j2;
        }

        public boolean c() {
            int i4 = this.a;
            return i4 == 0 || i4 == 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class d extends Handler implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final int f7121b;

        /* renamed from: c, reason: collision with root package name */
        private final e f7122c;

        /* renamed from: d, reason: collision with root package name */
        private final long f7123d;

        /* renamed from: e, reason: collision with root package name */
        private b f7124e;

        /* renamed from: f, reason: collision with root package name */
        private IOException f7125f;

        /* renamed from: g, reason: collision with root package name */
        private int f7126g;

        /* renamed from: h, reason: collision with root package name */
        private Thread f7127h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f7128i;

        /* renamed from: j, reason: collision with root package name */
        private volatile boolean f7129j;

        public d(Looper looper, e eVar, b bVar, int i4, long j2) {
            super(looper);
            this.f7122c = eVar;
            this.f7124e = bVar;
            this.f7121b = i4;
            this.f7123d = j2;
        }

        private void b() {
            this.f7125f = null;
            Loader.this.a.execute((Runnable) y0.a.e(Loader.this.f7118b));
        }

        private void c() {
            Loader.this.f7118b = null;
        }

        private long d() {
            return Math.min((this.f7126g - 1) * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, 5000);
        }

        public void a(boolean z4) {
            this.f7129j = z4;
            this.f7125f = null;
            if (hasMessages(1)) {
                this.f7128i = true;
                removeMessages(1);
                if (!z4) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f7128i = true;
                        this.f7122c.b();
                        Thread thread = this.f7127h;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z4) {
                c();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                ((b) y0.a.e(this.f7124e)).l(this.f7122c, elapsedRealtime, elapsedRealtime - this.f7123d, true);
                this.f7124e = null;
            }
        }

        public void e(int i4) {
            IOException iOException = this.f7125f;
            if (iOException != null && this.f7126g > i4) {
                throw iOException;
            }
        }

        public void f(long j2) {
            y0.a.g(Loader.this.f7118b == null);
            Loader.this.f7118b = this;
            if (j2 > 0) {
                sendEmptyMessageDelayed(1, j2);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f7129j) {
                return;
            }
            int i4 = message.what;
            if (i4 == 1) {
                b();
                return;
            }
            if (i4 == 4) {
                throw ((Error) message.obj);
            }
            c();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.f7123d;
            b bVar = (b) y0.a.e(this.f7124e);
            if (this.f7128i) {
                bVar.l(this.f7122c, elapsedRealtime, j2, false);
                return;
            }
            int i5 = message.what;
            if (i5 == 2) {
                try {
                    bVar.k(this.f7122c, elapsedRealtime, j2);
                    return;
                } catch (RuntimeException e4) {
                    n.d("LoadTask", "Unexpected exception handling load completed", e4);
                    Loader.this.f7119c = new UnexpectedLoaderException(e4);
                    return;
                }
            }
            if (i5 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f7125f = iOException;
            int i6 = this.f7126g + 1;
            this.f7126g = i6;
            c f4 = bVar.f(this.f7122c, elapsedRealtime, j2, iOException, i6);
            if (f4.a == 3) {
                Loader.this.f7119c = this.f7125f;
            } else if (f4.a != 2) {
                if (f4.a == 1) {
                    this.f7126g = 1;
                }
                f(f4.f7120b != -9223372036854775807L ? f4.f7120b : d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z4;
            try {
                synchronized (this) {
                    z4 = this.f7128i;
                    this.f7127h = Thread.currentThread();
                }
                if (!z4) {
                    h0.a("load:" + this.f7122c.getClass().getSimpleName());
                    try {
                        this.f7122c.load();
                        h0.b();
                    } catch (Throwable th) {
                        h0.b();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.f7127h = null;
                    Thread.interrupted();
                }
                if (this.f7129j) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e4) {
                if (this.f7129j) {
                    return;
                }
                obtainMessage(3, e4).sendToTarget();
            } catch (Error e5) {
                if (!this.f7129j) {
                    n.d("LoadTask", "Unexpected error loading stream", e5);
                    obtainMessage(4, e5).sendToTarget();
                }
                throw e5;
            } catch (Exception e6) {
                if (this.f7129j) {
                    return;
                }
                n.d("LoadTask", "Unexpected exception loading stream", e6);
                obtainMessage(3, new UnexpectedLoaderException(e6)).sendToTarget();
            } catch (OutOfMemoryError e7) {
                if (this.f7129j) {
                    return;
                }
                n.d("LoadTask", "OutOfMemory error loading stream", e7);
                obtainMessage(3, new UnexpectedLoaderException(e7)).sendToTarget();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void b();

        void load();
    }

    /* loaded from: classes.dex */
    public interface f {
        void h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class g implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final f f7131b;

        public g(f fVar) {
            this.f7131b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7131b.h();
        }
    }

    static {
        long j2 = -9223372036854775807L;
        f7116f = new c(2, j2);
        f7117g = new c(3, j2);
    }

    public Loader(String str) {
        this.a = n0.H0("ExoPlayer:Loader:" + str);
    }

    public static c h(boolean z4, long j2) {
        return new c(z4 ? 1 : 0, j2);
    }

    @Override // r1.l
    public void a() {
        k(RecyclerView.UNDEFINED_DURATION);
    }

    public void f() {
        ((d) y0.a.i(this.f7118b)).a(false);
    }

    public void g() {
        this.f7119c = null;
    }

    public boolean i() {
        return this.f7119c != null;
    }

    public boolean j() {
        return this.f7118b != null;
    }

    public void k(int i4) {
        IOException iOException = this.f7119c;
        if (iOException != null) {
            throw iOException;
        }
        d dVar = this.f7118b;
        if (dVar != null) {
            if (i4 == Integer.MIN_VALUE) {
                i4 = dVar.f7121b;
            }
            dVar.e(i4);
        }
    }

    public void l() {
        m(null);
    }

    public void m(f fVar) {
        d dVar = this.f7118b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.a.execute(new g(fVar));
        }
        this.a.shutdown();
    }

    public long n(e eVar, b bVar, int i4) {
        Looper looper = (Looper) y0.a.i(Looper.myLooper());
        this.f7119c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, eVar, bVar, i4, elapsedRealtime).f(0L);
        return elapsedRealtime;
    }
}
