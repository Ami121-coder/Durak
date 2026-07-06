package androidx.media3.exoplayer.video.spherical;

import androidx.media3.exoplayer.video.spherical.c;
import java.util.ArrayList;
import java.util.zip.Inflater;
import y0.a0;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
abstract class d {
    public static c a(byte[] bArr, int i4) {
        ArrayList arrayList;
        b0 b0Var = new b0(bArr);
        try {
            arrayList = c(b0Var) ? f(b0Var) : e(b0Var);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        if (size == 1) {
            return new c((c.a) arrayList.get(0), i4);
        }
        if (size != 2) {
            return null;
        }
        return new c((c.a) arrayList.get(0), (c.a) arrayList.get(1), i4);
    }

    private static int b(int i4) {
        return (-(i4 & 1)) ^ (i4 >> 1);
    }

    private static boolean c(b0 b0Var) {
        b0Var.V(4);
        int q4 = b0Var.q();
        b0Var.U(0);
        return q4 == 1886547818;
    }

    private static c.a d(b0 b0Var) {
        int q4 = b0Var.q();
        if (q4 > 10000) {
            return null;
        }
        float[] fArr = new float[q4];
        for (int i4 = 0; i4 < q4; i4++) {
            fArr[i4] = b0Var.p();
        }
        int q5 = b0Var.q();
        if (q5 > 32000) {
            return null;
        }
        double d3 = 2.0d;
        double log = Math.log(2.0d);
        int ceil = (int) Math.ceil(Math.log(q4 * 2.0d) / log);
        a0 a0Var = new a0(b0Var.e());
        int i5 = 8;
        a0Var.p(b0Var.f() * 8);
        float[] fArr2 = new float[q5 * 5];
        int i6 = 5;
        int[] iArr = new int[5];
        int i7 = 0;
        int i8 = 0;
        while (i7 < q5) {
            int i9 = 0;
            while (i9 < i6) {
                int b2 = iArr[i9] + b(a0Var.h(ceil));
                if (b2 >= q4 || b2 < 0) {
                    return null;
                }
                fArr2[i8] = fArr[b2];
                iArr[i9] = b2;
                i9++;
                i8++;
                i6 = 5;
            }
            i7++;
            i6 = 5;
        }
        a0Var.p((a0Var.e() + 7) & (-8));
        int i10 = 32;
        int h4 = a0Var.h(32);
        c.b[] bVarArr = new c.b[h4];
        int i11 = 0;
        while (i11 < h4) {
            int h5 = a0Var.h(i5);
            int h6 = a0Var.h(i5);
            int h7 = a0Var.h(i10);
            if (h7 > 128000) {
                return null;
            }
            int ceil2 = (int) Math.ceil(Math.log(q5 * d3) / log);
            float[] fArr3 = new float[h7 * 3];
            float[] fArr4 = new float[h7 * 2];
            int i12 = 0;
            for (int i13 = 0; i13 < h7; i13++) {
                i12 += b(a0Var.h(ceil2));
                if (i12 < 0 || i12 >= q5) {
                    return null;
                }
                int i14 = i13 * 3;
                int i15 = i12 * 5;
                fArr3[i14] = fArr2[i15];
                fArr3[i14 + 1] = fArr2[i15 + 1];
                fArr3[i14 + 2] = fArr2[i15 + 2];
                int i16 = i13 * 2;
                fArr4[i16] = fArr2[i15 + 3];
                fArr4[i16 + 1] = fArr2[i15 + 4];
            }
            bVarArr[i11] = new c.b(h5, fArr3, fArr4, h6);
            i11++;
            i10 = 32;
            d3 = 2.0d;
            i5 = 8;
        }
        return new c.a(bVarArr);
    }

    private static ArrayList e(b0 b0Var) {
        if (b0Var.H() != 0) {
            return null;
        }
        b0Var.V(7);
        int q4 = b0Var.q();
        if (q4 == 1684433976) {
            b0 b0Var2 = new b0();
            Inflater inflater = new Inflater(true);
            try {
                if (!n0.s0(b0Var, b0Var2, inflater)) {
                    return null;
                }
                inflater.end();
                b0Var = b0Var2;
            } finally {
                inflater.end();
            }
        } else if (q4 != 1918990112) {
            return null;
        }
        return g(b0Var);
    }

    private static ArrayList f(b0 b0Var) {
        int q4;
        b0Var.V(8);
        int f4 = b0Var.f();
        int g4 = b0Var.g();
        while (f4 < g4 && (q4 = b0Var.q() + f4) > f4 && q4 <= g4) {
            int q5 = b0Var.q();
            if (q5 == 2037673328 || q5 == 1836279920) {
                b0Var.T(q4);
                return e(b0Var);
            }
            b0Var.U(q4);
            f4 = q4;
        }
        return null;
    }

    private static ArrayList g(b0 b0Var) {
        ArrayList arrayList = new ArrayList();
        int f4 = b0Var.f();
        int g4 = b0Var.g();
        while (f4 < g4) {
            int q4 = b0Var.q() + f4;
            if (q4 <= f4 || q4 > g4) {
                return null;
            }
            if (b0Var.q() == 1835365224) {
                c.a d3 = d(b0Var);
                if (d3 == null) {
                    return null;
                }
                arrayList.add(d3);
            }
            b0Var.U(q4);
            f4 = q4;
        }
        return arrayList;
    }
}
