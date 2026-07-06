package y2;

import androidx.media3.common.a;
import java.util.List;
import v1.g;
import v1.s0;
import y0.b0;
import y2.k0;

/* loaded from: classes.dex */
public final class f0 {
    private final List a;

    /* renamed from: b, reason: collision with root package name */
    private final s0[] f14662b;

    public f0(List list) {
        this.a = list;
        this.f14662b = new s0[list.size()];
    }

    public void a(long j2, b0 b0Var) {
        g.a(j2, b0Var, this.f14662b);
    }

    public void b(v1.t tVar, k0.d dVar) {
        for (int i4 = 0; i4 < this.f14662b.length; i4++) {
            dVar.a();
            s0 d3 = tVar.d(dVar.c(), 3);
            a aVar = (a) this.a.get(i4);
            String str = aVar.f5726n;
            y0.a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            String str2 = aVar.a;
            if (str2 == null) {
                str2 = dVar.b();
            }
            d3.b(new a.b().a0(str2).o0(str).q0(aVar.f5717e).e0(aVar.f5716d).L(aVar.G).b0(aVar.f5729q).K());
            this.f14662b[i4] = d3;
        }
    }
}
