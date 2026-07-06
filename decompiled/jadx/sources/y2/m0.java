package y2;

import androidx.media3.common.a;
import java.util.List;
import v1.g;
import v1.s0;
import y0.b0;
import y2.k0;

/* loaded from: classes.dex */
final class m0 {
    private final List a;

    /* renamed from: b, reason: collision with root package name */
    private final s0[] f14732b;

    public m0(List list) {
        this.a = list;
        this.f14732b = new s0[list.size()];
    }

    public void a(long j2, b0 b0Var) {
        if (b0Var.a() < 9) {
            return;
        }
        int q4 = b0Var.q();
        int q5 = b0Var.q();
        int H = b0Var.H();
        if (q4 == 434 && q5 == 1195456820 && H == 3) {
            g.b(j2, b0Var, this.f14732b);
        }
    }

    public void b(v1.t tVar, k0.d dVar) {
        for (int i4 = 0; i4 < this.f14732b.length; i4++) {
            dVar.a();
            s0 d3 = tVar.d(dVar.c(), 3);
            a aVar = (a) this.a.get(i4);
            String str = aVar.f5726n;
            y0.a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            d3.b(new a.b().a0(dVar.b()).o0(str).q0(aVar.f5717e).e0(aVar.f5716d).L(aVar.G).b0(aVar.f5729q).K());
            this.f14732b[i4] = d3;
        }
    }
}
