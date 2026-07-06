package y2;

import androidx.media3.common.a;
import v1.i0;
import v1.s0;
import y0.a;
import y0.b0;
import y2.k0;

/* loaded from: classes.dex */
public final class t implements m {
    private final b0 a;

    /* renamed from: b, reason: collision with root package name */
    private final i0.a f14874b;

    /* renamed from: c, reason: collision with root package name */
    private final String f14875c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14876d;

    /* renamed from: e, reason: collision with root package name */
    private s0 f14877e;

    /* renamed from: f, reason: collision with root package name */
    private String f14878f;

    /* renamed from: g, reason: collision with root package name */
    private int f14879g;

    /* renamed from: h, reason: collision with root package name */
    private int f14880h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14881i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f14882j;

    /* renamed from: k, reason: collision with root package name */
    private long f14883k;

    /* renamed from: l, reason: collision with root package name */
    private int f14884l;

    /* renamed from: m, reason: collision with root package name */
    private long f14885m;

    public t() {
        this(null, 0);
    }

    public t(String str, int i4) {
        this.f14879g = 0;
        b0 b0Var = new b0(4);
        this.a = b0Var;
        b0Var.e()[0] = -1;
        this.f14874b = new i0.a();
        this.f14885m = -9223372036854775807L;
        this.f14875c = str;
        this.f14876d = i4;
    }

    private void b(b0 b0Var) {
        byte[] e4 = b0Var.e();
        int g4 = b0Var.g();
        for (int f4 = b0Var.f(); f4 < g4; f4++) {
            byte b2 = e4[f4];
            boolean z4 = (b2 & 255) == 255;
            boolean z5 = this.f14882j && (b2 & 224) == 224;
            this.f14882j = z4;
            if (z5) {
                b0Var.U(f4 + 1);
                this.f14882j = false;
                this.a.e()[1] = e4[f4];
                this.f14880h = 2;
                this.f14879g = 1;
                return;
            }
        }
        b0Var.U(g4);
    }

    private void g(b0 b0Var) {
        int min = Math.min(b0Var.a(), this.f14884l - this.f14880h);
        this.f14877e.e(b0Var, min);
        int i4 = this.f14880h + min;
        this.f14880h = i4;
        if (i4 < this.f14884l) {
            return;
        }
        a.g(this.f14885m != -9223372036854775807L);
        this.f14877e.a(this.f14885m, 1, this.f14884l, 0, null);
        this.f14885m += this.f14883k;
        this.f14880h = 0;
        this.f14879g = 0;
    }

    private void h(b0 b0Var) {
        int min = Math.min(b0Var.a(), 4 - this.f14880h);
        b0Var.l(this.a.e(), this.f14880h, min);
        int i4 = this.f14880h + min;
        this.f14880h = i4;
        if (i4 < 4) {
            return;
        }
        this.a.U(0);
        if (!this.f14874b.a(this.a.q())) {
            this.f14880h = 0;
            this.f14879g = 1;
            return;
        }
        this.f14884l = this.f14874b.f14228c;
        if (!this.f14881i) {
            this.f14883k = (r8.f14232g * 1000000) / r8.f14229d;
            this.f14877e.b(new a.b().a0(this.f14878f).o0(this.f14874b.f14227b).f0(4096).N(this.f14874b.f14230e).p0(this.f14874b.f14229d).e0(this.f14875c).m0(this.f14876d).K());
            this.f14881i = true;
        }
        this.a.U(0);
        this.f14877e.e(this.a, 4);
        this.f14879g = 2;
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        y0.a.i(this.f14877e);
        while (b0Var.a() > 0) {
            int i4 = this.f14879g;
            if (i4 == 0) {
                b(b0Var);
            } else if (i4 == 1) {
                h(b0Var);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException();
                }
                g(b0Var);
            }
        }
    }

    @Override // y2.m
    public void c() {
        this.f14879g = 0;
        this.f14880h = 0;
        this.f14882j = false;
        this.f14885m = -9223372036854775807L;
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14878f = dVar.b();
        this.f14877e = tVar.d(dVar.c(), 1);
    }

    @Override // y2.m
    public void e(boolean z4) {
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14885m = j2;
    }
}
