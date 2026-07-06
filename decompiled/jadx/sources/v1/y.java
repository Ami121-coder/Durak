package v1;

import androidx.media3.common.ParserException;
import com.badlogic.gdx.Input;
import io.appmetrica.analytics.AppMetricaDefaultValues;

/* loaded from: classes.dex */
public abstract class y {

    /* loaded from: classes.dex */
    public static final class a {
        public long a;
    }

    private static boolean a(y0.b0 b0Var, b0 b0Var2, int i4) {
        int j2 = j(b0Var, i4);
        return j2 != -1 && j2 <= b0Var2.f14148b;
    }

    private static boolean b(y0.b0 b0Var, int i4) {
        return b0Var.H() == y0.n0.x(b0Var.e(), i4, b0Var.f() - 1, 0);
    }

    private static boolean c(y0.b0 b0Var, b0 b0Var2, boolean z4, a aVar) {
        try {
            long O = b0Var.O();
            if (!z4) {
                O *= b0Var2.f14148b;
            }
            aVar.a = O;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(y0.b0 b0Var, b0 b0Var2, int i4, a aVar) {
        int f4 = b0Var.f();
        long J = b0Var.J();
        long j2 = J >>> 16;
        if (j2 != i4) {
            return false;
        }
        return g((int) ((J >> 4) & 15), b0Var2) && f((int) ((J >> 1) & 7), b0Var2) && !(((J & 1) > 1L ? 1 : ((J & 1) == 1L ? 0 : -1)) == 0) && c(b0Var, b0Var2, ((j2 & 1) > 1L ? 1 : ((j2 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(b0Var, b0Var2, (int) ((J >> 12) & 15)) && e(b0Var, b0Var2, (int) ((J >> 8) & 15)) && b(b0Var, f4);
    }

    private static boolean e(y0.b0 b0Var, b0 b0Var2, int i4) {
        int i5 = b0Var2.f14151e;
        if (i4 == 0) {
            return true;
        }
        if (i4 <= 11) {
            return i4 == b0Var2.f14152f;
        }
        if (i4 == 12) {
            return b0Var.H() * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT == i5;
        }
        if (i4 > 14) {
            return false;
        }
        int N = b0Var.N();
        if (i4 == 14) {
            N *= 10;
        }
        return N == i5;
    }

    private static boolean f(int i4, b0 b0Var) {
        return i4 == 0 || i4 == b0Var.f14155i;
    }

    private static boolean g(int i4, b0 b0Var) {
        return i4 <= 7 ? i4 == b0Var.f14153g - 1 : i4 <= 10 && b0Var.f14153g == 2;
    }

    public static boolean h(s sVar, b0 b0Var, int i4, a aVar) {
        long e4 = sVar.e();
        byte[] bArr = new byte[2];
        sVar.j(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i4) {
            sVar.c();
            sVar.f((int) (e4 - sVar.getPosition()));
            return false;
        }
        y0.b0 b0Var2 = new y0.b0(16);
        System.arraycopy(bArr, 0, b0Var2.e(), 0, 2);
        b0Var2.T(u.c(sVar, b0Var2.e(), 2, 14));
        sVar.c();
        sVar.f((int) (e4 - sVar.getPosition()));
        return d(b0Var2, b0Var, i4, aVar);
    }

    public static long i(s sVar, b0 b0Var) {
        sVar.c();
        sVar.f(1);
        byte[] bArr = new byte[1];
        sVar.j(bArr, 0, 1);
        boolean z4 = (bArr[0] & 1) == 1;
        sVar.f(2);
        int i4 = z4 ? 7 : 6;
        y0.b0 b0Var2 = new y0.b0(i4);
        b0Var2.T(u.c(sVar, b0Var2.e(), 0, i4));
        sVar.c();
        a aVar = new a();
        if (c(b0Var2, b0Var, z4, aVar)) {
            return aVar.a;
        }
        throw ParserException.a(null, null);
    }

    public static int j(y0.b0 b0Var, int i4) {
        switch (i4) {
            case 1:
                return Input.Keys.F22;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i4 - 2);
            case 6:
                return b0Var.H() + 1;
            case 7:
                return b0Var.N() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i4 - 8);
            default:
                return -1;
        }
    }
}
