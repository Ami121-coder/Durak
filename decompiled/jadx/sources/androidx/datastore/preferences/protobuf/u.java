package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public abstract class u {
    static final Charset a = Charset.forName("US-ASCII");

    /* renamed from: b, reason: collision with root package name */
    static final Charset f5090b = Charset.forName("UTF-8");

    /* renamed from: c, reason: collision with root package name */
    static final Charset f5091c = Charset.forName("ISO-8859-1");

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f5092d;

    /* renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f5093e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f5094f;

    /* loaded from: classes.dex */
    public interface a {
        boolean isInRange(int i4);
    }

    /* loaded from: classes.dex */
    public interface b extends List, RandomAccess {
        boolean isModifiable();

        void makeImmutable();

        b mutableCopyWithCapacity(int i4);
    }

    static {
        byte[] bArr = new byte[0];
        f5092d = bArr;
        f5093e = ByteBuffer.wrap(bArr);
        f5094f = g.i(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z4) {
        return z4 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i4, int i5) {
        int g4 = g(i5, bArr, i4, i5);
        if (g4 == 0) {
            return 1;
        }
        return g4;
    }

    public static int f(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int g(int i4, byte[] bArr, int i5, int i6) {
        for (int i7 = i5; i7 < i5 + i6; i7++) {
            i4 = (i4 * 31) + bArr[i7];
        }
        return i4;
    }
}
