package y2;

import y0.b0;

/* loaded from: classes.dex */
final class c0$a {
    private final m a;

    /* renamed from: b, reason: collision with root package name */
    private final y0.g0 f14637b;

    /* renamed from: c, reason: collision with root package name */
    private final y0.a0 f14638c = new y0.a0(new byte[64]);

    /* renamed from: d, reason: collision with root package name */
    private boolean f14639d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14640e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14641f;

    /* renamed from: g, reason: collision with root package name */
    private int f14642g;

    /* renamed from: h, reason: collision with root package name */
    private long f14643h;

    public c0$a(m mVar, y0.g0 g0Var) {
        this.a = mVar;
        this.f14637b = g0Var;
    }

    private void b() {
        this.f14638c.r(8);
        this.f14639d = this.f14638c.g();
        this.f14640e = this.f14638c.g();
        this.f14638c.r(6);
        this.f14642g = this.f14638c.h(8);
    }

    private void c() {
        this.f14643h = 0L;
        if (this.f14639d) {
            this.f14638c.r(4);
            this.f14638c.r(1);
            this.f14638c.r(1);
            long h4 = (this.f14638c.h(3) << 30) | (this.f14638c.h(15) << 15) | this.f14638c.h(15);
            this.f14638c.r(1);
            if (!this.f14641f && this.f14640e) {
                this.f14638c.r(4);
                this.f14638c.r(1);
                this.f14638c.r(1);
                this.f14638c.r(1);
                this.f14637b.b((this.f14638c.h(3) << 30) | (this.f14638c.h(15) << 15) | this.f14638c.h(15));
                this.f14641f = true;
            }
            this.f14643h = this.f14637b.b(h4);
        }
    }

    public void a(b0 b0Var) {
        b0Var.l(this.f14638c.a, 0, 3);
        this.f14638c.p(0);
        b();
        b0Var.l(this.f14638c.a, 0, this.f14642g);
        this.f14638c.p(0);
        c();
        this.a.f(this.f14643h, 4);
        this.a.a(b0Var);
        this.a.e(false);
    }

    public void d() {
        this.f14641f = false;
        this.a.c();
    }
}
