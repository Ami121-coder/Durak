package v1;

import androidx.media3.common.ParserException;
import java.io.EOFException;

/* loaded from: classes.dex */
public abstract class u {
    public static void a(boolean z4, String str) {
        if (!z4) {
            throw ParserException.a(str, null);
        }
    }

    public static boolean b(s sVar, byte[] bArr, int i4, int i5, boolean z4) {
        try {
            return sVar.b(bArr, i4, i5, z4);
        } catch (EOFException e4) {
            if (z4) {
                return false;
            }
            throw e4;
        }
    }

    public static int c(s sVar, byte[] bArr, int i4, int i5) {
        int i6 = 0;
        while (i6 < i5) {
            int g4 = sVar.g(bArr, i4 + i6, i5 - i6);
            if (g4 == -1) {
                break;
            }
            i6 += g4;
        }
        return i6;
    }

    public static boolean d(s sVar, byte[] bArr, int i4, int i5) {
        try {
            sVar.readFully(bArr, i4, i5);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean e(s sVar, int i4) {
        try {
            sVar.h(i4);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
