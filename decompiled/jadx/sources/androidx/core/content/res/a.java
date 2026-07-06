package androidx.core.content.res;

/* loaded from: classes.dex */
public class a {
    private final float a;

    /* renamed from: b, reason: collision with root package name */
    private final float f4531b;

    /* renamed from: c, reason: collision with root package name */
    private final float f4532c;

    /* renamed from: d, reason: collision with root package name */
    private final float f4533d;

    /* renamed from: e, reason: collision with root package name */
    private final float f4534e;

    /* renamed from: f, reason: collision with root package name */
    private final float f4535f;

    /* renamed from: g, reason: collision with root package name */
    private final float f4536g;

    /* renamed from: h, reason: collision with root package name */
    private final float f4537h;

    /* renamed from: i, reason: collision with root package name */
    private final float f4538i;

    a(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        this.a = f4;
        this.f4531b = f5;
        this.f4532c = f6;
        this.f4533d = f7;
        this.f4534e = f8;
        this.f4535f = f9;
        this.f4536g = f10;
        this.f4537h = f11;
        this.f4538i = f12;
    }

    private static a b(float f4, float f5, float f6) {
        float f7 = 100.0f;
        float f8 = 1000.0f;
        float f9 = 0.0f;
        a aVar = null;
        float f10 = 1000.0f;
        while (Math.abs(f9 - f7) > 0.01f) {
            float f11 = ((f7 - f9) / 2.0f) + f9;
            int p4 = e(f11, f5, f4).p();
            float b2 = b.b(p4);
            float abs = Math.abs(f6 - b2);
            if (abs < 0.2f) {
                a c2 = c(p4);
                float a = c2.a(e(c2.k(), c2.i(), f4));
                if (a <= 1.0f) {
                    aVar = c2;
                    f8 = abs;
                    f10 = a;
                }
            }
            if (f8 == 0.0f && f10 == 0.0f) {
                break;
            }
            if (b2 < f6) {
                f9 = f11;
            } else {
                f7 = f11;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a c(int i4) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        d(i4, l.f4564k, fArr, fArr2);
        return new a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    static void d(int i4, l lVar, float[] fArr, float[] fArr2) {
        b.f(i4, fArr2);
        float[][] fArr3 = b.a;
        float f4 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f5 = fArr4[0] * f4;
        float f6 = fArr2[1];
        float f7 = f5 + (fArr4[1] * f6);
        float f8 = fArr2[2];
        float f9 = f7 + (fArr4[2] * f8);
        float[] fArr5 = fArr3[1];
        float f10 = (fArr5[0] * f4) + (fArr5[1] * f6) + (fArr5[2] * f8);
        float[] fArr6 = fArr3[2];
        float f11 = (f4 * fArr6[0]) + (f6 * fArr6[1]) + (f8 * fArr6[2]);
        float f12 = lVar.i()[0] * f9;
        float f13 = lVar.i()[1] * f10;
        float f14 = lVar.i()[2] * f11;
        float pow = (float) Math.pow((lVar.c() * Math.abs(f12)) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow((lVar.c() * Math.abs(f13)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((lVar.c() * Math.abs(f14)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f12) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f13) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f14) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d3 = signum3;
        float f15 = ((float) (((signum * 11.0d) + (signum2 * (-12.0d))) + d3)) / 11.0f;
        float f16 = ((float) ((signum + signum2) - (d3 * 2.0d))) / 9.0f;
        float f17 = signum2 * 20.0f;
        float f18 = (((signum * 20.0f) + f17) + (21.0f * signum3)) / 20.0f;
        float f19 = (((signum * 40.0f) + f17) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f16, f15)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f20 = (3.1415927f * atan2) / 180.0f;
        float pow4 = ((float) Math.pow((f19 * lVar.f()) / lVar.a(), lVar.b() * lVar.j())) * 100.0f;
        float b2 = (4.0f / lVar.b()) * ((float) Math.sqrt(pow4 / 100.0f)) * (lVar.a() + 4.0f) * lVar.d();
        float sqrt = ((float) Math.sqrt(pow4 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, lVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) atan2) < 20.14d ? 360.0f + atan2 : atan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * lVar.g()) * lVar.h()) * ((float) Math.sqrt((f15 * f15) + (f16 * f16)))) / (f18 + 0.305f), 0.9d));
        float d4 = lVar.d() * sqrt;
        float sqrt2 = ((float) Math.sqrt((r7 * lVar.b()) / (lVar.a() + 4.0f))) * 50.0f;
        float f21 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((0.0228f * d4) + 1.0f)) * 43.85965f;
        double d5 = f20;
        float cos = ((float) Math.cos(d5)) * log;
        float sin = log * ((float) Math.sin(d5));
        fArr2[0] = atan2;
        fArr2[1] = sqrt;
        if (fArr != null) {
            fArr[0] = pow4;
            fArr[1] = b2;
            fArr[2] = d4;
            fArr[3] = sqrt2;
            fArr[4] = f21;
            fArr[5] = cos;
            fArr[6] = sin;
        }
    }

    private static a e(float f4, float f5, float f6) {
        return f(f4, f5, f6, l.f4564k);
    }

    private static a f(float f4, float f5, float f6, l lVar) {
        float b2 = (4.0f / lVar.b()) * ((float) Math.sqrt(f4 / 100.0d)) * (lVar.a() + 4.0f) * lVar.d();
        float d3 = f5 * lVar.d();
        float sqrt = ((float) Math.sqrt(((f5 / ((float) Math.sqrt(r4))) * lVar.b()) / (lVar.a() + 4.0f))) * 50.0f;
        float f7 = (1.7f * f4) / ((0.007f * f4) + 1.0f);
        float log = ((float) Math.log((d3 * 0.0228d) + 1.0d)) * 43.85965f;
        double d4 = (3.1415927f * f6) / 180.0f;
        return new a(f6, f5, f4, b2, d3, sqrt, f7, log * ((float) Math.cos(d4)), log * ((float) Math.sin(d4)));
    }

    public static int m(float f4, float f5, float f6) {
        return n(f4, f5, f6, l.f4564k);
    }

    static int n(float f4, float f5, float f6, l lVar) {
        if (f5 < 1.0d || Math.round(f6) <= 0.0d || Math.round(f6) >= 100.0d) {
            return b.a(f6);
        }
        float min = f4 < 0.0f ? 0.0f : Math.min(360.0f, f4);
        a aVar = null;
        boolean z4 = true;
        float f7 = 0.0f;
        float f8 = f5;
        while (Math.abs(f7 - f5) >= 0.4f) {
            a b2 = b(min, f8, f6);
            if (!z4) {
                if (b2 == null) {
                    f5 = f8;
                } else {
                    f7 = f8;
                    aVar = b2;
                }
                f8 = ((f5 - f7) / 2.0f) + f7;
            } else {
                if (b2 != null) {
                    return b2.o(lVar);
                }
                f8 = ((f5 - f7) / 2.0f) + f7;
                z4 = false;
            }
        }
        return aVar == null ? b.a(f6) : aVar.o(lVar);
    }

    float a(a aVar) {
        float l4 = l() - aVar.l();
        float g4 = g() - aVar.g();
        float h4 = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((l4 * l4) + (g4 * g4) + (h4 * h4)), 0.63d) * 1.41d);
    }

    float g() {
        return this.f4537h;
    }

    float h() {
        return this.f4538i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f4531b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.a;
    }

    float k() {
        return this.f4532c;
    }

    float l() {
        return this.f4536g;
    }

    int o(l lVar) {
        float pow = (float) Math.pow(((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(k() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, lVar.e()), 0.73d), 1.1111111111111112d);
        double j2 = (j() * 3.1415927f) / 180.0f;
        float cos = ((float) (Math.cos(2.0d + j2) + 3.8d)) * 0.25f;
        float a = lVar.a() * ((float) Math.pow(k() / 100.0d, (1.0d / lVar.b()) / lVar.j()));
        float g4 = cos * 3846.1538f * lVar.g() * lVar.h();
        float f4 = a / lVar.f();
        float sin = (float) Math.sin(j2);
        float cos2 = (float) Math.cos(j2);
        float f5 = (((0.305f + f4) * 23.0f) * pow) / (((g4 * 23.0f) + ((11.0f * pow) * cos2)) + ((pow * 108.0f) * sin));
        float f6 = cos2 * f5;
        float f7 = f5 * sin;
        float f8 = f4 * 460.0f;
        float f9 = (((451.0f * f6) + f8) + (288.0f * f7)) / 1403.0f;
        float f10 = ((f8 - (891.0f * f6)) - (261.0f * f7)) / 1403.0f;
        float signum = Math.signum(f9) * (100.0f / lVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f9) * 27.13d) / (400.0d - Math.abs(f9))), 2.380952380952381d));
        float signum2 = Math.signum(f10) * (100.0f / lVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f10) * 27.13d) / (400.0d - Math.abs(f10))), 2.380952380952381d));
        float signum3 = Math.signum(((f8 - (f6 * 220.0f)) - (f7 * 6300.0f)) / 1403.0f) * (100.0f / lVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r8) * 27.13d) / (400.0d - Math.abs(r8))), 2.380952380952381d));
        float f11 = signum / lVar.i()[0];
        float f12 = signum2 / lVar.i()[1];
        float f13 = signum3 / lVar.i()[2];
        float[][] fArr = b.f4539b;
        float[] fArr2 = fArr[0];
        float f14 = (fArr2[0] * f11) + (fArr2[1] * f12) + (fArr2[2] * f13);
        float[] fArr3 = fArr[1];
        float f15 = (fArr3[0] * f11) + (fArr3[1] * f12) + (fArr3[2] * f13);
        float[] fArr4 = fArr[2];
        return androidx.core.graphics.a.a(f14, f15, (f11 * fArr4[0]) + (f12 * fArr4[1]) + (f13 * fArr4[2]));
    }

    int p() {
        return o(l.f4564k);
    }
}
