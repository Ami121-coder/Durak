package androidx.media3.exoplayer;

/* loaded from: classes.dex */
public final class v2 {

    /* renamed from: c, reason: collision with root package name */
    public static final v2 f7173c;

    /* renamed from: d, reason: collision with root package name */
    public static final v2 f7174d;

    /* renamed from: e, reason: collision with root package name */
    public static final v2 f7175e;

    /* renamed from: f, reason: collision with root package name */
    public static final v2 f7176f;

    /* renamed from: g, reason: collision with root package name */
    public static final v2 f7177g;
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7178b;

    static {
        v2 v2Var = new v2(0L, 0L);
        f7173c = v2Var;
        f7174d = new v2(Long.MAX_VALUE, Long.MAX_VALUE);
        f7175e = new v2(Long.MAX_VALUE, 0L);
        f7176f = new v2(0L, Long.MAX_VALUE);
        f7177g = v2Var;
    }

    public v2(long j2, long j4) {
        y0.a.a(j2 >= 0);
        y0.a.a(j4 >= 0);
        this.a = j2;
        this.f7178b = j4;
    }

    public long a(long j2, long j4, long j5) {
        long j6 = this.a;
        if (j6 == 0 && this.f7178b == 0) {
            return j2;
        }
        long d12 = y0.n0.d1(j2, j6, Long.MIN_VALUE);
        long b2 = y0.n0.b(j2, this.f7178b, Long.MAX_VALUE);
        boolean z4 = false;
        boolean z5 = d12 <= j4 && j4 <= b2;
        if (d12 <= j5 && j5 <= b2) {
            z4 = true;
        }
        return (z5 && z4) ? Math.abs(j4 - j2) <= Math.abs(j5 - j2) ? j4 : j5 : z5 ? j4 : z4 ? j5 : d12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v2.class != obj.getClass()) {
            return false;
        }
        v2 v2Var = (v2) obj;
        return this.a == v2Var.a && this.f7178b == v2Var.f7178b;
    }

    public int hashCode() {
        return (((int) this.a) * 31) + ((int) this.f7178b);
    }
}
