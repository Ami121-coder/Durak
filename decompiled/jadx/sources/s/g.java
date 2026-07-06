package s;

import java.lang.reflect.Array;
import java.util.Arrays;

/* loaded from: classes.dex */
public class g extends b {
    private double[] a;

    /* renamed from: b, reason: collision with root package name */
    private double[][] f13491b;

    /* renamed from: c, reason: collision with root package name */
    private double[][] f13492c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f13493d = true;

    /* renamed from: e, reason: collision with root package name */
    double[] f13494e;

    public g(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f13494e = new double[length2];
        int i4 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i4, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i5 = 0; i5 < length2; i5++) {
            int i6 = 0;
            while (i6 < i4) {
                int i7 = i6 + 1;
                double d3 = dArr[i7] - dArr[i6];
                double[] dArr5 = dArr3[i6];
                double d4 = (dArr2[i7][i5] - dArr2[i6][i5]) / d3;
                dArr5[i5] = d4;
                if (i6 == 0) {
                    dArr4[i6][i5] = d4;
                } else {
                    dArr4[i6][i5] = (dArr3[i6 - 1][i5] + d4) * 0.5d;
                }
                i6 = i7;
            }
            dArr4[i4][i5] = dArr3[length - 2][i5];
        }
        for (int i8 = 0; i8 < i4; i8++) {
            for (int i9 = 0; i9 < length2; i9++) {
                double d5 = dArr3[i8][i9];
                if (d5 == 0.0d) {
                    dArr4[i8][i9] = 0.0d;
                    dArr4[i8 + 1][i9] = 0.0d;
                } else {
                    double d6 = dArr4[i8][i9] / d5;
                    int i10 = i8 + 1;
                    double d7 = dArr4[i10][i9] / d5;
                    double hypot = Math.hypot(d6, d7);
                    if (hypot > 9.0d) {
                        double d8 = 3.0d / hypot;
                        double[] dArr6 = dArr4[i8];
                        double[] dArr7 = dArr3[i8];
                        dArr6[i9] = d6 * d8 * dArr7[i9];
                        dArr4[i10][i9] = d8 * d7 * dArr7[i9];
                    }
                }
            }
        }
        this.a = dArr;
        this.f13491b = dArr2;
        this.f13492c = dArr4;
    }

    public static g i(String str) {
        double[] dArr = new double[str.length() / 2];
        int indexOf = str.indexOf(40) + 1;
        int indexOf2 = str.indexOf(44, indexOf);
        int i4 = 0;
        while (indexOf2 != -1) {
            dArr[i4] = Double.parseDouble(str.substring(indexOf, indexOf2).trim());
            indexOf = indexOf2 + 1;
            indexOf2 = str.indexOf(44, indexOf);
            i4++;
        }
        dArr[i4] = Double.parseDouble(str.substring(indexOf, str.indexOf(41, indexOf)).trim());
        return j(Arrays.copyOf(dArr, i4 + 1));
    }

    private static g j(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d3 = 1.0d / length2;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i4 = 0; i4 < dArr.length; i4++) {
            double d4 = dArr[i4];
            int i5 = i4 + length2;
            dArr2[i5][0] = d4;
            double d5 = i4 * d3;
            dArr3[i5] = d5;
            if (i4 > 0) {
                int i6 = (length2 * 2) + i4;
                dArr2[i6][0] = d4 + 1.0d;
                dArr3[i6] = d5 + 1.0d;
                int i7 = i4 - 1;
                dArr2[i7][0] = (d4 - 1.0d) - d3;
                dArr3[i7] = (d5 - 1.0d) - d3;
            }
        }
        return new g(dArr3, dArr2);
    }

    private static double k(double d3, double d4, double d5, double d6, double d7, double d8) {
        double d9 = d4 * d4;
        double d10 = d4 * 6.0d;
        double d11 = 3.0d * d3;
        return ((((((((((-6.0d) * d9) * d6) + (d10 * d6)) + ((6.0d * d9) * d5)) - (d10 * d5)) + ((d11 * d8) * d9)) + ((d11 * d7) * d9)) - (((2.0d * d3) * d8) * d4)) - (((4.0d * d3) * d7) * d4)) + (d3 * d7);
    }

    private static double l(double d3, double d4, double d5, double d6, double d7, double d8) {
        double d9 = d4 * d4;
        double d10 = d9 * d4;
        double d11 = 3.0d * d9;
        double d12 = ((((((-2.0d) * d10) * d6) + (d11 * d6)) + ((d10 * 2.0d) * d5)) - (d11 * d5)) + d5;
        double d13 = d3 * d8;
        double d14 = d3 * d7;
        return ((((d12 + (d13 * d10)) + (d10 * d14)) - (d13 * d9)) - (((d3 * 2.0d) * d7) * d9)) + (d14 * d4);
    }

    @Override // s.b
    public double c(double d3, int i4) {
        double d4;
        double d5;
        double f4;
        double[] dArr = this.a;
        int length = dArr.length;
        int i5 = 0;
        if (this.f13493d) {
            double d6 = dArr[0];
            if (d3 <= d6) {
                d4 = this.f13491b[0][i4];
                d5 = d3 - d6;
                f4 = f(d6, i4);
            } else {
                int i6 = length - 1;
                double d7 = dArr[i6];
                if (d3 >= d7) {
                    d4 = this.f13491b[i6][i4];
                    d5 = d3 - d7;
                    f4 = f(d7, i4);
                }
            }
            return d4 + (d5 * f4);
        }
        if (d3 <= dArr[0]) {
            return this.f13491b[0][i4];
        }
        int i7 = length - 1;
        if (d3 >= dArr[i7]) {
            return this.f13491b[i7][i4];
        }
        while (i5 < length - 1) {
            double[] dArr2 = this.a;
            double d8 = dArr2[i5];
            if (d3 == d8) {
                return this.f13491b[i5][i4];
            }
            int i8 = i5 + 1;
            double d9 = dArr2[i8];
            if (d3 < d9) {
                double d10 = d9 - d8;
                double d11 = (d3 - d8) / d10;
                double[][] dArr3 = this.f13491b;
                double d12 = dArr3[i5][i4];
                double d13 = dArr3[i8][i4];
                double[][] dArr4 = this.f13492c;
                return l(d10, d11, d12, d13, dArr4[i5][i4], dArr4[i8][i4]);
            }
            i5 = i8;
        }
        return 0.0d;
    }

    @Override // s.b
    public void d(double d3, double[] dArr) {
        double[] dArr2 = this.a;
        int length = dArr2.length;
        int i4 = 0;
        int length2 = this.f13491b[0].length;
        if (this.f13493d) {
            double d4 = dArr2[0];
            if (d3 <= d4) {
                g(d4, this.f13494e);
                for (int i5 = 0; i5 < length2; i5++) {
                    dArr[i5] = this.f13491b[0][i5] + ((d3 - this.a[0]) * this.f13494e[i5]);
                }
                return;
            }
            int i6 = length - 1;
            double d5 = dArr2[i6];
            if (d3 >= d5) {
                g(d5, this.f13494e);
                while (i4 < length2) {
                    dArr[i4] = this.f13491b[i6][i4] + ((d3 - this.a[i6]) * this.f13494e[i4]);
                    i4++;
                }
                return;
            }
        } else {
            if (d3 <= dArr2[0]) {
                for (int i7 = 0; i7 < length2; i7++) {
                    dArr[i7] = this.f13491b[0][i7];
                }
                return;
            }
            int i8 = length - 1;
            if (d3 >= dArr2[i8]) {
                while (i4 < length2) {
                    dArr[i4] = this.f13491b[i8][i4];
                    i4++;
                }
                return;
            }
        }
        int i9 = 0;
        while (i9 < length - 1) {
            if (d3 == this.a[i9]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    dArr[i10] = this.f13491b[i9][i10];
                }
            }
            double[] dArr3 = this.a;
            int i11 = i9 + 1;
            double d6 = dArr3[i11];
            if (d3 < d6) {
                double d7 = dArr3[i9];
                double d8 = d6 - d7;
                double d9 = (d3 - d7) / d8;
                while (i4 < length2) {
                    double[][] dArr4 = this.f13491b;
                    double d10 = dArr4[i9][i4];
                    double d11 = dArr4[i11][i4];
                    double[][] dArr5 = this.f13492c;
                    dArr[i4] = l(d8, d9, d10, d11, dArr5[i9][i4], dArr5[i11][i4]);
                    i4++;
                }
                return;
            }
            i9 = i11;
        }
    }

    @Override // s.b
    public void e(double d3, float[] fArr) {
        double[] dArr = this.a;
        int length = dArr.length;
        int i4 = 0;
        int length2 = this.f13491b[0].length;
        if (this.f13493d) {
            double d4 = dArr[0];
            if (d3 <= d4) {
                g(d4, this.f13494e);
                for (int i5 = 0; i5 < length2; i5++) {
                    fArr[i5] = (float) (this.f13491b[0][i5] + ((d3 - this.a[0]) * this.f13494e[i5]));
                }
                return;
            }
            int i6 = length - 1;
            double d5 = dArr[i6];
            if (d3 >= d5) {
                g(d5, this.f13494e);
                while (i4 < length2) {
                    fArr[i4] = (float) (this.f13491b[i6][i4] + ((d3 - this.a[i6]) * this.f13494e[i4]));
                    i4++;
                }
                return;
            }
        } else {
            if (d3 <= dArr[0]) {
                for (int i7 = 0; i7 < length2; i7++) {
                    fArr[i7] = (float) this.f13491b[0][i7];
                }
                return;
            }
            int i8 = length - 1;
            if (d3 >= dArr[i8]) {
                while (i4 < length2) {
                    fArr[i4] = (float) this.f13491b[i8][i4];
                    i4++;
                }
                return;
            }
        }
        int i9 = 0;
        while (i9 < length - 1) {
            if (d3 == this.a[i9]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    fArr[i10] = (float) this.f13491b[i9][i10];
                }
            }
            double[] dArr2 = this.a;
            int i11 = i9 + 1;
            double d6 = dArr2[i11];
            if (d3 < d6) {
                double d7 = dArr2[i9];
                double d8 = d6 - d7;
                double d9 = (d3 - d7) / d8;
                while (i4 < length2) {
                    double[][] dArr3 = this.f13491b;
                    double d10 = dArr3[i9][i4];
                    double d11 = dArr3[i11][i4];
                    double[][] dArr4 = this.f13492c;
                    fArr[i4] = (float) l(d8, d9, d10, d11, dArr4[i9][i4], dArr4[i11][i4]);
                    i4++;
                }
                return;
            }
            i9 = i11;
        }
    }

    @Override // s.b
    public double f(double d3, int i4) {
        double[] dArr = this.a;
        int length = dArr.length;
        int i5 = 0;
        double d4 = dArr[0];
        if (d3 >= d4) {
            d4 = dArr[length - 1];
            if (d3 < d4) {
                d4 = d3;
            }
        }
        while (i5 < length - 1) {
            double[] dArr2 = this.a;
            int i6 = i5 + 1;
            double d5 = dArr2[i6];
            if (d4 <= d5) {
                double d6 = dArr2[i5];
                double d7 = d5 - d6;
                double[][] dArr3 = this.f13491b;
                double d8 = dArr3[i5][i4];
                double d9 = dArr3[i6][i4];
                double[][] dArr4 = this.f13492c;
                return k(d7, (d4 - d6) / d7, d8, d9, dArr4[i5][i4], dArr4[i6][i4]) / d7;
            }
            i5 = i6;
        }
        return 0.0d;
    }

    @Override // s.b
    public void g(double d3, double[] dArr) {
        double[] dArr2 = this.a;
        int length = dArr2.length;
        int length2 = this.f13491b[0].length;
        double d4 = dArr2[0];
        if (d3 > d4) {
            d4 = dArr2[length - 1];
            if (d3 < d4) {
                d4 = d3;
            }
        }
        int i4 = 0;
        while (i4 < length - 1) {
            double[] dArr3 = this.a;
            int i5 = i4 + 1;
            double d5 = dArr3[i5];
            if (d4 <= d5) {
                double d6 = dArr3[i4];
                double d7 = d5 - d6;
                double d8 = (d4 - d6) / d7;
                for (int i6 = 0; i6 < length2; i6++) {
                    double[][] dArr4 = this.f13491b;
                    double d9 = dArr4[i4][i6];
                    double d10 = dArr4[i5][i6];
                    double[][] dArr5 = this.f13492c;
                    dArr[i6] = k(d7, d8, d9, d10, dArr5[i4][i6], dArr5[i5][i6]) / d7;
                }
                return;
            }
            i4 = i5;
        }
    }

    @Override // s.b
    public double[] h() {
        return this.a;
    }
}
