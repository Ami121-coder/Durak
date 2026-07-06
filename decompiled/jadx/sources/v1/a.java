package v1;

import androidx.media3.common.ParserException;

/* loaded from: classes.dex */
public abstract class a {
    private static final int[] a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f14133b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* loaded from: classes.dex */
    public static final class b {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14134b;

        /* renamed from: c, reason: collision with root package name */
        public final String f14135c;

        private b(int i4, int i5, String str) {
            this.a = i4;
            this.f14134b = i5;
            this.f14135c = str;
        }
    }

    public static byte[] a(int i4, int i5, int i6) {
        return new byte[]{(byte) (((i4 << 3) & 248) | ((i5 >> 1) & 7)), (byte) (((i5 << 7) & 128) | ((i6 << 3) & 120))};
    }

    private static int b(y0.a0 a0Var) {
        int h4 = a0Var.h(5);
        return h4 == 31 ? a0Var.h(6) + 32 : h4;
    }

    private static int c(y0.a0 a0Var) {
        int h4 = a0Var.h(4);
        if (h4 == 15) {
            if (a0Var.b() >= 24) {
                return a0Var.h(24);
            }
            throw ParserException.a("AAC header insufficient data", null);
        }
        if (h4 < 13) {
            return a[h4];
        }
        throw ParserException.a("AAC header wrong Sampling Frequency Index", null);
    }

    public static b d(y0.a0 a0Var, boolean z4) {
        int b2 = b(a0Var);
        int c2 = c(a0Var);
        int h4 = a0Var.h(4);
        String str = "mp4a.40." + b2;
        if (b2 == 5 || b2 == 29) {
            c2 = c(a0Var);
            b2 = b(a0Var);
            if (b2 == 22) {
                h4 = a0Var.h(4);
            }
        }
        if (z4) {
            if (b2 != 1 && b2 != 2 && b2 != 3 && b2 != 4 && b2 != 6 && b2 != 7 && b2 != 17) {
                switch (b2) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.d("Unsupported audio object type: " + b2);
                }
            }
            f(a0Var, b2, h4);
            switch (b2) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int h5 = a0Var.h(2);
                    if (h5 == 2 || h5 == 3) {
                        throw ParserException.d("Unsupported epConfig: " + h5);
                    }
            }
        }
        int i4 = f14133b[h4];
        if (i4 != -1) {
            return new b(c2, i4, str);
        }
        throw ParserException.a(null, null);
    }

    public static b e(byte[] bArr) {
        return d(new y0.a0(bArr), false);
    }

    private static void f(y0.a0 a0Var, int i4, int i5) {
        if (a0Var.g()) {
            y0.n.h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (a0Var.g()) {
            a0Var.r(14);
        }
        boolean g4 = a0Var.g();
        if (i5 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i4 == 6 || i4 == 20) {
            a0Var.r(3);
        }
        if (g4) {
            if (i4 == 22) {
                a0Var.r(16);
            }
            if (i4 == 17 || i4 == 19 || i4 == 20 || i4 == 23) {
                a0Var.r(3);
            }
            a0Var.r(1);
        }
    }
}
