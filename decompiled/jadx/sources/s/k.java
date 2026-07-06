package s;

/* loaded from: classes.dex */
public class k implements m {

    /* renamed from: c, reason: collision with root package name */
    private double f13509c;

    /* renamed from: d, reason: collision with root package name */
    private double f13510d;

    /* renamed from: e, reason: collision with root package name */
    private double f13511e;

    /* renamed from: f, reason: collision with root package name */
    private float f13512f;

    /* renamed from: g, reason: collision with root package name */
    private float f13513g;

    /* renamed from: h, reason: collision with root package name */
    private float f13514h;

    /* renamed from: i, reason: collision with root package name */
    private float f13515i;

    /* renamed from: j, reason: collision with root package name */
    private float f13516j;
    double a = 0.5d;

    /* renamed from: b, reason: collision with root package name */
    private boolean f13508b = false;

    /* renamed from: k, reason: collision with root package name */
    private int f13517k = 0;

    private void c(double d3) {
        if (d3 <= 0.0d) {
            return;
        }
        double d4 = this.f13509c;
        double d5 = this.a;
        int sqrt = (int) ((9.0d / ((Math.sqrt(d4 / this.f13515i) * d3) * 4.0d)) + 1.0d);
        double d6 = d3 / sqrt;
        int i4 = 0;
        while (i4 < sqrt) {
            float f4 = this.f13513g;
            double d7 = this.f13510d;
            float f5 = this.f13514h;
            double d8 = d4;
            double d9 = ((-d4) * (f4 - d7)) - (f5 * d5);
            float f6 = this.f13515i;
            double d10 = d5;
            double d11 = f5 + (((d9 / f6) * d6) / 2.0d);
            double d12 = ((((-((f4 + ((d6 * d11) / 2.0d)) - d7)) * d8) - (d11 * d10)) / f6) * d6;
            double d13 = f5 + (d12 / 2.0d);
            float f7 = f5 + ((float) d12);
            this.f13514h = f7;
            float f8 = f4 + ((float) (d13 * d6));
            this.f13513g = f8;
            int i5 = this.f13517k;
            if (i5 > 0) {
                if (f8 < 0.0f && (i5 & 1) == 1) {
                    this.f13513g = -f8;
                    this.f13514h = -f7;
                }
                float f9 = this.f13513g;
                if (f9 > 1.0f && (i5 & 2) == 2) {
                    this.f13513g = 2.0f - f9;
                    this.f13514h = -this.f13514h;
                }
            }
            i4++;
            d4 = d8;
            d5 = d10;
        }
    }

    @Override // s.m
    public float a() {
        return 0.0f;
    }

    @Override // s.m
    public boolean b() {
        double d3 = this.f13513g - this.f13510d;
        double d4 = this.f13509c;
        double d5 = this.f13514h;
        return Math.sqrt((((d5 * d5) * ((double) this.f13515i)) + ((d4 * d3) * d3)) / d4) <= ((double) this.f13516j);
    }

    public void d(float f4, float f5, float f6, float f7, float f8, float f9, float f10, int i4) {
        this.f13510d = f5;
        this.a = f9;
        this.f13508b = false;
        this.f13513g = f4;
        this.f13511e = f6;
        this.f13509c = f8;
        this.f13515i = f7;
        this.f13516j = f10;
        this.f13517k = i4;
        this.f13512f = 0.0f;
    }

    @Override // s.m
    public float getInterpolation(float f4) {
        c(f4 - this.f13512f);
        this.f13512f = f4;
        if (b()) {
            this.f13513g = (float) this.f13510d;
        }
        return this.f13513g;
    }
}
