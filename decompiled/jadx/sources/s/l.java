package s;

import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Arrays;

/* loaded from: classes.dex */
public class l extends c {

    /* renamed from: d, reason: collision with root package name */
    g f13518d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(String str) {
        this.a = str;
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
        this.f13518d = d(Arrays.copyOf(dArr, i4 + 1));
    }

    private static g d(double[] dArr) {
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
        g gVar = new g(dArr3, dArr2);
        PrintStream printStream = System.out;
        printStream.println(" 0 " + gVar.c(0.0d, 0));
        printStream.println(" 1 " + gVar.c(1.0d, 0));
        return gVar;
    }

    @Override // s.c
    public double a(double d3) {
        return this.f13518d.c(d3, 0);
    }

    @Override // s.c
    public double b(double d3) {
        return this.f13518d.f(d3, 0);
    }
}
