package t1;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import android.view.Display;
import android.view.Surface;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
public final class k {
    private final d a = new d();

    /* renamed from: b, reason: collision with root package name */
    private final b f13668b;

    /* renamed from: c, reason: collision with root package name */
    private final c f13669c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f13670d;

    /* renamed from: e, reason: collision with root package name */
    private Surface f13671e;

    /* renamed from: f, reason: collision with root package name */
    private float f13672f;

    /* renamed from: g, reason: collision with root package name */
    private float f13673g;

    /* renamed from: h, reason: collision with root package name */
    private float f13674h;

    /* renamed from: i, reason: collision with root package name */
    private float f13675i;

    /* renamed from: j, reason: collision with root package name */
    private int f13676j;

    /* renamed from: k, reason: collision with root package name */
    private long f13677k;

    /* renamed from: l, reason: collision with root package name */
    private long f13678l;

    /* renamed from: m, reason: collision with root package name */
    private long f13679m;

    /* renamed from: n, reason: collision with root package name */
    private long f13680n;

    /* renamed from: o, reason: collision with root package name */
    private long f13681o;

    /* renamed from: p, reason: collision with root package name */
    private long f13682p;

    /* renamed from: q, reason: collision with root package name */
    private long f13683q;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public static void a(Surface surface, float f4) {
            try {
                j.a(surface, f4, f4 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e4) {
                n.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class b implements DisplayManager.DisplayListener {

        /* renamed from: b, reason: collision with root package name */
        private final DisplayManager f13684b;

        public b(DisplayManager displayManager) {
            this.f13684b = displayManager;
        }

        private Display a() {
            return this.f13684b.getDisplay(0);
        }

        public void b() {
            this.f13684b.registerDisplayListener(this, n0.z());
            k.this.p(a());
        }

        public void c() {
            this.f13684b.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i4) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i4) {
            if (i4 == 0) {
                k.this.p(a());
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i4) {
        }
    }

    /* loaded from: classes.dex */
    private static final class c implements Choreographer.FrameCallback, Handler.Callback {

        /* renamed from: g, reason: collision with root package name */
        private static final c f13686g = new c();

        /* renamed from: b, reason: collision with root package name */
        public volatile long f13687b = -9223372036854775807L;

        /* renamed from: c, reason: collision with root package name */
        private final Handler f13688c;

        /* renamed from: d, reason: collision with root package name */
        private final HandlerThread f13689d;

        /* renamed from: e, reason: collision with root package name */
        private Choreographer f13690e;

        /* renamed from: f, reason: collision with root package name */
        private int f13691f;

        private c() {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
            this.f13689d = handlerThread;
            handlerThread.start();
            Handler y4 = n0.y(handlerThread.getLooper(), this);
            this.f13688c = y4;
            y4.sendEmptyMessage(1);
        }

        private void b() {
            Choreographer choreographer = this.f13690e;
            if (choreographer != null) {
                int i4 = this.f13691f + 1;
                this.f13691f = i4;
                if (i4 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
        }

        private void c() {
            try {
                this.f13690e = Choreographer.getInstance();
            } catch (RuntimeException e4) {
                n.i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e4);
            }
        }

        public static c d() {
            return f13686g;
        }

        private void f() {
            Choreographer choreographer = this.f13690e;
            if (choreographer != null) {
                int i4 = this.f13691f - 1;
                this.f13691f = i4;
                if (i4 == 0) {
                    choreographer.removeFrameCallback(this);
                    this.f13687b = -9223372036854775807L;
                }
            }
        }

        public void a() {
            this.f13688c.sendEmptyMessage(2);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j2) {
            this.f13687b = j2;
            ((Choreographer) y0.a.e(this.f13690e)).postFrameCallbackDelayed(this, 500L);
        }

        public void e() {
            this.f13688c.sendEmptyMessage(3);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i4 = message.what;
            if (i4 == 1) {
                c();
                return true;
            }
            if (i4 == 2) {
                b();
                return true;
            }
            if (i4 != 3) {
                return false;
            }
            f();
            return true;
        }
    }

    public k(Context context) {
        b f4 = f(context);
        this.f13668b = f4;
        this.f13669c = f4 != null ? c.d() : null;
        this.f13677k = -9223372036854775807L;
        this.f13678l = -9223372036854775807L;
        this.f13672f = -1.0f;
        this.f13675i = 1.0f;
        this.f13676j = 0;
    }

    private static boolean c(long j2, long j4) {
        return Math.abs(j2 - j4) <= 20000000;
    }

    private void d() {
        Surface surface;
        if (n0.a < 30 || (surface = this.f13671e) == null || this.f13676j == Integer.MIN_VALUE || this.f13674h == 0.0f) {
            return;
        }
        this.f13674h = 0.0f;
        a.a(surface, 0.0f);
    }

    private static long e(long j2, long j4, long j5) {
        long j6;
        long j7 = j4 + (((j2 - j4) / j5) * j5);
        if (j2 <= j7) {
            j6 = j7 - j5;
        } else {
            j7 = j5 + j7;
            j6 = j7;
        }
        return j7 - j2 < j2 - j6 ? j7 : j6;
    }

    private b f(Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return null;
        }
        return new b(displayManager);
    }

    private void n() {
        this.f13679m = 0L;
        this.f13682p = -1L;
        this.f13680n = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            this.f13677k = refreshRate;
            this.f13678l = (refreshRate * 80) / 100;
        } else {
            n.h("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            this.f13677k = -9223372036854775807L;
            this.f13678l = -9223372036854775807L;
        }
    }

    private void q() {
        if (n0.a < 30 || this.f13671e == null) {
            return;
        }
        float b2 = this.a.e() ? this.a.b() : this.f13672f;
        float f4 = this.f13673g;
        if (b2 == f4) {
            return;
        }
        if (b2 != -1.0f && f4 != -1.0f) {
            if (Math.abs(b2 - this.f13673g) < ((!this.a.e() || this.a.d() < 5000000000L) ? 1.0f : 0.02f)) {
                return;
            }
        } else if (b2 == -1.0f && this.a.c() < 30) {
            return;
        }
        this.f13673g = b2;
        r(false);
    }

    private void r(boolean z4) {
        Surface surface;
        float f4;
        if (n0.a < 30 || (surface = this.f13671e) == null || this.f13676j == Integer.MIN_VALUE) {
            return;
        }
        if (this.f13670d) {
            float f5 = this.f13673g;
            if (f5 != -1.0f) {
                f4 = f5 * this.f13675i;
                if (z4 && this.f13674h == f4) {
                    return;
                }
                this.f13674h = f4;
                a.a(surface, f4);
            }
        }
        f4 = 0.0f;
        if (z4) {
        }
        this.f13674h = f4;
        a.a(surface, f4);
    }

    public long b(long j2) {
        long j4;
        c cVar;
        if (this.f13682p != -1 && this.a.e()) {
            long a3 = this.f13683q + (((float) (this.a.a() * (this.f13679m - this.f13682p))) / this.f13675i);
            if (c(j2, a3)) {
                j4 = a3;
                this.f13680n = this.f13679m;
                this.f13681o = j4;
                cVar = this.f13669c;
                if (cVar != null || this.f13677k == -9223372036854775807L) {
                    return j4;
                }
                long j5 = cVar.f13687b;
                return j5 == -9223372036854775807L ? j4 : e(j4, j5, this.f13677k) - this.f13678l;
            }
            n();
        }
        j4 = j2;
        this.f13680n = this.f13679m;
        this.f13681o = j4;
        cVar = this.f13669c;
        if (cVar != null) {
        }
        return j4;
    }

    public void g(float f4) {
        this.f13672f = f4;
        this.a.g();
        q();
    }

    public void h(long j2) {
        long j4 = this.f13680n;
        if (j4 != -1) {
            this.f13682p = j4;
            this.f13683q = this.f13681o;
        }
        this.f13679m++;
        this.a.f(j2 * 1000);
        q();
    }

    public void i(float f4) {
        this.f13675i = f4;
        n();
        r(false);
    }

    public void j() {
        n();
    }

    public void k() {
        this.f13670d = true;
        n();
        if (this.f13668b != null) {
            ((c) y0.a.e(this.f13669c)).a();
            this.f13668b.b();
        }
        r(false);
    }

    public void l() {
        this.f13670d = false;
        b bVar = this.f13668b;
        if (bVar != null) {
            bVar.c();
            ((c) y0.a.e(this.f13669c)).e();
        }
        d();
    }

    public void m(Surface surface) {
        if (surface instanceof PlaceholderSurface) {
            surface = null;
        }
        if (this.f13671e == surface) {
            return;
        }
        d();
        this.f13671e = surface;
        r(true);
    }

    public void o(int i4) {
        if (this.f13676j == i4) {
            return;
        }
        this.f13676j = i4;
        r(true);
    }
}
