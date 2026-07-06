package v1;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class k0 {
    public static List a(byte[] bArr) {
        long k4 = k(f(bArr));
        long k5 = k(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(b(k4));
        arrayList.add(b(k5));
        return arrayList;
    }

    private static byte[] b(long j2) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j2).array();
    }

    public static int c(byte[] bArr) {
        return bArr[9] & 255;
    }

    private static long d(byte b2, byte b5) {
        int i4;
        int i5 = b2 & 255;
        int i6 = b2 & 3;
        if (i6 != 0) {
            i4 = 2;
            if (i6 != 1 && i6 != 2) {
                i4 = b5 & 63;
            }
        } else {
            i4 = 1;
        }
        int i7 = i5 >> 3;
        return i4 * (i7 >= 16 ? 2500 << r6 : i7 >= 12 ? AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND << (i7 & 1) : (i7 & 3) == 3 ? 60000 : AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_COUNT_UPPER_BOUND << r6);
    }

    public static long e(byte[] bArr) {
        return d(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    public static int f(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    public static boolean g(long j2, long j4) {
        return j2 - j4 <= k(3840L) / 1000;
    }

    public static int h(ByteBuffer byteBuffer) {
        int i4 = i(byteBuffer);
        int i5 = byteBuffer.get(i4 + 26) + 27 + i4;
        return (int) ((d(byteBuffer.get(i5), byteBuffer.limit() - i5 > 1 ? byteBuffer.get(i5 + 1) : (byte) 0) * 48000) / 1000000);
    }

    public static int i(ByteBuffer byteBuffer) {
        if ((byteBuffer.get(5) & 2) == 0) {
            return 0;
        }
        byte b2 = byteBuffer.get(26);
        int i4 = 28;
        int i5 = 28;
        for (int i6 = 0; i6 < b2; i6++) {
            i5 += byteBuffer.get(i6 + 27);
        }
        byte b5 = byteBuffer.get(i5 + 26);
        for (int i7 = 0; i7 < b5; i7++) {
            i4 += byteBuffer.get(i5 + 27 + i7);
        }
        return i5 + i4;
    }

    public static int j(ByteBuffer byteBuffer) {
        return (int) ((d(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    private static long k(long j2) {
        return (j2 * 1000000000) / 48000;
    }
}
