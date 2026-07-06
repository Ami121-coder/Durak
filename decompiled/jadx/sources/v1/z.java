package v1;

import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import v1.b0;

/* loaded from: classes.dex */
public abstract class z {

    /* loaded from: classes.dex */
    public static final class a {
        public b0 a;

        public a(b0 b0Var) {
            this.a = b0Var;
        }
    }

    public static boolean a(s sVar) {
        y0.b0 b0Var = new y0.b0(4);
        sVar.j(b0Var.e(), 0, 4);
        return b0Var.J() == 1716281667;
    }

    public static int b(s sVar) {
        sVar.c();
        y0.b0 b0Var = new y0.b0(2);
        sVar.j(b0Var.e(), 0, 2);
        int N = b0Var.N();
        if ((N >> 2) == 16382) {
            sVar.c();
            return N;
        }
        sVar.c();
        throw ParserException.a("First frame does not start with sync code.", null);
    }

    public static Metadata c(s sVar, boolean z4) {
        Metadata a3 = new g0().a(sVar, z4 ? null : i2.b.b);
        if (a3 == null || a3.e() == 0) {
            return null;
        }
        return a3;
    }

    public static Metadata d(s sVar, boolean z4) {
        sVar.c();
        long e4 = sVar.e();
        Metadata c2 = c(sVar, z4);
        sVar.h((int) (sVar.e() - e4));
        return c2;
    }

    public static boolean e(s sVar, a aVar) {
        sVar.c();
        y0.a0 a0Var = new y0.a0(new byte[4]);
        sVar.j(a0Var.a, 0, 4);
        boolean g4 = a0Var.g();
        int h4 = a0Var.h(7);
        int h5 = a0Var.h(24) + 4;
        if (h4 == 0) {
            aVar.a = h(sVar);
        } else {
            b0 b0Var = aVar.a;
            if (b0Var == null) {
                throw new IllegalArgumentException();
            }
            if (h4 == 3) {
                aVar.a = b0Var.b(f(sVar, h5));
            } else if (h4 == 4) {
                aVar.a = b0Var.c(j(sVar, h5));
            } else if (h4 == 6) {
                y0.b0 b0Var2 = new y0.b0(h5);
                sVar.readFully(b0Var2.e(), 0, h5);
                b0Var2.V(4);
                aVar.a = b0Var.a(ImmutableList.of(PictureFrame.a(b0Var2)));
            } else {
                sVar.h(h5);
            }
        }
        return g4;
    }

    private static b0.a f(s sVar, int i4) {
        y0.b0 b0Var = new y0.b0(i4);
        sVar.readFully(b0Var.e(), 0, i4);
        return g(b0Var);
    }

    public static b0.a g(y0.b0 b0Var) {
        b0Var.V(1);
        int K = b0Var.K();
        long f4 = b0Var.f() + K;
        int i4 = K / 18;
        long[] jArr = new long[i4];
        long[] jArr2 = new long[i4];
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                break;
            }
            long A = b0Var.A();
            if (A == -1) {
                jArr = Arrays.copyOf(jArr, i5);
                jArr2 = Arrays.copyOf(jArr2, i5);
                break;
            }
            jArr[i5] = A;
            jArr2[i5] = b0Var.A();
            b0Var.V(2);
            i5++;
        }
        b0Var.V((int) (f4 - b0Var.f()));
        return new b0.a(jArr, jArr2);
    }

    private static b0 h(s sVar) {
        byte[] bArr = new byte[38];
        sVar.readFully(bArr, 0, 38);
        return new b0(bArr, 4);
    }

    public static void i(s sVar) {
        y0.b0 b0Var = new y0.b0(4);
        sVar.readFully(b0Var.e(), 0, 4);
        if (b0Var.J() != 1716281667) {
            throw ParserException.a("Failed to read FLAC stream marker.", null);
        }
    }

    private static List j(s sVar, int i4) {
        y0.b0 b0Var = new y0.b0(i4);
        sVar.readFully(b0Var.e(), 0, i4);
        b0Var.V(4);
        return Arrays.asList(v0.k(b0Var, false, false).f14273b);
    }
}
