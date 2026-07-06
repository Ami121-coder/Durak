package y0;

import android.util.Pair;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class e {
    private static final byte[] a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f14578b = {"", "A", "B", "C"};

    public static String a(int i4, int i5, int i6) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    public static List b(boolean z4) {
        return Collections.singletonList(z4 ? new byte[]{1} : new byte[]{0});
    }

    public static String c(int i4, boolean z4, int i5, int i6, int[] iArr, int i7) {
        StringBuilder sb = new StringBuilder(n0.F("hvc1.%s%d.%X.%c%d", new Object[]{f14578b[i4], Integer.valueOf(i5), Integer.valueOf(i6), Character.valueOf(z4 ? 'H' : 'L'), Integer.valueOf(i7)}));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i8 = 0; i8 < length; i8++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i8])));
        }
        return sb.toString();
    }

    public static byte[] d(byte[] bArr, int i4, int i5) {
        byte[] bArr2 = a;
        byte[] bArr3 = new byte[bArr2.length + i5];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i4, bArr3, bArr2.length, i5);
        return bArr3;
    }

    public static Pair e(byte[] bArr) {
        b0 b0Var = new b0(bArr);
        b0Var.U(9);
        int H = b0Var.H();
        b0Var.U(20);
        return Pair.create(Integer.valueOf(b0Var.L()), Integer.valueOf(H));
    }

    public static boolean f(List list) {
        return list.size() == 1 && ((byte[]) list.get(0)).length == 1 && ((byte[]) list.get(0))[0] == 1;
    }
}
