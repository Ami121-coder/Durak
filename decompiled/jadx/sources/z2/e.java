package z2;

import v1.m0;
import y0.n0;

/* loaded from: classes.dex */
final class e implements m0 {
    private final c a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14999b;

    /* renamed from: c, reason: collision with root package name */
    private final long f15000c;

    /* renamed from: d, reason: collision with root package name */
    private final long f15001d;

    /* renamed from: e, reason: collision with root package name */
    private final long f15002e;

    public e(c cVar, int i4, long j2, long j4) {
        this.a = cVar;
        this.f14999b = i4;
        this.f15000c = j2;
        long j5 = (j4 - j2) / cVar.f14995e;
        this.f15001d = j5;
        this.f15002e = b(j5);
    }

    private long b(long j2) {
        return n0.S0(j2 * this.f14999b, 1000000L, this.a.f14993c);
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        long p4 = n0.p((this.a.f14993c * j2) / (this.f14999b * 1000000), 0L, this.f15001d - 1);
        long j4 = this.f15000c + (this.a.f14995e * p4);
        long b2 = b(p4);
        v1.n0 n0Var = new v1.n0(b2, j4);
        if (b2 >= j2 || p4 == this.f15001d - 1) {
            return new m0.a(n0Var);
        }
        long j5 = p4 + 1;
        return new m0.a(n0Var, new v1.n0(b(j5), this.f15000c + (this.a.f14995e * j5)));
    }

    @Override // v1.m0
    public boolean h() {
        return true;
    }

    @Override // v1.m0
    public long k() {
        return this.f15002e;
    }
}
