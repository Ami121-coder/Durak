package s;

/* loaded from: classes.dex */
public class p {
    float a;

    /* renamed from: b, reason: collision with root package name */
    float f13544b;

    /* renamed from: c, reason: collision with root package name */
    float f13545c;

    /* renamed from: d, reason: collision with root package name */
    float f13546d;

    /* renamed from: e, reason: collision with root package name */
    float f13547e;

    /* renamed from: f, reason: collision with root package name */
    float f13548f;

    public void a(float f4, float f5, int i4, int i5, float[] fArr) {
        float f6 = fArr[0];
        float f7 = fArr[1];
        float f8 = (f5 - 0.5f) * 2.0f;
        float f9 = f6 + this.f13545c;
        float f10 = f7 + this.f13546d;
        float f11 = f9 + (this.a * (f4 - 0.5f) * 2.0f);
        float f12 = f10 + (this.f13544b * f8);
        float radians = (float) Math.toRadians(this.f13548f);
        float radians2 = (float) Math.toRadians(this.f13547e);
        double d3 = radians;
        double d4 = i5 * f8;
        float sin = f11 + (((float) ((((-i4) * r7) * Math.sin(d3)) - (Math.cos(d3) * d4))) * radians2);
        float cos = f12 + (radians2 * ((float) (((i4 * r7) * Math.cos(d3)) - (d4 * Math.sin(d3)))));
        fArr[0] = sin;
        fArr[1] = cos;
    }

    public void b() {
        this.f13547e = 0.0f;
        this.f13546d = 0.0f;
        this.f13545c = 0.0f;
        this.f13544b = 0.0f;
        this.a = 0.0f;
    }

    public void c(e eVar, float f4) {
        if (eVar != null) {
            this.f13547e = eVar.b(f4);
        }
    }

    public void d(j jVar, float f4) {
        if (jVar != null) {
            this.f13547e = jVar.b(f4);
            this.f13548f = jVar.a(f4);
        }
    }

    public void e(e eVar, e eVar2, float f4) {
        if (eVar != null) {
            this.a = eVar.b(f4);
        }
        if (eVar2 != null) {
            this.f13544b = eVar2.b(f4);
        }
    }

    public void f(j jVar, j jVar2, float f4) {
        if (jVar != null) {
            this.a = jVar.b(f4);
        }
        if (jVar2 != null) {
            this.f13544b = jVar2.b(f4);
        }
    }

    public void g(e eVar, e eVar2, float f4) {
        if (eVar != null) {
            this.f13545c = eVar.b(f4);
        }
        if (eVar2 != null) {
            this.f13546d = eVar2.b(f4);
        }
    }

    public void h(j jVar, j jVar2, float f4) {
        if (jVar != null) {
            this.f13545c = jVar.b(f4);
        }
        if (jVar2 != null) {
            this.f13546d = jVar2.b(f4);
        }
    }
}
