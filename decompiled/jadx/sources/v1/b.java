package v1;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.a;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.net.HttpStatus;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class b {
    private static final int[] a = {1, 2, 3, 6};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f14137b = {48000, 44100, 32000};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f14138c = {24000, 22050, 16000};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f14139d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f14140e = {32, 40, 48, 56, 64, 80, 96, 112, 128, Input.Keys.NUMPAD_ENTER, Input.Keys.F22, 224, 256, 320, 384, 448, 512, 576, 640};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f14141f = {69, 87, 104, 121, Input.Keys.F9, 174, 208, Input.Keys.COLON, 278, 348, HttpStatus.SC_EXPECTATION_FAILED, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* renamed from: v1.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0137b {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14142b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14143c;

        /* renamed from: d, reason: collision with root package name */
        public final int f14144d;

        /* renamed from: e, reason: collision with root package name */
        public final int f14145e;

        /* renamed from: f, reason: collision with root package name */
        public final int f14146f;

        /* renamed from: g, reason: collision with root package name */
        public final int f14147g;

        private C0137b(String str, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.a = str;
            this.f14142b = i4;
            this.f14144d = i5;
            this.f14143c = i6;
            this.f14145e = i7;
            this.f14146f = i8;
            this.f14147g = i9;
        }
    }

    private static int a(int i4, int i5, int i6) {
        return (i4 * i5) / (i6 * 32);
    }

    public static int b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit() - 10;
        for (int i4 = position; i4 <= limit; i4++) {
            if ((y0.n0.N(byteBuffer, i4 + 4) & (-2)) == -126718022) {
                return i4 - position;
            }
        }
        return -1;
    }

    private static int c(int i4, int i5) {
        int i6 = i5 / 2;
        if (i4 < 0) {
            return -1;
        }
        int[] iArr = f14137b;
        if (i4 >= iArr.length || i5 < 0) {
            return -1;
        }
        int[] iArr2 = f14141f;
        if (i6 >= iArr2.length) {
            return -1;
        }
        int i7 = iArr[i4];
        if (i7 == 44100) {
            return (iArr2[i6] + (i5 % 2)) * 2;
        }
        int i8 = f14140e[i6];
        return i7 == 32000 ? i8 * 6 : i8 * 4;
    }

    public static androidx.media3.common.a d(y0.b0 b0Var, String str, String str2, DrmInitData drmInitData) {
        y0.a0 a0Var = new y0.a0();
        a0Var.m(b0Var);
        int i4 = f14137b[a0Var.h(2)];
        a0Var.r(8);
        int i5 = f14139d[a0Var.h(3)];
        if (a0Var.h(1) != 0) {
            i5++;
        }
        int i6 = f14140e[a0Var.h(5)] * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;
        a0Var.c();
        b0Var.U(a0Var.d());
        return new a.b().a0(str).o0("audio/ac3").N(i5).p0(i4).U(drmInitData).e0(str2).M(i6).j0(i6).K();
    }

    public static int e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static C0137b f(y0.a0 a0Var) {
        int i4;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int e4 = a0Var.e();
        a0Var.r(40);
        boolean z4 = a0Var.h(5) > 10;
        a0Var.p(e4);
        int i16 = -1;
        if (z4) {
            a0Var.r(16);
            int h4 = a0Var.h(2);
            if (h4 == 0) {
                i16 = 0;
            } else if (h4 == 1) {
                i16 = 1;
            } else if (h4 == 2) {
                i16 = 2;
            }
            a0Var.r(3);
            int h5 = (a0Var.h(11) + 1) * 2;
            int h6 = a0Var.h(2);
            if (h6 == 3) {
                i11 = f14138c[a0Var.h(2)];
                i10 = 3;
                i12 = 6;
            } else {
                int h7 = a0Var.h(2);
                int i17 = a[h7];
                i10 = h7;
                i11 = f14137b[h6];
                i12 = i17;
            }
            int i18 = i12 * 256;
            int a3 = a(h5, i11, i12);
            int h8 = a0Var.h(3);
            boolean g4 = a0Var.g();
            i4 = f14139d[h8] + (g4 ? 1 : 0);
            a0Var.r(10);
            if (a0Var.g()) {
                a0Var.r(8);
            }
            if (h8 == 0) {
                a0Var.r(5);
                if (a0Var.g()) {
                    a0Var.r(8);
                }
            }
            if (i16 == 1 && a0Var.g()) {
                a0Var.r(16);
            }
            if (a0Var.g()) {
                if (h8 > 2) {
                    a0Var.r(2);
                }
                if ((h8 & 1) == 0 || h8 <= 2) {
                    i14 = 6;
                } else {
                    i14 = 6;
                    a0Var.r(6);
                }
                if ((h8 & 4) != 0) {
                    a0Var.r(i14);
                }
                if (g4 && a0Var.g()) {
                    a0Var.r(5);
                }
                if (i16 == 0) {
                    if (a0Var.g()) {
                        i15 = 6;
                        a0Var.r(6);
                    } else {
                        i15 = 6;
                    }
                    if (h8 == 0 && a0Var.g()) {
                        a0Var.r(i15);
                    }
                    if (a0Var.g()) {
                        a0Var.r(i15);
                    }
                    int h9 = a0Var.h(2);
                    if (h9 == 1) {
                        a0Var.r(5);
                    } else if (h9 == 2) {
                        a0Var.r(12);
                    } else if (h9 == 3) {
                        int h10 = a0Var.h(5);
                        if (a0Var.g()) {
                            a0Var.r(5);
                            if (a0Var.g()) {
                                a0Var.r(4);
                            }
                            if (a0Var.g()) {
                                a0Var.r(4);
                            }
                            if (a0Var.g()) {
                                a0Var.r(4);
                            }
                            if (a0Var.g()) {
                                a0Var.r(4);
                            }
                            if (a0Var.g()) {
                                a0Var.r(4);
                            }
                            if (a0Var.g()) {
                                a0Var.r(4);
                            }
                            if (a0Var.g()) {
                                a0Var.r(4);
                            }
                            if (a0Var.g()) {
                                if (a0Var.g()) {
                                    a0Var.r(4);
                                }
                                if (a0Var.g()) {
                                    a0Var.r(4);
                                }
                            }
                        }
                        if (a0Var.g()) {
                            a0Var.r(5);
                            if (a0Var.g()) {
                                a0Var.r(7);
                                if (a0Var.g()) {
                                    a0Var.r(8);
                                }
                            }
                        }
                        a0Var.r((h10 + 2) * 8);
                        a0Var.c();
                    }
                    if (h8 < 2) {
                        if (a0Var.g()) {
                            a0Var.r(14);
                        }
                        if (h8 == 0 && a0Var.g()) {
                            a0Var.r(14);
                        }
                    }
                    if (a0Var.g()) {
                        if (i10 == 0) {
                            a0Var.r(5);
                        } else {
                            for (int i19 = 0; i19 < i12; i19++) {
                                if (a0Var.g()) {
                                    a0Var.r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (a0Var.g()) {
                a0Var.r(5);
                if (h8 == 2) {
                    a0Var.r(4);
                }
                if (h8 >= 6) {
                    a0Var.r(2);
                }
                if (a0Var.g()) {
                    a0Var.r(8);
                }
                if (h8 == 0 && a0Var.g()) {
                    a0Var.r(8);
                }
                if (h6 < 3) {
                    a0Var.q();
                }
            }
            if (i16 == 0 && i10 != 3) {
                a0Var.q();
            }
            if (i16 == 2 && (i10 == 3 || a0Var.g())) {
                i13 = 6;
                a0Var.r(6);
            } else {
                i13 = 6;
            }
            str = (a0Var.g() && a0Var.h(i13) == 1 && a0Var.h(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
            i5 = i16;
            i6 = i18;
            i8 = h5;
            i9 = i11;
            i7 = a3;
        } else {
            a0Var.r(32);
            int h11 = a0Var.h(2);
            String str2 = h11 == 3 ? null : "audio/ac3";
            int h12 = a0Var.h(6);
            int i20 = f14140e[h12 / 2] * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;
            int c2 = c(h11, h12);
            a0Var.r(8);
            int h13 = a0Var.h(3);
            if ((h13 & 1) != 0 && h13 != 1) {
                a0Var.r(2);
            }
            if ((h13 & 4) != 0) {
                a0Var.r(2);
            }
            if (h13 == 2) {
                a0Var.r(2);
            }
            int[] iArr = f14137b;
            int i21 = h11 < iArr.length ? iArr[h11] : -1;
            i4 = f14139d[h13] + (a0Var.g() ? 1 : 0);
            i5 = -1;
            str = str2;
            i6 = 1536;
            i7 = i20;
            i8 = c2;
            i9 = i21;
        }
        return new C0137b(str, i5, i4, i9, i8, i6, i7);
    }

    public static int g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b2 = bArr[4];
        return c((b2 & 192) >> 6, b2 & 63);
    }

    public static androidx.media3.common.a h(y0.b0 b0Var, String str, String str2, DrmInitData drmInitData) {
        String str3;
        y0.a0 a0Var = new y0.a0();
        a0Var.m(b0Var);
        int h4 = a0Var.h(13) * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;
        a0Var.r(3);
        int i4 = f14137b[a0Var.h(2)];
        a0Var.r(10);
        int i5 = f14139d[a0Var.h(3)];
        if (a0Var.h(1) != 0) {
            i5++;
        }
        a0Var.r(3);
        int h5 = a0Var.h(4);
        a0Var.r(1);
        if (h5 > 0) {
            a0Var.r(6);
            if (a0Var.h(1) != 0) {
                i5 += 2;
            }
            a0Var.r(1);
        }
        if (a0Var.b() > 7) {
            a0Var.r(7);
            if (a0Var.h(1) != 0) {
                str3 = "audio/eac3-joc";
                a0Var.c();
                b0Var.U(a0Var.d());
                return new a.b().a0(str).o0(str3).N(i5).p0(i4).U(drmInitData).e0(str2).j0(h4).K();
            }
        }
        str3 = "audio/eac3";
        a0Var.c();
        b0Var.U(a0Var.d());
        return new a.b().a0(str).o0(str3).N(i5).p0(i4).U(drmInitData).e0(str2).j0(h4).K();
    }

    public static int i(ByteBuffer byteBuffer, int i4) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i4) + ((byteBuffer.get((byteBuffer.position() + i4) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    public static int j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b2 = bArr[7];
            if ((b2 & 254) == 186) {
                return 40 << ((bArr[(b2 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
