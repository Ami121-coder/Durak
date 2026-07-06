package v1;

import v1.m0;

/* loaded from: classes.dex */
public final class h0 implements m0 {
    private final long[] a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f14212b;

    /* renamed from: c, reason: collision with root package name */
    private final long f14213c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f14214d;

    public h0(long[] jArr, long[] jArr2, long j2) {
        y0.a.a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z4 = length > 0;
        this.f14214d = z4;
        if (!z4 || jArr2[0] <= 0) {
            this.a = jArr;
            this.f14212b = jArr2;
        } else {
            int i4 = length + 1;
            long[] jArr3 = new long[i4];
            this.a = jArr3;
            long[] jArr4 = new long[i4];
            this.f14212b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f14213c = j2;
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        if (!this.f14214d) {
            return new m0.a(n0.f14243c);
        }
        int g4 = y0.n0.g(this.f14212b, j2, true, true);
        n0 n0Var = new n0(this.f14212b[g4], this.a[g4]);
        if (n0Var.a == j2 || g4 == this.f14212b.length - 1) {
            return new m0.a(n0Var);
        }
        int i4 = g4 + 1;
        return new m0.a(n0Var, new n0(this.f14212b[i4], this.a[i4]));
    }

    @Override // v1.m0
    public boolean h() {
        return this.f14214d;
    }

    @Override // v1.m0
    public long k() {
        return this.f14213c;
    }
}
