package v2;

import android.text.Layout;

/* loaded from: classes.dex */
final class g {
    private String a;

    /* renamed from: b, reason: collision with root package name */
    private int f14318b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14319c;

    /* renamed from: d, reason: collision with root package name */
    private int f14320d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14321e;

    /* renamed from: k, reason: collision with root package name */
    private float f14327k;

    /* renamed from: l, reason: collision with root package name */
    private String f14328l;

    /* renamed from: o, reason: collision with root package name */
    private Layout.Alignment f14331o;

    /* renamed from: p, reason: collision with root package name */
    private Layout.Alignment f14332p;

    /* renamed from: r, reason: collision with root package name */
    private b f14334r;

    /* renamed from: f, reason: collision with root package name */
    private int f14322f = -1;

    /* renamed from: g, reason: collision with root package name */
    private int f14323g = -1;

    /* renamed from: h, reason: collision with root package name */
    private int f14324h = -1;

    /* renamed from: i, reason: collision with root package name */
    private int f14325i = -1;

    /* renamed from: j, reason: collision with root package name */
    private int f14326j = -1;

    /* renamed from: m, reason: collision with root package name */
    private int f14329m = -1;

    /* renamed from: n, reason: collision with root package name */
    private int f14330n = -1;

    /* renamed from: q, reason: collision with root package name */
    private int f14333q = -1;

    /* renamed from: s, reason: collision with root package name */
    private float f14335s = Float.MAX_VALUE;

    private g r(g gVar, boolean z4) {
        int i4;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f14319c && gVar.f14319c) {
                w(gVar.f14318b);
            }
            if (this.f14324h == -1) {
                this.f14324h = gVar.f14324h;
            }
            if (this.f14325i == -1) {
                this.f14325i = gVar.f14325i;
            }
            if (this.a == null && (str = gVar.a) != null) {
                this.a = str;
            }
            if (this.f14322f == -1) {
                this.f14322f = gVar.f14322f;
            }
            if (this.f14323g == -1) {
                this.f14323g = gVar.f14323g;
            }
            if (this.f14330n == -1) {
                this.f14330n = gVar.f14330n;
            }
            if (this.f14331o == null && (alignment2 = gVar.f14331o) != null) {
                this.f14331o = alignment2;
            }
            if (this.f14332p == null && (alignment = gVar.f14332p) != null) {
                this.f14332p = alignment;
            }
            if (this.f14333q == -1) {
                this.f14333q = gVar.f14333q;
            }
            if (this.f14326j == -1) {
                this.f14326j = gVar.f14326j;
                this.f14327k = gVar.f14327k;
            }
            if (this.f14334r == null) {
                this.f14334r = gVar.f14334r;
            }
            if (this.f14335s == Float.MAX_VALUE) {
                this.f14335s = gVar.f14335s;
            }
            if (z4 && !this.f14321e && gVar.f14321e) {
                u(gVar.f14320d);
            }
            if (z4 && this.f14329m == -1 && (i4 = gVar.f14329m) != -1) {
                this.f14329m = i4;
            }
        }
        return this;
    }

    public g A(String str) {
        this.f14328l = str;
        return this;
    }

    public g B(boolean z4) {
        this.f14325i = z4 ? 1 : 0;
        return this;
    }

    public g C(boolean z4) {
        this.f14322f = z4 ? 1 : 0;
        return this;
    }

    public g D(Layout.Alignment alignment) {
        this.f14332p = alignment;
        return this;
    }

    public g E(int i4) {
        this.f14330n = i4;
        return this;
    }

    public g F(int i4) {
        this.f14329m = i4;
        return this;
    }

    public g G(float f4) {
        this.f14335s = f4;
        return this;
    }

    public g H(Layout.Alignment alignment) {
        this.f14331o = alignment;
        return this;
    }

    public g I(boolean z4) {
        this.f14333q = z4 ? 1 : 0;
        return this;
    }

    public g J(b bVar) {
        this.f14334r = bVar;
        return this;
    }

    public g K(boolean z4) {
        this.f14323g = z4 ? 1 : 0;
        return this;
    }

    public g a(g gVar) {
        return r(gVar, true);
    }

    public int b() {
        if (this.f14321e) {
            return this.f14320d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.f14319c) {
            return this.f14318b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String d() {
        return this.a;
    }

    public float e() {
        return this.f14327k;
    }

    public int f() {
        return this.f14326j;
    }

    public String g() {
        return this.f14328l;
    }

    public Layout.Alignment h() {
        return this.f14332p;
    }

    public int i() {
        return this.f14330n;
    }

    public int j() {
        return this.f14329m;
    }

    public float k() {
        return this.f14335s;
    }

    public int l() {
        int i4 = this.f14324h;
        if (i4 == -1 && this.f14325i == -1) {
            return -1;
        }
        return (i4 == 1 ? 1 : 0) | (this.f14325i == 1 ? 2 : 0);
    }

    public Layout.Alignment m() {
        return this.f14331o;
    }

    public boolean n() {
        return this.f14333q == 1;
    }

    public b o() {
        return this.f14334r;
    }

    public boolean p() {
        return this.f14321e;
    }

    public boolean q() {
        return this.f14319c;
    }

    public boolean s() {
        return this.f14322f == 1;
    }

    public boolean t() {
        return this.f14323g == 1;
    }

    public g u(int i4) {
        this.f14320d = i4;
        this.f14321e = true;
        return this;
    }

    public g v(boolean z4) {
        this.f14324h = z4 ? 1 : 0;
        return this;
    }

    public g w(int i4) {
        this.f14318b = i4;
        this.f14319c = true;
        return this;
    }

    public g x(String str) {
        this.a = str;
        return this;
    }

    public g y(float f4) {
        this.f14327k = f4;
        return this;
    }

    public g z(int i4) {
        this.f14326j = i4;
        return this;
    }
}
