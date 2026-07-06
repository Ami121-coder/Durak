package s;

import java.util.Arrays;

/* loaded from: classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    double[] f13496c;

    /* renamed from: d, reason: collision with root package name */
    String f13497d;

    /* renamed from: e, reason: collision with root package name */
    g f13498e;

    /* renamed from: f, reason: collision with root package name */
    int f13499f;
    float[] a = new float[0];

    /* renamed from: b, reason: collision with root package name */
    double[] f13495b = new double[0];

    /* renamed from: g, reason: collision with root package name */
    double f13500g = 6.283185307179586d;

    /* renamed from: h, reason: collision with root package name */
    private boolean f13501h = false;

    public void a(double d3, float f4) {
        int length = this.a.length + 1;
        int binarySearch = Arrays.binarySearch(this.f13495b, d3);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        this.f13495b = Arrays.copyOf(this.f13495b, length);
        this.a = Arrays.copyOf(this.a, length);
        this.f13496c = new double[length];
        double[] dArr = this.f13495b;
        System.arraycopy(dArr, binarySearch, dArr, binarySearch + 1, (length - binarySearch) - 1);
        this.f13495b[binarySearch] = d3;
        this.a[binarySearch] = f4;
        this.f13501h = false;
    }

    double b(double d3) {
        if (d3 <= 0.0d) {
            return 0.0d;
        }
        if (d3 >= 1.0d) {
            return 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f13495b, d3);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        float[] fArr = this.a;
        float f4 = fArr[binarySearch];
        int i4 = binarySearch - 1;
        float f5 = fArr[i4];
        double d4 = f4 - f5;
        double[] dArr = this.f13495b;
        double d5 = dArr[binarySearch];
        double d6 = dArr[i4];
        double d7 = d4 / (d5 - d6);
        return (d3 * d7) + (f5 - (d7 * d6));
    }

    double c(double d3) {
        if (d3 <= 0.0d) {
            return 0.0d;
        }
        if (d3 >= 1.0d) {
            return 1.0d;
        }
        int binarySearch = Arrays.binarySearch(this.f13495b, d3);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        float[] fArr = this.a;
        float f4 = fArr[binarySearch];
        int i4 = binarySearch - 1;
        float f5 = fArr[i4];
        double d4 = f4 - f5;
        double[] dArr = this.f13495b;
        double d5 = dArr[binarySearch];
        double d6 = dArr[i4];
        double d7 = d4 / (d5 - d6);
        return this.f13496c[i4] + ((f5 - (d7 * d6)) * (d3 - d6)) + ((d7 * ((d3 * d3) - (d6 * d6))) / 2.0d);
    }

    public double d(double d3, double d4, double d5) {
        double c2 = d4 + c(d3);
        double b2 = b(d3) + d5;
        switch (this.f13499f) {
            case 1:
                return 0.0d;
            case 2:
                return b2 * 4.0d * Math.signum((((c2 * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return b2 * 2.0d;
            case 4:
                return (-b2) * 2.0d;
            case 5:
                double d6 = this.f13500g;
                return (-d6) * b2 * Math.sin(d6 * c2);
            case 6:
                return b2 * 4.0d * ((((c2 * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.f13498e.f(c2 % 1.0d, 0);
            default:
                double d7 = this.f13500g;
                return b2 * d7 * Math.cos(d7 * c2);
        }
    }

    public double e(double d3, double d4) {
        double abs;
        double c2 = c(d3) + d4;
        switch (this.f13499f) {
            case 1:
                return Math.signum(0.5d - (c2 % 1.0d));
            case 2:
                abs = Math.abs((((c2 * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((c2 * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                abs = ((c2 * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f13500g * (d4 + c2));
            case 6:
                double abs2 = 1.0d - Math.abs(((c2 * 4.0d) % 4.0d) - 2.0d);
                abs = abs2 * abs2;
                break;
            case 7:
                return this.f13498e.c(c2 % 1.0d, 0);
            default:
                return Math.sin(this.f13500g * c2);
        }
        return 1.0d - abs;
    }

    public void f() {
        double d3 = 0.0d;
        int i4 = 0;
        while (true) {
            if (i4 >= this.a.length) {
                break;
            }
            d3 += r6[i4];
            i4++;
        }
        double d4 = 0.0d;
        int i5 = 1;
        while (true) {
            float[] fArr = this.a;
            if (i5 >= fArr.length) {
                break;
            }
            int i6 = i5 - 1;
            float f4 = (fArr[i6] + fArr[i5]) / 2.0f;
            double[] dArr = this.f13495b;
            d4 += (dArr[i5] - dArr[i6]) * f4;
            i5++;
        }
        int i7 = 0;
        while (true) {
            float[] fArr2 = this.a;
            if (i7 >= fArr2.length) {
                break;
            }
            fArr2[i7] = fArr2[i7] * ((float) (d3 / d4));
            i7++;
        }
        this.f13496c[0] = 0.0d;
        int i8 = 1;
        while (true) {
            float[] fArr3 = this.a;
            if (i8 >= fArr3.length) {
                this.f13501h = true;
                return;
            }
            int i9 = i8 - 1;
            float f5 = (fArr3[i9] + fArr3[i8]) / 2.0f;
            double[] dArr2 = this.f13495b;
            double d5 = dArr2[i8] - dArr2[i9];
            double[] dArr3 = this.f13496c;
            dArr3[i8] = dArr3[i9] + (d5 * f5);
            i8++;
        }
    }

    public void g(int i4, String str) {
        this.f13499f = i4;
        this.f13497d = str;
        if (str != null) {
            this.f13498e = g.i(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f13495b) + " period=" + Arrays.toString(this.a);
    }
}
