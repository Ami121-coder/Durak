package y2;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import java.util.Collections;
import v1.a;
import v1.s0;
import y0.b0;
import y2.k0;

/* loaded from: classes.dex */
public final class s implements m {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14853b;

    /* renamed from: c, reason: collision with root package name */
    private final b0 f14854c;

    /* renamed from: d, reason: collision with root package name */
    private final y0.a0 f14855d;

    /* renamed from: e, reason: collision with root package name */
    private s0 f14856e;

    /* renamed from: f, reason: collision with root package name */
    private String f14857f;

    /* renamed from: g, reason: collision with root package name */
    private a f14858g;

    /* renamed from: h, reason: collision with root package name */
    private int f14859h;

    /* renamed from: i, reason: collision with root package name */
    private int f14860i;

    /* renamed from: j, reason: collision with root package name */
    private int f14861j;

    /* renamed from: k, reason: collision with root package name */
    private int f14862k;

    /* renamed from: l, reason: collision with root package name */
    private long f14863l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f14864m;

    /* renamed from: n, reason: collision with root package name */
    private int f14865n;

    /* renamed from: o, reason: collision with root package name */
    private int f14866o;

    /* renamed from: p, reason: collision with root package name */
    private int f14867p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f14868q;

    /* renamed from: r, reason: collision with root package name */
    private long f14869r;

    /* renamed from: s, reason: collision with root package name */
    private int f14870s;

    /* renamed from: t, reason: collision with root package name */
    private long f14871t;

    /* renamed from: u, reason: collision with root package name */
    private int f14872u;

    /* renamed from: v, reason: collision with root package name */
    private String f14873v;

    public s(String str, int i4) {
        this.a = str;
        this.f14853b = i4;
        b0 b0Var = new b0(1024);
        this.f14854c = b0Var;
        this.f14855d = new y0.a0(b0Var.e());
        this.f14863l = -9223372036854775807L;
    }

    private static long b(y0.a0 a0Var) {
        return a0Var.h((a0Var.h(2) + 1) * 8);
    }

    private void g(y0.a0 a0Var) {
        if (!a0Var.g()) {
            this.f14864m = true;
            l(a0Var);
        } else if (!this.f14864m) {
            return;
        }
        if (this.f14865n != 0) {
            throw ParserException.a(null, null);
        }
        if (this.f14866o != 0) {
            throw ParserException.a(null, null);
        }
        k(a0Var, j(a0Var));
        if (this.f14868q) {
            a0Var.r((int) this.f14869r);
        }
    }

    private int h(y0.a0 a0Var) {
        int b2 = a0Var.b();
        a.b d3 = v1.a.d(a0Var, true);
        this.f14873v = d3.f14135c;
        this.f14870s = d3.a;
        this.f14872u = d3.f14134b;
        return b2 - a0Var.b();
    }

    private void i(y0.a0 a0Var) {
        int h4 = a0Var.h(3);
        this.f14867p = h4;
        if (h4 == 0) {
            a0Var.r(8);
            return;
        }
        if (h4 == 1) {
            a0Var.r(9);
            return;
        }
        if (h4 == 3 || h4 == 4 || h4 == 5) {
            a0Var.r(6);
        } else {
            if (h4 != 6 && h4 != 7) {
                throw new IllegalStateException();
            }
            a0Var.r(1);
        }
    }

    private int j(y0.a0 a0Var) {
        int h4;
        if (this.f14867p != 0) {
            throw ParserException.a(null, null);
        }
        int i4 = 0;
        do {
            h4 = a0Var.h(8);
            i4 += h4;
        } while (h4 == 255);
        return i4;
    }

    private void k(y0.a0 a0Var, int i4) {
        int e4 = a0Var.e();
        if ((e4 & 7) == 0) {
            this.f14854c.U(e4 >> 3);
        } else {
            a0Var.i(this.f14854c.e(), 0, i4 * 8);
            this.f14854c.U(0);
        }
        this.f14856e.e(this.f14854c, i4);
        y0.a.g(this.f14863l != -9223372036854775807L);
        this.f14856e.a(this.f14863l, 1, i4, 0, null);
        this.f14863l += this.f14871t;
    }

    private void l(y0.a0 a0Var) {
        boolean g4;
        int h4 = a0Var.h(1);
        int h5 = h4 == 1 ? a0Var.h(1) : 0;
        this.f14865n = h5;
        if (h5 != 0) {
            throw ParserException.a(null, null);
        }
        if (h4 == 1) {
            b(a0Var);
        }
        if (!a0Var.g()) {
            throw ParserException.a(null, null);
        }
        this.f14866o = a0Var.h(6);
        int h6 = a0Var.h(4);
        int h7 = a0Var.h(3);
        if (h6 != 0 || h7 != 0) {
            throw ParserException.a(null, null);
        }
        if (h4 == 0) {
            int e4 = a0Var.e();
            int h8 = h(a0Var);
            a0Var.p(e4);
            byte[] bArr = new byte[(h8 + 7) / 8];
            a0Var.i(bArr, 0, h8);
            androidx.media3.common.a K = new a.b().a0(this.f14857f).o0("audio/mp4a-latm").O(this.f14873v).N(this.f14872u).p0(this.f14870s).b0(Collections.singletonList(bArr)).e0(this.a).m0(this.f14853b).K();
            if (!K.equals(this.f14858g)) {
                this.f14858g = K;
                this.f14871t = 1024000000 / K.C;
                this.f14856e.b(K);
            }
        } else {
            a0Var.r(((int) b(a0Var)) - h(a0Var));
        }
        i(a0Var);
        boolean g5 = a0Var.g();
        this.f14868q = g5;
        this.f14869r = 0L;
        if (g5) {
            if (h4 == 1) {
                this.f14869r = b(a0Var);
            }
            do {
                g4 = a0Var.g();
                this.f14869r = (this.f14869r << 8) + a0Var.h(8);
            } while (g4);
        }
        if (a0Var.g()) {
            a0Var.r(8);
        }
    }

    private void m(int i4) {
        this.f14854c.Q(i4);
        this.f14855d.n(this.f14854c.e());
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        y0.a.i(this.f14856e);
        while (b0Var.a() > 0) {
            int i4 = this.f14859h;
            if (i4 != 0) {
                if (i4 == 1) {
                    int H = b0Var.H();
                    if ((H & 224) == 224) {
                        this.f14862k = H;
                        this.f14859h = 2;
                    } else if (H != 86) {
                        this.f14859h = 0;
                    }
                } else if (i4 == 2) {
                    int H2 = ((this.f14862k & (-225)) << 8) | b0Var.H();
                    this.f14861j = H2;
                    if (H2 > this.f14854c.e().length) {
                        m(this.f14861j);
                    }
                    this.f14860i = 0;
                    this.f14859h = 3;
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    int min = Math.min(b0Var.a(), this.f14861j - this.f14860i);
                    b0Var.l(this.f14855d.a, this.f14860i, min);
                    int i5 = this.f14860i + min;
                    this.f14860i = i5;
                    if (i5 == this.f14861j) {
                        this.f14855d.p(0);
                        g(this.f14855d);
                        this.f14859h = 0;
                    }
                }
            } else if (b0Var.H() == 86) {
                this.f14859h = 1;
            }
        }
    }

    @Override // y2.m
    public void c() {
        this.f14859h = 0;
        this.f14863l = -9223372036854775807L;
        this.f14864m = false;
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14856e = tVar.d(dVar.c(), 1);
        this.f14857f = dVar.b();
    }

    @Override // y2.m
    public void e(boolean z4) {
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14863l = j2;
    }
}
