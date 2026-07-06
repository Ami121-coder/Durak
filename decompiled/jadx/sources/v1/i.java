package v1;

import v1.m0;

/* loaded from: classes.dex */
public class i implements m0 {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    private final long f14215b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14216c;

    /* renamed from: d, reason: collision with root package name */
    private final long f14217d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14218e;

    /* renamed from: f, reason: collision with root package name */
    private final long f14219f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f14220g;

    public i(long j2, long j4, int i4, int i5, boolean z4) {
        this.a = j2;
        this.f14215b = j4;
        this.f14216c = i5 == -1 ? 1 : i5;
        this.f14218e = i4;
        this.f14220g = z4;
        if (j2 == -1) {
            this.f14217d = -1L;
            this.f14219f = -9223372036854775807L;
        } else {
            this.f14217d = j2 - j4;
            this.f14219f = e(j2, j4, i4);
        }
    }

    private long b(long j2) {
        int i4 = this.f14216c;
        long j4 = (((j2 * this.f14218e) / 8000000) / i4) * i4;
        long j5 = this.f14217d;
        if (j5 != -1) {
            j4 = Math.min(j4, j5 - i4);
        }
        return this.f14215b + Math.max(j4, 0L);
    }

    private static long e(long j2, long j4, int i4) {
        return (Math.max(0L, j2 - j4) * 8000000) / i4;
    }

    public long c(long j2) {
        return e(j2, this.f14215b, this.f14218e);
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        if (this.f14217d == -1 && !this.f14220g) {
            return new m0.a(new n0(0L, this.f14215b));
        }
        long b2 = b(j2);
        long c2 = c(b2);
        n0 n0Var = new n0(c2, b2);
        if (this.f14217d != -1 && c2 < j2) {
            int i4 = this.f14216c;
            if (i4 + b2 < this.a) {
                long j4 = b2 + i4;
                return new m0.a(n0Var, new n0(c(j4), j4));
            }
        }
        return new m0.a(n0Var);
    }

    @Override // v1.m0
    public boolean h() {
        return this.f14217d != -1 || this.f14220g;
    }

    @Override // v1.m0
    public long k() {
        return this.f14219f;
    }
}
