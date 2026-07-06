package d2;

import v1.d0;
import v1.m0;
import v1.n0;
import v1.s0;
import v1.t;

/* loaded from: classes.dex */
public final class e implements t {

    /* renamed from: b, reason: collision with root package name */
    private final long f8902b;

    /* renamed from: c, reason: collision with root package name */
    private final t f8903c;

    /* loaded from: classes.dex */
    class a extends d0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ m0 f8904b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m0 m0Var, m0 m0Var2) {
            super(m0Var);
            this.f8904b = m0Var2;
        }

        @Override // v1.d0, v1.m0
        public m0.a d(long j2) {
            m0.a d3 = this.f8904b.d(j2);
            n0 n0Var = d3.a;
            n0 n0Var2 = new n0(n0Var.a, n0Var.f14244b + e.this.f8902b);
            n0 n0Var3 = d3.f14241b;
            return new m0.a(n0Var2, new n0(n0Var3.a, n0Var3.f14244b + e.this.f8902b));
        }
    }

    public e(long j2, t tVar) {
        this.f8902b = j2;
        this.f8903c = tVar;
    }

    @Override // v1.t
    public s0 d(int i4, int i5) {
        return this.f8903c.d(i4, i5);
    }

    @Override // v1.t
    public void e(m0 m0Var) {
        this.f8903c.e(new a(m0Var, m0Var));
    }

    @Override // v1.t
    public void i() {
        this.f8903c.i();
    }
}
