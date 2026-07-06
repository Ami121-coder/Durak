package y2;

import androidx.media3.common.a;
import v1.s0;
import y0.b0;
import y0.n0;
import y2.k0;

/* loaded from: classes.dex */
public final class x implements d0 {
    private a a;

    /* renamed from: b, reason: collision with root package name */
    private y0.g0 f14915b;

    /* renamed from: c, reason: collision with root package name */
    private s0 f14916c;

    public x(String str) {
        this.a = new a.b().o0(str).K();
    }

    private void c() {
        y0.a.i(this.f14915b);
        n0.h(this.f14916c);
    }

    @Override // y2.d0
    public void a(b0 b0Var) {
        c();
        long e4 = this.f14915b.e();
        long f4 = this.f14915b.f();
        if (e4 == -9223372036854775807L || f4 == -9223372036854775807L) {
            return;
        }
        a aVar = this.a;
        if (f4 != aVar.f5731s) {
            a K = aVar.a().s0(f4).K();
            this.a = K;
            this.f14916c.b(K);
        }
        int a = b0Var.a();
        this.f14916c.e(b0Var, a);
        this.f14916c.a(e4, 1, a, 0, null);
    }

    @Override // y2.d0
    public void b(y0.g0 g0Var, v1.t tVar, k0.d dVar) {
        this.f14915b = g0Var;
        dVar.a();
        s0 d3 = tVar.d(dVar.c(), 5);
        this.f14916c = d3;
        d3.b(this.a);
    }
}
