package androidx.media3.exoplayer;

import android.os.SystemClock;
import com.google.common.primitives.Longs;
import v0.r;

/* loaded from: classes.dex */
public final class q implements o1 {
    private final float a;

    /* renamed from: b, reason: collision with root package name */
    private final float f6757b;

    /* renamed from: c, reason: collision with root package name */
    private final long f6758c;

    /* renamed from: d, reason: collision with root package name */
    private final float f6759d;

    /* renamed from: e, reason: collision with root package name */
    private final long f6760e;

    /* renamed from: f, reason: collision with root package name */
    private final long f6761f;

    /* renamed from: g, reason: collision with root package name */
    private final float f6762g;

    /* renamed from: h, reason: collision with root package name */
    private long f6763h;

    /* renamed from: i, reason: collision with root package name */
    private long f6764i;

    /* renamed from: j, reason: collision with root package name */
    private long f6765j;

    /* renamed from: k, reason: collision with root package name */
    private long f6766k;

    /* renamed from: l, reason: collision with root package name */
    private long f6767l;

    /* renamed from: m, reason: collision with root package name */
    private long f6768m;

    /* renamed from: n, reason: collision with root package name */
    private float f6769n;

    /* renamed from: o, reason: collision with root package name */
    private float f6770o;

    /* renamed from: p, reason: collision with root package name */
    private float f6771p;

    /* renamed from: q, reason: collision with root package name */
    private long f6772q;

    /* renamed from: r, reason: collision with root package name */
    private long f6773r;

    /* renamed from: s, reason: collision with root package name */
    private long f6774s;

    /* loaded from: classes.dex */
    public static final class b {
        private float a = 0.97f;

        /* renamed from: b, reason: collision with root package name */
        private float f6775b = 1.03f;

        /* renamed from: c, reason: collision with root package name */
        private long f6776c = 1000;

        /* renamed from: d, reason: collision with root package name */
        private float f6777d = 1.0E-7f;

        /* renamed from: e, reason: collision with root package name */
        private long f6778e = y0.n0.G0(20);

        /* renamed from: f, reason: collision with root package name */
        private long f6779f = y0.n0.G0(500);

        /* renamed from: g, reason: collision with root package name */
        private float f6780g = 0.999f;

        public q a() {
            return new q(this.a, this.f6775b, this.f6776c, this.f6777d, this.f6778e, this.f6779f, this.f6780g);
        }
    }

    private q(float f4, float f5, long j2, float f6, long j4, long j5, float f7) {
        this.a = f4;
        this.f6757b = f5;
        this.f6758c = j2;
        this.f6759d = f6;
        this.f6760e = j4;
        this.f6761f = j5;
        this.f6762g = f7;
        this.f6763h = -9223372036854775807L;
        this.f6764i = -9223372036854775807L;
        this.f6766k = -9223372036854775807L;
        this.f6767l = -9223372036854775807L;
        this.f6770o = f4;
        this.f6769n = f5;
        this.f6771p = 1.0f;
        this.f6772q = -9223372036854775807L;
        this.f6765j = -9223372036854775807L;
        this.f6768m = -9223372036854775807L;
        this.f6773r = -9223372036854775807L;
        this.f6774s = -9223372036854775807L;
    }

    private void f(long j2) {
        long j4 = this.f6773r + (this.f6774s * 3);
        if (this.f6768m > j4) {
            float G0 = (float) y0.n0.G0(this.f6758c);
            this.f6768m = Longs.max(new long[]{j4, this.f6765j, this.f6768m - (((this.f6771p - 1.0f) * G0) + ((this.f6769n - 1.0f) * G0))});
            return;
        }
        long p4 = y0.n0.p(j2 - (Math.max(0.0f, this.f6771p - 1.0f) / this.f6759d), this.f6768m, j4);
        this.f6768m = p4;
        long j5 = this.f6767l;
        if (j5 == -9223372036854775807L || p4 <= j5) {
            return;
        }
        this.f6768m = j5;
    }

    private void g() {
        long j2;
        long j4 = this.f6763h;
        if (j4 != -9223372036854775807L) {
            j2 = this.f6764i;
            if (j2 == -9223372036854775807L) {
                long j5 = this.f6766k;
                if (j5 != -9223372036854775807L && j4 < j5) {
                    j4 = j5;
                }
                j2 = this.f6767l;
                if (j2 == -9223372036854775807L || j4 <= j2) {
                    j2 = j4;
                }
            }
        } else {
            j2 = -9223372036854775807L;
        }
        if (this.f6765j == j2) {
            return;
        }
        this.f6765j = j2;
        this.f6768m = j2;
        this.f6773r = -9223372036854775807L;
        this.f6774s = -9223372036854775807L;
        this.f6772q = -9223372036854775807L;
    }

    private static long h(long j2, long j4, float f4) {
        return (((float) j2) * f4) + ((1.0f - f4) * ((float) j4));
    }

    private void i(long j2, long j4) {
        long j5 = j2 - j4;
        long j6 = this.f6773r;
        if (j6 == -9223372036854775807L) {
            this.f6773r = j5;
            this.f6774s = 0L;
        } else {
            long max = Math.max(j5, h(j6, j5, this.f6762g));
            this.f6773r = max;
            this.f6774s = h(this.f6774s, Math.abs(j5 - max), this.f6762g);
        }
    }

    @Override // androidx.media3.exoplayer.o1
    public float a(long j2, long j4) {
        if (this.f6763h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j2, j4);
        if (this.f6772q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f6772q < this.f6758c) {
            return this.f6771p;
        }
        this.f6772q = SystemClock.elapsedRealtime();
        f(j2);
        long j5 = j2 - this.f6768m;
        if (Math.abs(j5) < this.f6760e) {
            this.f6771p = 1.0f;
        } else {
            this.f6771p = y0.n0.n((this.f6759d * ((float) j5)) + 1.0f, this.f6770o, this.f6769n);
        }
        return this.f6771p;
    }

    @Override // androidx.media3.exoplayer.o1
    public long b() {
        return this.f6768m;
    }

    @Override // androidx.media3.exoplayer.o1
    public void c() {
        long j2 = this.f6768m;
        if (j2 == -9223372036854775807L) {
            return;
        }
        long j4 = j2 + this.f6761f;
        this.f6768m = j4;
        long j5 = this.f6767l;
        if (j5 != -9223372036854775807L && j4 > j5) {
            this.f6768m = j5;
        }
        this.f6772q = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.o1
    public void d(long j2) {
        this.f6764i = j2;
        g();
    }

    @Override // androidx.media3.exoplayer.o1
    public void e(r.g gVar) {
        this.f6763h = y0.n0.G0(gVar.a);
        this.f6766k = y0.n0.G0(gVar.f14055b);
        this.f6767l = y0.n0.G0(gVar.f14056c);
        float f4 = gVar.f14057d;
        if (f4 == -3.4028235E38f) {
            f4 = this.a;
        }
        this.f6770o = f4;
        float f5 = gVar.f14058e;
        if (f5 == -3.4028235E38f) {
            f5 = this.f6757b;
        }
        this.f6769n = f5;
        if (f4 == 1.0f && f5 == 1.0f) {
            this.f6763h = -9223372036854775807L;
        }
        g();
    }
}
