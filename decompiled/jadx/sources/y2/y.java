package y2;

import y0.a;
import y0.b0;
import y2.k0;

/* loaded from: classes.dex */
public final class y implements k0 {
    private final m a;

    /* renamed from: b, reason: collision with root package name */
    private final y0.a0 f14917b = new y0.a0(new byte[10]);

    /* renamed from: c, reason: collision with root package name */
    private int f14918c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f14919d;

    /* renamed from: e, reason: collision with root package name */
    private y0.g0 f14920e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14921f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f14922g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f14923h;

    /* renamed from: i, reason: collision with root package name */
    private int f14924i;

    /* renamed from: j, reason: collision with root package name */
    private int f14925j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f14926k;

    /* renamed from: l, reason: collision with root package name */
    private long f14927l;

    public y(m mVar) {
        this.a = mVar;
    }

    private boolean e(b0 b0Var, byte[] bArr, int i4) {
        int min = Math.min(b0Var.a(), i4 - this.f14919d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            b0Var.V(min);
        } else {
            b0Var.l(bArr, this.f14919d, min);
        }
        int i5 = this.f14919d + min;
        this.f14919d = i5;
        return i5 == i4;
    }

    private boolean f() {
        this.f14917b.p(0);
        int h4 = this.f14917b.h(24);
        if (h4 != 1) {
            y0.n.h("PesReader", "Unexpected start code prefix: " + h4);
            this.f14925j = -1;
            return false;
        }
        this.f14917b.r(8);
        int h5 = this.f14917b.h(16);
        this.f14917b.r(5);
        this.f14926k = this.f14917b.g();
        this.f14917b.r(2);
        this.f14921f = this.f14917b.g();
        this.f14922g = this.f14917b.g();
        this.f14917b.r(6);
        int h6 = this.f14917b.h(8);
        this.f14924i = h6;
        if (h5 == 0) {
            this.f14925j = -1;
        } else {
            int i4 = (h5 - 3) - h6;
            this.f14925j = i4;
            if (i4 < 0) {
                y0.n.h("PesReader", "Found negative packet payload size: " + this.f14925j);
                this.f14925j = -1;
            }
        }
        return true;
    }

    private void g() {
        this.f14917b.p(0);
        this.f14927l = -9223372036854775807L;
        if (this.f14921f) {
            this.f14917b.r(4);
            this.f14917b.r(1);
            this.f14917b.r(1);
            long h4 = (this.f14917b.h(3) << 30) | (this.f14917b.h(15) << 15) | this.f14917b.h(15);
            this.f14917b.r(1);
            if (!this.f14923h && this.f14922g) {
                this.f14917b.r(4);
                this.f14917b.r(1);
                this.f14917b.r(1);
                this.f14917b.r(1);
                this.f14920e.b((this.f14917b.h(3) << 30) | (this.f14917b.h(15) << 15) | this.f14917b.h(15));
                this.f14923h = true;
            }
            this.f14927l = this.f14920e.b(h4);
        }
    }

    private void h(int i4) {
        this.f14918c = i4;
        this.f14919d = 0;
    }

    @Override // y2.k0
    public void a(b0 b0Var, int i4) {
        a.i(this.f14920e);
        if ((i4 & 1) != 0) {
            int i5 = this.f14918c;
            if (i5 != 0 && i5 != 1) {
                if (i5 == 2) {
                    y0.n.h("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i5 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f14925j != -1) {
                        y0.n.h("PesReader", "Unexpected start indicator: expected " + this.f14925j + " more bytes");
                    }
                    this.a.e(b0Var.g() == 0);
                }
            }
            h(1);
        }
        while (b0Var.a() > 0) {
            int i6 = this.f14918c;
            if (i6 == 0) {
                b0Var.V(b0Var.a());
            } else if (i6 != 1) {
                if (i6 == 2) {
                    if (e(b0Var, this.f14917b.a, Math.min(10, this.f14924i)) && e(b0Var, null, this.f14924i)) {
                        g();
                        i4 |= this.f14926k ? 4 : 0;
                        this.a.f(this.f14927l, i4);
                        h(3);
                    }
                } else {
                    if (i6 != 3) {
                        throw new IllegalStateException();
                    }
                    int a = b0Var.a();
                    int i7 = this.f14925j;
                    int i8 = i7 == -1 ? 0 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        b0Var.T(b0Var.f() + a);
                    }
                    this.a.a(b0Var);
                    int i9 = this.f14925j;
                    if (i9 != -1) {
                        int i10 = i9 - a;
                        this.f14925j = i10;
                        if (i10 == 0) {
                            this.a.e(false);
                            h(1);
                        }
                    }
                }
            } else if (e(b0Var, this.f14917b.a, 9)) {
                h(f() ? 2 : 0);
            }
        }
    }

    @Override // y2.k0
    public void b(y0.g0 g0Var, v1.t tVar, k0.d dVar) {
        this.f14920e = g0Var;
        this.a.d(tVar, dVar);
    }

    @Override // y2.k0
    public void c() {
        this.f14918c = 0;
        this.f14919d = 0;
        this.f14923h = false;
        this.a.c();
    }

    public boolean d(boolean z4) {
        return this.f14918c == 3 && this.f14925j == -1 && !(z4 && (this.a instanceof n));
    }
}
