package y2;

import y0.b0;
import y0.n0;
import y2.k0;

/* loaded from: classes.dex */
public final class e0 implements k0 {
    private final d0 a;

    /* renamed from: b, reason: collision with root package name */
    private final b0 f14644b = new b0(32);

    /* renamed from: c, reason: collision with root package name */
    private int f14645c;

    /* renamed from: d, reason: collision with root package name */
    private int f14646d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14647e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14648f;

    public e0(d0 d0Var) {
        this.a = d0Var;
    }

    @Override // y2.k0
    public void a(b0 b0Var, int i4) {
        boolean z4 = (i4 & 1) != 0;
        int f4 = z4 ? b0Var.f() + b0Var.H() : -1;
        if (this.f14648f) {
            if (!z4) {
                return;
            }
            this.f14648f = false;
            b0Var.U(f4);
            this.f14646d = 0;
        }
        while (b0Var.a() > 0) {
            int i5 = this.f14646d;
            if (i5 < 3) {
                if (i5 == 0) {
                    int H = b0Var.H();
                    b0Var.U(b0Var.f() - 1);
                    if (H == 255) {
                        this.f14648f = true;
                        return;
                    }
                }
                int min = Math.min(b0Var.a(), 3 - this.f14646d);
                b0Var.l(this.f14644b.e(), this.f14646d, min);
                int i6 = this.f14646d + min;
                this.f14646d = i6;
                if (i6 == 3) {
                    this.f14644b.U(0);
                    this.f14644b.T(3);
                    this.f14644b.V(1);
                    int H2 = this.f14644b.H();
                    int H3 = this.f14644b.H();
                    this.f14647e = (H2 & 128) != 0;
                    this.f14645c = (((H2 & 15) << 8) | H3) + 3;
                    int b2 = this.f14644b.b();
                    int i7 = this.f14645c;
                    if (b2 < i7) {
                        this.f14644b.c(Math.min(4098, Math.max(i7, this.f14644b.b() * 2)));
                    }
                }
            } else {
                int min2 = Math.min(b0Var.a(), this.f14645c - this.f14646d);
                b0Var.l(this.f14644b.e(), this.f14646d, min2);
                int i8 = this.f14646d + min2;
                this.f14646d = i8;
                int i9 = this.f14645c;
                if (i8 != i9) {
                    continue;
                } else {
                    if (!this.f14647e) {
                        this.f14644b.T(i9);
                    } else {
                        if (n0.w(this.f14644b.e(), 0, this.f14645c, -1) != 0) {
                            this.f14648f = true;
                            return;
                        }
                        this.f14644b.T(this.f14645c - 4);
                    }
                    this.f14644b.U(0);
                    this.a.a(this.f14644b);
                    this.f14646d = 0;
                }
            }
        }
    }

    @Override // y2.k0
    public void b(y0.g0 g0Var, v1.t tVar, k0.d dVar) {
        this.a.b(g0Var, tVar, dVar);
        this.f14648f = true;
    }

    @Override // y2.k0
    public void c() {
        this.f14648f = true;
    }
}
