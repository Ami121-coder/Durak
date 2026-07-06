package y2;

import androidx.media3.common.a;
import com.google.common.collect.ImmutableList;
import v1.s0;
import y0.b0;
import y0.n0;
import y2.k0;
import y2.v;

/* loaded from: classes.dex */
public final class u implements m {

    /* renamed from: e, reason: collision with root package name */
    private String f14889e;

    /* renamed from: f, reason: collision with root package name */
    private s0 f14890f;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14893i;

    /* renamed from: k, reason: collision with root package name */
    private int f14895k;

    /* renamed from: l, reason: collision with root package name */
    private int f14896l;

    /* renamed from: n, reason: collision with root package name */
    private int f14898n;

    /* renamed from: o, reason: collision with root package name */
    private int f14899o;

    /* renamed from: s, reason: collision with root package name */
    private int f14903s;

    /* renamed from: u, reason: collision with root package name */
    private boolean f14905u;

    /* renamed from: d, reason: collision with root package name */
    private int f14888d = 0;
    private final b0 a = new b0(new byte[15], 2);

    /* renamed from: b, reason: collision with root package name */
    private final y0.a0 f14886b = new y0.a0();

    /* renamed from: c, reason: collision with root package name */
    private final b0 f14887c = new b0();

    /* renamed from: p, reason: collision with root package name */
    private v.b f14900p = new v.b();

    /* renamed from: q, reason: collision with root package name */
    private int f14901q = -2147483647;

    /* renamed from: r, reason: collision with root package name */
    private int f14902r = -1;

    /* renamed from: t, reason: collision with root package name */
    private long f14904t = -1;

    /* renamed from: j, reason: collision with root package name */
    private boolean f14894j = true;

    /* renamed from: m, reason: collision with root package name */
    private boolean f14897m = true;

    /* renamed from: g, reason: collision with root package name */
    private double f14891g = -9.223372036854776E18d;

    /* renamed from: h, reason: collision with root package name */
    private double f14892h = -9.223372036854776E18d;

    private void b(b0 b0Var, b0 b0Var2, boolean z4) {
        int f4 = b0Var.f();
        int min = Math.min(b0Var.a(), b0Var2.a());
        b0Var.l(b0Var2.e(), b0Var2.f(), min);
        b0Var2.V(min);
        if (z4) {
            b0Var.U(f4);
        }
    }

    private void g() {
        int i4;
        if (this.f14905u) {
            this.f14894j = false;
            i4 = 1;
        } else {
            i4 = 0;
        }
        double d3 = ((this.f14902r - this.f14903s) * 1000000.0d) / this.f14901q;
        long round = Math.round(this.f14891g);
        if (this.f14893i) {
            this.f14893i = false;
            this.f14891g = this.f14892h;
        } else {
            this.f14891g += d3;
        }
        this.f14890f.a(round, i4, this.f14899o, 0, null);
        this.f14905u = false;
        this.f14903s = 0;
        this.f14899o = 0;
    }

    private void h(y0.a0 a0Var) {
        v.c h4 = v.h(a0Var);
        this.f14901q = h4.f14908b;
        this.f14902r = h4.f14909c;
        long j2 = this.f14904t;
        long j4 = this.f14900p.f14906b;
        if (j2 != j4) {
            this.f14904t = j4;
            String str = "mhm1";
            if (h4.a != -1) {
                str = "mhm1" + String.format(".%02X", Integer.valueOf(h4.a));
            }
            byte[] bArr = h4.f14910d;
            this.f14890f.b(new a.b().a0(this.f14889e).o0("audio/mhm1").p0(this.f14901q).O(str).b0((bArr == null || bArr.length <= 0) ? null : ImmutableList.of(n0.f, bArr)).K());
        }
        this.f14905u = true;
    }

    private boolean i() {
        int g4 = this.a.g();
        this.f14886b.o(this.a.e(), g4);
        boolean g5 = v.g(this.f14886b, this.f14900p);
        if (g5) {
            this.f14898n = 0;
            this.f14899o += this.f14900p.f14907c + g4;
        }
        return g5;
    }

    private boolean j(int i4) {
        return i4 == 1 || i4 == 17;
    }

    private boolean k(b0 b0Var) {
        int i4 = this.f14895k;
        if ((i4 & 2) == 0) {
            b0Var.U(b0Var.g());
            return false;
        }
        if ((i4 & 4) != 0) {
            return true;
        }
        while (b0Var.a() > 0) {
            int i5 = this.f14896l << 8;
            this.f14896l = i5;
            int H = i5 | b0Var.H();
            this.f14896l = H;
            if (v.e(H)) {
                b0Var.U(b0Var.f() - 3);
                this.f14896l = 0;
                return true;
            }
        }
        return false;
    }

    private void l(b0 b0Var) {
        int min = Math.min(b0Var.a(), this.f14900p.f14907c - this.f14898n);
        this.f14890f.e(b0Var, min);
        this.f14898n += min;
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        y0.a.i(this.f14890f);
        while (b0Var.a() > 0) {
            int i4 = this.f14888d;
            if (i4 != 0) {
                if (i4 == 1) {
                    b(b0Var, this.a, false);
                    if (this.a.a() != 0) {
                        this.f14897m = false;
                    } else if (i()) {
                        this.a.U(0);
                        s0 s0Var = this.f14890f;
                        b0 b0Var2 = this.a;
                        s0Var.e(b0Var2, b0Var2.g());
                        this.a.Q(2);
                        this.f14887c.Q(this.f14900p.f14907c);
                        this.f14897m = true;
                        this.f14888d = 2;
                    } else if (this.a.g() < 15) {
                        b0 b0Var3 = this.a;
                        b0Var3.T(b0Var3.g() + 1);
                        this.f14897m = false;
                    }
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException();
                    }
                    if (j(this.f14900p.a)) {
                        b(b0Var, this.f14887c, true);
                    }
                    l(b0Var);
                    int i5 = this.f14898n;
                    v.b bVar = this.f14900p;
                    if (i5 == bVar.f14907c) {
                        int i6 = bVar.a;
                        if (i6 == 1) {
                            h(new y0.a0(this.f14887c.e()));
                        } else if (i6 == 17) {
                            this.f14903s = v.f(new y0.a0(this.f14887c.e()));
                        } else if (i6 == 2) {
                            g();
                        }
                        this.f14888d = 1;
                    }
                }
            } else if (k(b0Var)) {
                this.f14888d = 1;
            }
        }
    }

    @Override // y2.m
    public void c() {
        this.f14888d = 0;
        this.f14896l = 0;
        this.a.Q(2);
        this.f14898n = 0;
        this.f14899o = 0;
        this.f14901q = -2147483647;
        this.f14902r = -1;
        this.f14903s = 0;
        this.f14904t = -1L;
        this.f14905u = false;
        this.f14893i = false;
        this.f14897m = true;
        this.f14894j = true;
        this.f14891g = -9.223372036854776E18d;
        this.f14892h = -9.223372036854776E18d;
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14889e = dVar.b();
        this.f14890f = tVar.d(dVar.c(), 1);
    }

    @Override // y2.m
    public void e(boolean z4) {
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14895k = i4;
        if (!this.f14894j && (this.f14899o != 0 || !this.f14897m)) {
            this.f14893i = true;
        }
        if (j2 != -9223372036854775807L) {
            if (this.f14893i) {
                this.f14892h = j2;
            } else {
                this.f14891g = j2;
            }
        }
    }
}
