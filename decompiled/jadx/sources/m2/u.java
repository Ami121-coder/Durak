package m2;

import y0.b0;

/* loaded from: classes.dex */
final class u {
    public d a;

    /* renamed from: b, reason: collision with root package name */
    public long f12768b;

    /* renamed from: c, reason: collision with root package name */
    public long f12769c;

    /* renamed from: d, reason: collision with root package name */
    public long f12770d;

    /* renamed from: e, reason: collision with root package name */
    public int f12771e;

    /* renamed from: f, reason: collision with root package name */
    public int f12772f;

    /* renamed from: l, reason: collision with root package name */
    public boolean f12778l;

    /* renamed from: n, reason: collision with root package name */
    public t f12780n;

    /* renamed from: p, reason: collision with root package name */
    public boolean f12782p;

    /* renamed from: q, reason: collision with root package name */
    public long f12783q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f12784r;

    /* renamed from: g, reason: collision with root package name */
    public long[] f12773g = new long[0];

    /* renamed from: h, reason: collision with root package name */
    public int[] f12774h = new int[0];

    /* renamed from: i, reason: collision with root package name */
    public int[] f12775i = new int[0];

    /* renamed from: j, reason: collision with root package name */
    public long[] f12776j = new long[0];

    /* renamed from: k, reason: collision with root package name */
    public boolean[] f12777k = new boolean[0];

    /* renamed from: m, reason: collision with root package name */
    public boolean[] f12779m = new boolean[0];

    /* renamed from: o, reason: collision with root package name */
    public final b0 f12781o = new b0();

    public void a(v1.s sVar) {
        sVar.readFully(this.f12781o.e(), 0, this.f12781o.g());
        this.f12781o.U(0);
        this.f12782p = false;
    }

    public void b(b0 b0Var) {
        b0Var.l(this.f12781o.e(), 0, this.f12781o.g());
        this.f12781o.U(0);
        this.f12782p = false;
    }

    public long c(int i4) {
        return this.f12776j[i4];
    }

    public void d(int i4) {
        this.f12781o.Q(i4);
        this.f12778l = true;
        this.f12782p = true;
    }

    public void e(int i4, int i5) {
        this.f12771e = i4;
        this.f12772f = i5;
        if (this.f12774h.length < i4) {
            this.f12773g = new long[i4];
            this.f12774h = new int[i4];
        }
        if (this.f12775i.length < i5) {
            int i6 = (i5 * g.j.N0) / 100;
            this.f12775i = new int[i6];
            this.f12776j = new long[i6];
            this.f12777k = new boolean[i6];
            this.f12779m = new boolean[i6];
        }
    }

    public void f() {
        this.f12771e = 0;
        this.f12783q = 0L;
        this.f12784r = false;
        this.f12778l = false;
        this.f12782p = false;
        this.f12780n = null;
    }

    public boolean g(int i4) {
        return this.f12778l && this.f12779m[i4];
    }
}
