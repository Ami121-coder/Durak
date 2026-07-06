package v1;

import v1.b0;
import v1.m0;

/* loaded from: classes.dex */
public final class a0 implements m0 {
    private final b0 a;

    /* renamed from: b, reason: collision with root package name */
    private final long f14136b;

    public a0(b0 b0Var, long j2) {
        this.a = b0Var;
        this.f14136b = j2;
    }

    private n0 b(long j2, long j4) {
        return new n0((j2 * 1000000) / this.a.f14151e, this.f14136b + j4);
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        y0.a.i(this.a.f14157k);
        b0 b0Var = this.a;
        b0.a aVar = b0Var.f14157k;
        long[] jArr = aVar.a;
        long[] jArr2 = aVar.f14159b;
        int g4 = y0.n0.g(jArr, b0Var.i(j2), true, false);
        n0 b2 = b(g4 == -1 ? 0L : jArr[g4], g4 != -1 ? jArr2[g4] : 0L);
        if (b2.a == j2 || g4 == jArr.length - 1) {
            return new m0.a(b2);
        }
        int i4 = g4 + 1;
        return new m0.a(b2, b(jArr[i4], jArr2[i4]));
    }

    @Override // v1.m0
    public boolean h() {
        return true;
    }

    @Override // v1.m0
    public long k() {
        return this.a.f();
    }
}
