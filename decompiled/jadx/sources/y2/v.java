package y2;

import androidx.media3.common.ParserException;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL31;
import com.google.common.math.IntMath;
import com.google.common.math.LongMath;

/* loaded from: classes.dex */
abstract class v {

    /* loaded from: classes.dex */
    public static class b {
        public int a;

        /* renamed from: b, reason: collision with root package name */
        public long f14906b;

        /* renamed from: c, reason: collision with root package name */
        public int f14907c;
    }

    /* loaded from: classes.dex */
    public static class c {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14908b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14909c;

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f14910d;

        private c(int i4, int i5, int i6, byte[] bArr) {
            this.a = i4;
            this.f14908b = i5;
            this.f14909c = i6;
            this.f14910d = bArr;
        }
    }

    private static int a(int i4) {
        if (i4 == 0) {
            return GL20.GL_SRC_COLOR;
        }
        if (i4 == 1) {
            return 1024;
        }
        if (i4 == 2 || i4 == 3) {
            return GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT;
        }
        if (i4 == 4) {
            return 4096;
        }
        throw ParserException.d("Unsupported coreSbrFrameLengthIndex " + i4);
    }

    private static double b(int i4) {
        switch (i4) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case 32000:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw ParserException.d("Unsupported sampling rate " + i4);
        }
    }

    private static int c(int i4) {
        switch (i4) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case 5:
                return 32000;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return 16000;
            case 9:
                return 12000;
            case 10:
                return 11025;
            case 11:
                return 8000;
            case 12:
                return 7350;
            case 13:
            case 14:
            default:
                throw ParserException.d("Unsupported sampling rate index " + i4);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case 24:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    private static int d(int i4) {
        if (i4 == 0 || i4 == 1) {
            return 0;
        }
        int i5 = 2;
        if (i4 != 2) {
            i5 = 3;
            if (i4 != 3) {
                if (i4 == 4) {
                    return 1;
                }
                throw ParserException.d("Unsupported coreSbrFrameLengthIndex " + i4);
            }
        }
        return i5;
    }

    public static boolean e(int i4) {
        return (i4 & 16777215) == 12583333;
    }

    public static int f(y0.a0 a0Var) {
        if (!a0Var.g()) {
            return 0;
        }
        a0Var.r(2);
        return a0Var.h(13);
    }

    public static boolean g(y0.a0 a0Var, b bVar) {
        a0Var.d();
        int k4 = k(a0Var, 3, 8, 8);
        bVar.a = k4;
        if (k4 == -1) {
            return false;
        }
        long l4 = l(a0Var, 2, 8, 32);
        bVar.f14906b = l4;
        if (l4 == -1) {
            return false;
        }
        if (l4 > 16) {
            throw ParserException.d("Contains sub-stream with an invalid packet label " + bVar.f14906b);
        }
        if (l4 == 0) {
            int i4 = bVar.a;
            if (i4 == 1) {
                throw ParserException.a("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i4 == 2) {
                throw ParserException.a("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i4 == 17) {
                throw ParserException.a("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int k5 = k(a0Var, 11, 24, 24);
        bVar.f14907c = k5;
        return k5 != -1;
    }

    public static c h(y0.a0 a0Var) {
        int h4 = a0Var.h(8);
        int h5 = a0Var.h(5);
        int h6 = h5 == 31 ? a0Var.h(24) : c(h5);
        int h7 = a0Var.h(3);
        int a3 = a(h7);
        int d3 = d(h7);
        a0Var.r(2);
        p(a0Var);
        m(a0Var, j(a0Var), d3);
        byte[] bArr = null;
        if (a0Var.g()) {
            int k4 = k(a0Var, 2, 4, 8) + 1;
            for (int i4 = 0; i4 < k4; i4++) {
                int k5 = k(a0Var, 4, 8, 16);
                int k6 = k(a0Var, 4, 8, 16);
                if (k5 == 7) {
                    int h8 = a0Var.h(4) + 1;
                    a0Var.r(4);
                    byte[] bArr2 = new byte[h8];
                    for (int i5 = 0; i5 < h8; i5++) {
                        bArr2[i5] = (byte) a0Var.h(8);
                    }
                    bArr = bArr2;
                } else {
                    a0Var.r(k6 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double b2 = b(h6);
        return new c(h4, (int) (h6 * b2), (int) (a3 * b2), bArr3);
    }

    private static boolean i(y0.a0 a0Var) {
        a0Var.r(3);
        boolean g4 = a0Var.g();
        if (g4) {
            a0Var.r(13);
        }
        return g4;
    }

    private static int j(y0.a0 a0Var) {
        int h4 = a0Var.h(5);
        int i4 = 0;
        for (int i5 = 0; i5 < h4 + 1; i5++) {
            int h5 = a0Var.h(3);
            i4 += k(a0Var, 5, 8, 16) + 1;
            if ((h5 == 0 || h5 == 2) && a0Var.g()) {
                p(a0Var);
            }
        }
        return i4;
    }

    private static int k(y0.a0 a0Var, int i4, int i5, int i6) {
        y0.a.a(Math.max(Math.max(i4, i5), i6) <= 31);
        int i7 = (1 << i4) - 1;
        int i8 = (1 << i5) - 1;
        IntMath.checkedAdd(IntMath.checkedAdd(i7, i8), 1 << i6);
        if (a0Var.b() < i4) {
            return -1;
        }
        int h4 = a0Var.h(i4);
        if (h4 != i7) {
            return h4;
        }
        if (a0Var.b() < i5) {
            return -1;
        }
        int h5 = a0Var.h(i5);
        int i9 = h4 + h5;
        if (h5 != i8) {
            return i9;
        }
        if (a0Var.b() < i6) {
            return -1;
        }
        return i9 + a0Var.h(i6);
    }

    private static long l(y0.a0 a0Var, int i4, int i5, int i6) {
        y0.a.a(Math.max(Math.max(i4, i5), i6) <= 63);
        long j2 = (1 << i4) - 1;
        long j4 = (1 << i5) - 1;
        LongMath.checkedAdd(LongMath.checkedAdd(j2, j4), 1 << i6);
        if (a0Var.b() < i4) {
            return -1L;
        }
        long j5 = a0Var.j(i4);
        if (j5 != j2) {
            return j5;
        }
        if (a0Var.b() < i5) {
            return -1L;
        }
        long j6 = a0Var.j(i5);
        long j7 = j5 + j6;
        if (j6 != j4) {
            return j7;
        }
        if (a0Var.b() < i6) {
            return -1L;
        }
        return j7 + a0Var.j(i6);
    }

    private static void m(y0.a0 a0Var, int i4, int i5) {
        int i6;
        int k4 = k(a0Var, 4, 8, 16) + 1;
        a0Var.q();
        for (int i7 = 0; i7 < k4; i7++) {
            int h4 = a0Var.h(2);
            if (h4 == 0) {
                i(a0Var);
                if (i5 > 0) {
                    o(a0Var);
                }
            } else if (h4 == 1) {
                if (i(a0Var)) {
                    a0Var.q();
                }
                if (i5 > 0) {
                    o(a0Var);
                    i6 = a0Var.h(2);
                } else {
                    i6 = 0;
                }
                if (i6 > 0) {
                    a0Var.r(6);
                    int h5 = a0Var.h(2);
                    a0Var.r(4);
                    if (a0Var.g()) {
                        a0Var.r(5);
                    }
                    if (i6 == 2 || i6 == 3) {
                        a0Var.r(6);
                    }
                    if (h5 == 2) {
                        a0Var.q();
                    }
                }
                int floor = ((int) Math.floor(Math.log(i4 - 1) / Math.log(2.0d))) + 1;
                int h6 = a0Var.h(2);
                if (h6 > 0 && a0Var.g()) {
                    a0Var.r(floor);
                }
                if (a0Var.g()) {
                    a0Var.r(floor);
                }
                if (i5 == 0 && h6 == 0) {
                    a0Var.q();
                }
            } else if (h4 == 3) {
                k(a0Var, 4, 8, 16);
                int k5 = k(a0Var, 4, 8, 16);
                if (a0Var.g()) {
                    k(a0Var, 8, 16, 0);
                }
                a0Var.q();
                if (k5 > 0) {
                    a0Var.r(k5 * 8);
                }
            }
        }
    }

    private static void n(y0.a0 a0Var, int i4) {
        int h4;
        boolean g4 = a0Var.g();
        int i5 = g4 ? 1 : 5;
        int i6 = g4 ? 7 : 5;
        int i7 = g4 ? 8 : 6;
        int i8 = 0;
        while (i8 < i4) {
            if (a0Var.g()) {
                a0Var.r(7);
                h4 = 0;
            } else {
                if (a0Var.h(2) == 3 && a0Var.h(i6) * i5 != 0) {
                    a0Var.q();
                }
                h4 = a0Var.h(i7) * i5;
                if (h4 != 0 && h4 != 180) {
                    a0Var.q();
                }
                a0Var.q();
            }
            if (h4 != 0 && h4 != 180 && a0Var.g()) {
                i8++;
            }
            i8++;
        }
    }

    private static void o(y0.a0 a0Var) {
        a0Var.r(3);
        a0Var.r(8);
        boolean g4 = a0Var.g();
        boolean g5 = a0Var.g();
        if (g4) {
            a0Var.r(5);
        }
        if (g5) {
            a0Var.r(6);
        }
    }

    private static void p(y0.a0 a0Var) {
        int h4 = a0Var.h(2);
        if (h4 == 0) {
            a0Var.r(6);
            return;
        }
        int k4 = k(a0Var, 5, 8, 16) + 1;
        if (h4 == 1) {
            a0Var.r(k4 * 7);
        } else if (h4 == 2) {
            n(a0Var, k4);
        }
    }
}
