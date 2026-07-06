package s;

/* loaded from: classes.dex */
public class n implements m {
    private float a;

    /* renamed from: b, reason: collision with root package name */
    private float f13519b;

    /* renamed from: c, reason: collision with root package name */
    private float f13520c;

    /* renamed from: d, reason: collision with root package name */
    private float f13521d;

    /* renamed from: e, reason: collision with root package name */
    private float f13522e;

    /* renamed from: f, reason: collision with root package name */
    private float f13523f;

    /* renamed from: g, reason: collision with root package name */
    private float f13524g;

    /* renamed from: h, reason: collision with root package name */
    private float f13525h;

    /* renamed from: i, reason: collision with root package name */
    private float f13526i;

    /* renamed from: j, reason: collision with root package name */
    private int f13527j;

    /* renamed from: k, reason: collision with root package name */
    private String f13528k;

    /* renamed from: m, reason: collision with root package name */
    private float f13530m;

    /* renamed from: n, reason: collision with root package name */
    private float f13531n;

    /* renamed from: o, reason: collision with root package name */
    private float f13532o;

    /* renamed from: l, reason: collision with root package name */
    private boolean f13529l = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f13533p = false;

    private float c(float f4) {
        this.f13533p = false;
        float f5 = this.f13521d;
        if (f4 <= f5) {
            float f6 = this.a;
            return (f6 * f4) + ((((this.f13519b - f6) * f4) * f4) / (f5 * 2.0f));
        }
        int i4 = this.f13527j;
        if (i4 == 1) {
            return this.f13524g;
        }
        float f7 = f4 - f5;
        float f8 = this.f13522e;
        if (f7 < f8) {
            float f9 = this.f13524g;
            float f10 = this.f13519b;
            return f9 + (f10 * f7) + ((((this.f13520c - f10) * f7) * f7) / (f8 * 2.0f));
        }
        if (i4 == 2) {
            return this.f13525h;
        }
        float f11 = f7 - f8;
        float f12 = this.f13523f;
        if (f11 > f12) {
            this.f13533p = true;
            return this.f13526i;
        }
        float f13 = this.f13525h;
        float f14 = this.f13520c;
        return (f13 + (f14 * f11)) - (((f14 * f11) * f11) / (f12 * 2.0f));
    }

    private void f(float f4, float f5, float f6, float f7, float f8) {
        this.f13533p = false;
        this.f13526i = f5;
        if (f4 == 0.0f) {
            f4 = 1.0E-4f;
        }
        float f9 = f4 / f6;
        float f10 = (f9 * f4) / 2.0f;
        if (f4 < 0.0f) {
            float sqrt = (float) Math.sqrt((f5 - ((((-f4) / f6) * f4) / 2.0f)) * f6);
            if (sqrt < f7) {
                this.f13528k = "backward accelerate, decelerate";
                this.f13527j = 2;
                this.a = f4;
                this.f13519b = sqrt;
                this.f13520c = 0.0f;
                float f11 = (sqrt - f4) / f6;
                this.f13521d = f11;
                this.f13522e = sqrt / f6;
                this.f13524g = ((f4 + sqrt) * f11) / 2.0f;
                this.f13525h = f5;
                this.f13526i = f5;
                return;
            }
            this.f13528k = "backward accelerate cruse decelerate";
            this.f13527j = 3;
            this.a = f4;
            this.f13519b = f7;
            this.f13520c = f7;
            float f12 = (f7 - f4) / f6;
            this.f13521d = f12;
            float f13 = f7 / f6;
            this.f13523f = f13;
            float f14 = ((f4 + f7) * f12) / 2.0f;
            float f15 = (f13 * f7) / 2.0f;
            this.f13522e = ((f5 - f14) - f15) / f7;
            this.f13524g = f14;
            this.f13525h = f5 - f15;
            this.f13526i = f5;
            return;
        }
        if (f10 >= f5) {
            this.f13528k = "hard stop";
            this.f13527j = 1;
            this.a = f4;
            this.f13519b = 0.0f;
            this.f13524g = f5;
            this.f13521d = (2.0f * f5) / f4;
            return;
        }
        float f16 = f5 - f10;
        float f17 = f16 / f4;
        if (f17 + f9 < f8) {
            this.f13528k = "cruse decelerate";
            this.f13527j = 2;
            this.a = f4;
            this.f13519b = f4;
            this.f13520c = 0.0f;
            this.f13524g = f16;
            this.f13525h = f5;
            this.f13521d = f17;
            this.f13522e = f9;
            return;
        }
        float sqrt2 = (float) Math.sqrt((f6 * f5) + ((f4 * f4) / 2.0f));
        float f18 = (sqrt2 - f4) / f6;
        this.f13521d = f18;
        float f19 = sqrt2 / f6;
        this.f13522e = f19;
        if (sqrt2 < f7) {
            this.f13528k = "accelerate decelerate";
            this.f13527j = 2;
            this.a = f4;
            this.f13519b = sqrt2;
            this.f13520c = 0.0f;
            this.f13521d = f18;
            this.f13522e = f19;
            this.f13524g = ((f4 + sqrt2) * f18) / 2.0f;
            this.f13525h = f5;
            return;
        }
        this.f13528k = "accelerate cruse decelerate";
        this.f13527j = 3;
        this.a = f4;
        this.f13519b = f7;
        this.f13520c = f7;
        float f20 = (f7 - f4) / f6;
        this.f13521d = f20;
        float f21 = f7 / f6;
        this.f13523f = f21;
        float f22 = ((f4 + f7) * f20) / 2.0f;
        float f23 = (f21 * f7) / 2.0f;
        this.f13522e = ((f5 - f22) - f23) / f7;
        this.f13524g = f22;
        this.f13525h = f5 - f23;
        this.f13526i = f5;
    }

    @Override // s.m
    public float a() {
        return this.f13529l ? -e(this.f13532o) : e(this.f13532o);
    }

    @Override // s.m
    public boolean b() {
        return a() < 1.0E-5f && Math.abs(this.f13526i - this.f13531n) < 1.0E-5f;
    }

    public void d(float f4, float f5, float f6, float f7, float f8, float f9) {
        this.f13533p = false;
        this.f13530m = f4;
        boolean z4 = f4 > f5;
        this.f13529l = z4;
        if (z4) {
            f(-f6, f4 - f5, f8, f9, f7);
        } else {
            f(f6, f5 - f4, f8, f9, f7);
        }
    }

    public float e(float f4) {
        float f5 = this.f13521d;
        if (f4 <= f5) {
            float f6 = this.a;
            return f6 + (((this.f13519b - f6) * f4) / f5);
        }
        int i4 = this.f13527j;
        if (i4 == 1) {
            return 0.0f;
        }
        float f7 = f4 - f5;
        float f8 = this.f13522e;
        if (f7 < f8) {
            float f9 = this.f13519b;
            return f9 + (((this.f13520c - f9) * f7) / f8);
        }
        if (i4 == 2) {
            return 0.0f;
        }
        float f10 = f7 - f8;
        float f11 = this.f13523f;
        if (f10 >= f11) {
            return 0.0f;
        }
        float f12 = this.f13520c;
        return f12 - ((f10 * f12) / f11);
    }

    @Override // s.m
    public float getInterpolation(float f4) {
        float c2 = c(f4);
        this.f13531n = c2;
        this.f13532o = f4;
        return this.f13529l ? this.f13530m - c2 : this.f13530m + c2;
    }
}
