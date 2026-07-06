package androidx.media3.exoplayer;

/* loaded from: classes.dex */
public abstract /* synthetic */ class r2 {
    public static int a(int i4) {
        return b(i4, 0, 0, 0);
    }

    public static int b(int i4, int i5, int i6, int i7) {
        return d(i4, i5, i6, 0, 128, i7);
    }

    public static int c(int i4, int i5, int i6, int i7, int i8) {
        return d(i4, i5, i6, i7, i8, 0);
    }

    public static int d(int i4, int i5, int i6, int i7, int i8, int i9) {
        return i4 | i5 | i6 | i7 | i8 | i9;
    }

    public static int e(int i4) {
        return i4 & 24;
    }

    public static int f(int i4) {
        return i4 & 3584;
    }

    public static int g(int i4) {
        return i4 & 384;
    }

    public static int h(int i4) {
        return i4 & 7;
    }

    public static int i(int i4) {
        return i4 & 64;
    }

    public static int j(int i4) {
        return i4 & 32;
    }

    public static boolean k(int i4, boolean z4) {
        int h4 = h(i4);
        return h4 == 4 || (z4 && h4 == 3);
    }
}
