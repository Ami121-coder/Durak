package s;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: k, reason: collision with root package name */
    protected static float f13534k = 6.2831855f;
    protected b a;

    /* renamed from: e, reason: collision with root package name */
    protected int f13538e;

    /* renamed from: f, reason: collision with root package name */
    protected String f13539f;

    /* renamed from: i, reason: collision with root package name */
    protected long f13542i;

    /* renamed from: b, reason: collision with root package name */
    protected int f13535b = 0;

    /* renamed from: c, reason: collision with root package name */
    protected int[] f13536c = new int[10];

    /* renamed from: d, reason: collision with root package name */
    protected float[][] f13537d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* renamed from: g, reason: collision with root package name */
    protected float[] f13540g = new float[3];

    /* renamed from: h, reason: collision with root package name */
    protected boolean f13541h = false;

    /* renamed from: j, reason: collision with root package name */
    protected float f13543j = Float.NaN;

    /* loaded from: classes.dex */
    protected static class a {
        static void a(int[] iArr, float[][] fArr, int i4, int i5) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i5;
            iArr2[1] = i4;
            int i6 = 2;
            while (i6 > 0) {
                int i7 = iArr2[i6 - 1];
                int i8 = i6 - 2;
                int i9 = iArr2[i8];
                if (i7 < i9) {
                    int b2 = b(iArr, fArr, i7, i9);
                    iArr2[i8] = b2 - 1;
                    iArr2[i6 - 1] = i7;
                    int i10 = i6 + 1;
                    iArr2[i6] = i9;
                    i6 += 2;
                    iArr2[i10] = b2 + 1;
                } else {
                    i6 = i8;
                }
            }
        }

        private static int b(int[] iArr, float[][] fArr, int i4, int i5) {
            int i6 = iArr[i5];
            int i7 = i4;
            while (i4 < i5) {
                if (iArr[i4] <= i6) {
                    c(iArr, fArr, i7, i4);
                    i7++;
                }
                i4++;
            }
            c(iArr, fArr, i7, i5);
            return i7;
        }

        private static void c(int[] iArr, float[][] fArr, int i4, int i5) {
            int i6 = iArr[i4];
            iArr[i4] = iArr[i5];
            iArr[i5] = i6;
            float[] fArr2 = fArr[i4];
            fArr[i4] = fArr[i5];
            fArr[i5] = fArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float a(float f4) {
        float abs;
        switch (this.f13535b) {
            case 1:
                return Math.signum(f4 * f13534k);
            case 2:
                abs = Math.abs(f4);
                break;
            case 3:
                return (((f4 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f4 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f4 * f13534k);
            case 6:
                float abs2 = 1.0f - Math.abs(((f4 * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin(f4 * f13534k);
        }
        return 1.0f - abs;
    }

    public void b(int i4, float f4, float f5, int i5, float f6) {
        int[] iArr = this.f13536c;
        int i6 = this.f13538e;
        iArr[i6] = i4;
        float[] fArr = this.f13537d[i6];
        fArr[0] = f4;
        fArr[1] = f5;
        fArr[2] = f6;
        this.f13535b = Math.max(this.f13535b, i5);
        this.f13538e++;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(long j2) {
        this.f13542i = j2;
    }

    public void d(String str) {
        this.f13539f = str;
    }

    public void e(int i4) {
        int i5;
        int i6 = this.f13538e;
        if (i6 == 0) {
            System.err.println("Error no points added to " + this.f13539f);
            return;
        }
        a.a(this.f13536c, this.f13537d, 0, i6 - 1);
        int i7 = 1;
        int i8 = 0;
        while (true) {
            int[] iArr = this.f13536c;
            if (i7 >= iArr.length) {
                break;
            }
            if (iArr[i7] != iArr[i7 - 1]) {
                i8++;
            }
            i7++;
        }
        if (i8 == 0) {
            i8 = 1;
        }
        double[] dArr = new double[i8];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i8, 3);
        int i9 = 0;
        for (0; i5 < this.f13538e; i5 + 1) {
            if (i5 > 0) {
                int[] iArr2 = this.f13536c;
                i5 = iArr2[i5] == iArr2[i5 - 1] ? i5 + 1 : 0;
            }
            dArr[i9] = this.f13536c[i5] * 0.01d;
            double[] dArr3 = dArr2[i9];
            float[] fArr = this.f13537d[i5];
            dArr3[0] = fArr[0];
            dArr3[1] = fArr[1];
            dArr3[2] = fArr[2];
            i9++;
        }
        this.a = b.a(i4, dArr, dArr2);
    }

    public String toString() {
        String str = this.f13539f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i4 = 0; i4 < this.f13538e; i4++) {
            str = str + "[" + this.f13536c[i4] + " , " + decimalFormat.format(this.f13537d[i4]) + "] ";
        }
        return str;
    }
}
