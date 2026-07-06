package y2;

import com.badlogic.gdx.Input;
import y0.b0;

/* loaded from: classes.dex */
public abstract class l0 {
    public static int a(byte[] bArr, int i4, int i5) {
        while (i4 < i5 && bArr[i4] != 71) {
            i4++;
        }
        return i4;
    }

    public static boolean b(byte[] bArr, int i4, int i5, int i6) {
        int i7 = 0;
        for (int i8 = -4; i8 <= 4; i8++) {
            int i9 = (i8 * Input.Keys.F18) + i6;
            if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                i7 = 0;
            } else {
                i7++;
                if (i7 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static long c(b0 b0Var, int i4, int i5) {
        b0Var.U(i4);
        if (b0Var.a() < 5) {
            return -9223372036854775807L;
        }
        int q4 = b0Var.q();
        if ((8388608 & q4) != 0 || ((2096896 & q4) >> 8) != i5 || (q4 & 32) == 0 || b0Var.H() < 7 || b0Var.a() < 7 || (b0Var.H() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        b0Var.l(bArr, 0, 6);
        return d(bArr);
    }

    private static long d(byte[] bArr) {
        return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((255 & bArr[4]) >> 7);
    }
}
