package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;
import java.lang.reflect.Method;
import y0.n0;

/* loaded from: classes.dex */
final class g {
    private long A;
    private long B;
    private long C;
    private long D;
    private boolean E;
    private long F;
    private long G;
    private boolean H;
    private long I;
    private y0.d J;
    private final a a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f6185b;

    /* renamed from: c, reason: collision with root package name */
    private AudioTrack f6186c;

    /* renamed from: d, reason: collision with root package name */
    private int f6187d;

    /* renamed from: e, reason: collision with root package name */
    private int f6188e;

    /* renamed from: f, reason: collision with root package name */
    private f f6189f;

    /* renamed from: g, reason: collision with root package name */
    private int f6190g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6191h;

    /* renamed from: i, reason: collision with root package name */
    private long f6192i;

    /* renamed from: j, reason: collision with root package name */
    private float f6193j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6194k;

    /* renamed from: l, reason: collision with root package name */
    private long f6195l;

    /* renamed from: m, reason: collision with root package name */
    private long f6196m;

    /* renamed from: n, reason: collision with root package name */
    private Method f6197n;

    /* renamed from: o, reason: collision with root package name */
    private long f6198o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f6199p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f6200q;

    /* renamed from: r, reason: collision with root package name */
    private long f6201r;

    /* renamed from: s, reason: collision with root package name */
    private long f6202s;

    /* renamed from: t, reason: collision with root package name */
    private long f6203t;

    /* renamed from: u, reason: collision with root package name */
    private long f6204u;

    /* renamed from: v, reason: collision with root package name */
    private long f6205v;

    /* renamed from: w, reason: collision with root package name */
    private int f6206w;

    /* renamed from: x, reason: collision with root package name */
    private int f6207x;

    /* renamed from: y, reason: collision with root package name */
    private long f6208y;

    /* renamed from: z, reason: collision with root package name */
    private long f6209z;

    /* loaded from: classes.dex */
    public interface a {
        void a(int i4, long j2);

        void b(long j2);

        void c(long j2, long j4, long j5, long j6);

        void d(long j2);

        void e(long j2, long j4, long j5, long j6);
    }

    public g(a aVar) {
        this.a = (a) y0.a.e(aVar);
        try {
            this.f6197n = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f6185b = new long[10];
        this.J = y0.d.a;
    }

    private boolean b() {
        return this.f6191h && ((AudioTrack) y0.a.e(this.f6186c)).getPlayState() == 2 && e() == 0;
    }

    private long e() {
        long elapsedRealtime = this.J.elapsedRealtime();
        if (this.f6208y != -9223372036854775807L) {
            if (((AudioTrack) y0.a.e(this.f6186c)).getPlayState() == 2) {
                return this.A;
            }
            return Math.min(this.B, this.A + n0.E(n0.a0(n0.G0(elapsedRealtime) - this.f6208y, this.f6193j), this.f6190g));
        }
        if (elapsedRealtime - this.f6202s >= 5) {
            w(elapsedRealtime);
            this.f6202s = elapsedRealtime;
        }
        return this.f6203t + this.I + (this.f6204u << 32);
    }

    private long f() {
        return n0.R0(e(), this.f6190g);
    }

    private void l(long j2) {
        f fVar = (f) y0.a.e(this.f6189f);
        if (fVar.f(j2)) {
            long d3 = fVar.d();
            long c2 = fVar.c();
            long f4 = f();
            if (Math.abs(d3 - j2) > 5000000) {
                this.a.e(c2, d3, j2, f4);
                fVar.g();
            } else if (Math.abs(n0.R0(c2, this.f6190g) - f4) <= 5000000) {
                fVar.a();
            } else {
                this.a.c(c2, d3, j2, f4);
                fVar.g();
            }
        }
    }

    private void m() {
        long nanoTime = this.J.nanoTime() / 1000;
        if (nanoTime - this.f6196m >= 30000) {
            long f4 = f();
            if (f4 != 0) {
                this.f6185b[this.f6206w] = n0.f0(f4, this.f6193j) - nanoTime;
                this.f6206w = (this.f6206w + 1) % 10;
                int i4 = this.f6207x;
                if (i4 < 10) {
                    this.f6207x = i4 + 1;
                }
                this.f6196m = nanoTime;
                this.f6195l = 0L;
                int i5 = 0;
                while (true) {
                    int i6 = this.f6207x;
                    if (i5 >= i6) {
                        break;
                    }
                    this.f6195l += this.f6185b[i5] / i6;
                    i5++;
                }
            } else {
                return;
            }
        }
        if (this.f6191h) {
            return;
        }
        l(nanoTime);
        n(nanoTime);
    }

    private void n(long j2) {
        Method method;
        if (!this.f6200q || (method = this.f6197n) == null || j2 - this.f6201r < 500000) {
            return;
        }
        try {
            long intValue = (((Integer) n0.h((Integer) method.invoke(y0.a.e(this.f6186c), new Object[0]))).intValue() * 1000) - this.f6192i;
            this.f6198o = intValue;
            long max = Math.max(intValue, 0L);
            this.f6198o = max;
            if (max > 5000000) {
                this.a.b(max);
                this.f6198o = 0L;
            }
        } catch (Exception unused) {
            this.f6197n = null;
        }
        this.f6201r = j2;
    }

    private static boolean o(int i4) {
        return n0.a < 23 && (i4 == 5 || i4 == 6);
    }

    private void r() {
        this.f6195l = 0L;
        this.f6207x = 0;
        this.f6206w = 0;
        this.f6196m = 0L;
        this.D = 0L;
        this.G = 0L;
        this.f6194k = false;
    }

    private void w(long j2) {
        int playState = ((AudioTrack) y0.a.e(this.f6186c)).getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = r0.getPlaybackHeadPosition() & 4294967295L;
        if (this.f6191h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f6205v = this.f6203t;
            }
            playbackHeadPosition += this.f6205v;
        }
        if (n0.a <= 29) {
            if (playbackHeadPosition == 0 && this.f6203t > 0 && playState == 3) {
                if (this.f6209z == -9223372036854775807L) {
                    this.f6209z = j2;
                    return;
                }
                return;
            }
            this.f6209z = -9223372036854775807L;
        }
        long j4 = this.f6203t;
        if (j4 > playbackHeadPosition) {
            if (this.H) {
                this.I += j4;
                this.H = false;
            } else {
                this.f6204u++;
            }
        }
        this.f6203t = playbackHeadPosition;
    }

    public void a() {
        this.H = true;
        f fVar = this.f6189f;
        if (fVar != null) {
            fVar.b();
        }
    }

    public int c(long j2) {
        return this.f6188e - ((int) (j2 - (e() * this.f6187d)));
    }

    public long d(boolean z4) {
        long f4;
        if (((AudioTrack) y0.a.e(this.f6186c)).getPlayState() == 3) {
            m();
        }
        long nanoTime = this.J.nanoTime() / 1000;
        f fVar = (f) y0.a.e(this.f6189f);
        boolean e4 = fVar.e();
        if (e4) {
            f4 = n0.R0(fVar.c(), this.f6190g) + n0.a0(nanoTime - fVar.d(), this.f6193j);
        } else {
            f4 = this.f6207x == 0 ? f() : n0.a0(this.f6195l + nanoTime, this.f6193j);
            if (!z4) {
                f4 = Math.max(0L, f4 - this.f6198o);
            }
        }
        if (this.E != e4) {
            this.G = this.D;
            this.F = this.C;
        }
        long j2 = nanoTime - this.G;
        if (j2 < 1000000) {
            long a02 = this.F + n0.a0(j2, this.f6193j);
            long j4 = (j2 * 1000) / 1000000;
            f4 = ((f4 * j4) + ((1000 - j4) * a02)) / 1000;
        }
        if (!this.f6194k) {
            long j5 = this.C;
            if (f4 > j5) {
                this.f6194k = true;
                this.a.d(this.J.currentTimeMillis() - n0.j1(n0.f0(n0.j1(f4 - j5), this.f6193j)));
            }
        }
        this.D = nanoTime;
        this.C = f4;
        this.E = e4;
        return f4;
    }

    public void g(long j2) {
        this.A = e();
        this.f6208y = n0.G0(this.J.elapsedRealtime());
        this.B = j2;
    }

    public boolean h(long j2) {
        return j2 > n0.E(d(false), this.f6190g) || b();
    }

    public boolean i() {
        return ((AudioTrack) y0.a.e(this.f6186c)).getPlayState() == 3;
    }

    public boolean j(long j2) {
        return this.f6209z != -9223372036854775807L && j2 > 0 && this.J.elapsedRealtime() - this.f6209z >= 200;
    }

    public boolean k(long j2) {
        int playState = ((AudioTrack) y0.a.e(this.f6186c)).getPlayState();
        if (this.f6191h) {
            if (playState == 2) {
                this.f6199p = false;
                return false;
            }
            if (playState == 1 && e() == 0) {
                return false;
            }
        }
        boolean z4 = this.f6199p;
        boolean h4 = h(j2);
        this.f6199p = h4;
        if (z4 && !h4 && playState != 1) {
            this.a.a(this.f6188e, n0.j1(this.f6192i));
        }
        return true;
    }

    public boolean p() {
        r();
        if (this.f6208y == -9223372036854775807L) {
            ((f) y0.a.e(this.f6189f)).h();
            return true;
        }
        this.A = e();
        return false;
    }

    public void q() {
        r();
        this.f6186c = null;
        this.f6189f = null;
    }

    public void s(AudioTrack audioTrack, boolean z4, int i4, int i5, int i6) {
        this.f6186c = audioTrack;
        this.f6187d = i5;
        this.f6188e = i6;
        this.f6189f = new f(audioTrack);
        this.f6190g = audioTrack.getSampleRate();
        this.f6191h = z4 && o(i4);
        boolean x02 = n0.x0(i4);
        this.f6200q = x02;
        this.f6192i = x02 ? n0.R0(i6 / i5, this.f6190g) : -9223372036854775807L;
        this.f6203t = 0L;
        this.f6204u = 0L;
        this.H = false;
        this.I = 0L;
        this.f6205v = 0L;
        this.f6199p = false;
        this.f6208y = -9223372036854775807L;
        this.f6209z = -9223372036854775807L;
        this.f6201r = 0L;
        this.f6198o = 0L;
        this.f6193j = 1.0f;
    }

    public void t(float f4) {
        this.f6193j = f4;
        f fVar = this.f6189f;
        if (fVar != null) {
            fVar.h();
        }
        r();
    }

    public void u(y0.d dVar) {
        this.J = dVar;
    }

    public void v() {
        if (this.f6208y != -9223372036854775807L) {
            this.f6208y = n0.G0(this.J.elapsedRealtime());
        }
        ((f) y0.a.e(this.f6189f)).h();
    }
}
