package z2;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import v1.s;
import v1.s0;
import v1.t;
import y0.n0;

/* loaded from: classes.dex */
final class b$c implements b$b {
    private final t a;

    /* renamed from: b, reason: collision with root package name */
    private final s0 f14985b;

    /* renamed from: c, reason: collision with root package name */
    private final c f14986c;

    /* renamed from: d, reason: collision with root package name */
    private final a f14987d;

    /* renamed from: e, reason: collision with root package name */
    private final int f14988e;

    /* renamed from: f, reason: collision with root package name */
    private long f14989f;

    /* renamed from: g, reason: collision with root package name */
    private int f14990g;

    /* renamed from: h, reason: collision with root package name */
    private long f14991h;

    public b$c(t tVar, s0 s0Var, c cVar, String str, int i4) {
        this.a = tVar;
        this.f14985b = s0Var;
        this.f14986c = cVar;
        int i5 = (cVar.f14992b * cVar.f14996f) / 8;
        if (cVar.f14995e == i5) {
            int i6 = cVar.f14993c;
            int i7 = i6 * i5 * 8;
            int max = Math.max(i5, (i6 * i5) / 10);
            this.f14988e = max;
            this.f14987d = new a.b().o0(str).M(i7).j0(i7).f0(max).N(cVar.f14992b).p0(cVar.f14993c).i0(i4).K();
            return;
        }
        throw ParserException.a("Expected block size: " + i5 + "; got: " + cVar.f14995e, null);
    }

    @Override // z2.b$b
    public boolean a(s sVar, long j2) {
        int i4;
        int i5;
        long j4 = j2;
        while (j4 > 0 && (i4 = this.f14990g) < (i5 = this.f14988e)) {
            int d3 = this.f14985b.d(sVar, (int) Math.min(i5 - i4, j4), true);
            if (d3 == -1) {
                j4 = 0;
            } else {
                this.f14990g += d3;
                j4 -= d3;
            }
        }
        int i6 = this.f14986c.f14995e;
        int i7 = this.f14990g / i6;
        if (i7 > 0) {
            long S0 = this.f14989f + n0.S0(this.f14991h, 1000000L, r1.f14993c);
            int i8 = i7 * i6;
            int i9 = this.f14990g - i8;
            this.f14985b.a(S0, 1, i8, i9, null);
            this.f14991h += i7;
            this.f14990g = i9;
        }
        return j4 <= 0;
    }

    @Override // z2.b$b
    public void b(int i4, long j2) {
        this.a.e(new e(this.f14986c, 1, i4, j2));
        this.f14985b.b(this.f14987d);
    }

    @Override // z2.b$b
    public void c(long j2) {
        this.f14989f = j2;
        this.f14990g = 0;
        this.f14991h = 0L;
    }
}
