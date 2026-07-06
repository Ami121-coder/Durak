package v1;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.GL31;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class p {
    private static final int[] a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f14247b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f14248c = {64, 112, 128, Input.Keys.F22, 224, 256, 384, 448, 512, 640, GL20.GL_SRC_COLOR, 896, 1024, 1152, GL20.GL_INVALID_ENUM, 1536, 1920, GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT, GL20.GL_CW, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, GL30.GL_COLOR, GL20.GL_KEEP};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f14249d = {8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f14250e = {5, 8, 10, 12};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f14251f = {6, 9, 12, 15};

    /* renamed from: g, reason: collision with root package name */
    private static final int[] f14252g = {2, 4, 6, 8};

    /* renamed from: h, reason: collision with root package name */
    private static final int[] f14253h = {9, 11, 13, 16};

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f14254i = {5, 8, 10, 12};

    /* loaded from: classes.dex */
    public static final class b {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14255b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14256c;

        /* renamed from: d, reason: collision with root package name */
        public final int f14257d;

        /* renamed from: e, reason: collision with root package name */
        public final long f14258e;

        /* renamed from: f, reason: collision with root package name */
        public final int f14259f;

        private b(String str, int i4, int i5, int i6, long j2, int i7) {
            this.a = str;
            this.f14256c = i4;
            this.f14255b = i5;
            this.f14257d = i6;
            this.f14258e = j2;
            this.f14259f = i7;
        }
    }

    private static void a(byte[] bArr, int i4) {
        int i5 = i4 - 2;
        if (((bArr[i4 - 1] & 255) | ((bArr[i5] << 8) & MeshBuilder.MAX_INDEX)) != y0.n0.u(bArr, 0, i5, MeshBuilder.MAX_INDEX)) {
            throw ParserException.a("CRC check failed", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int b(byte[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 7
            r4 = 6
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4f
            r2 = -1
            if (r1 == r2) goto L3e
            r2 = 31
            if (r1 == r2) goto L26
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L20:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
            goto L5e
        L26:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
        L36:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = r5
            goto L5e
        L3e:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
            goto L36
        L4f:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L20
        L5e:
            if (r0 == 0) goto L64
            int r7 = r7 * 16
            int r7 = r7 / 14
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.p.b(byte[]):int");
    }

    public static int c(int i4) {
        if (i4 == 2147385345 || i4 == -25230976 || i4 == 536864768 || i4 == -14745368) {
            return 1;
        }
        if (i4 == 1683496997 || i4 == 622876772) {
            return 2;
        }
        if (i4 == 1078008818 || i4 == -233094848) {
            return 3;
        }
        return (i4 == 1908687592 || i4 == -398277519) ? 4 : 0;
    }

    private static y0.a0 d(byte[] bArr) {
        byte b2 = bArr[0];
        if (b2 == Byte.MAX_VALUE || b2 == 100 || b2 == 64 || b2 == 113) {
            return new y0.a0(bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        if (e(copyOf)) {
            for (int i4 = 0; i4 < copyOf.length - 1; i4 += 2) {
                byte b5 = copyOf[i4];
                int i5 = i4 + 1;
                copyOf[i4] = copyOf[i5];
                copyOf[i5] = b5;
            }
        }
        y0.a0 a0Var = new y0.a0(copyOf);
        if (copyOf[0] == 31) {
            y0.a0 a0Var2 = new y0.a0(copyOf);
            while (a0Var2.b() >= 16) {
                a0Var2.r(2);
                a0Var.f(a0Var2.h(14), 14);
            }
        }
        a0Var.n(copyOf);
        return a0Var;
    }

    private static boolean e(byte[] bArr) {
        byte b2 = bArr[0];
        return b2 == -2 || b2 == -1 || b2 == 37 || b2 == -14 || b2 == -24;
    }

    public static int f(ByteBuffer byteBuffer) {
        int i4;
        byte b2;
        int i5;
        byte b5;
        if (byteBuffer.getInt(0) == -233094848 || byteBuffer.getInt(0) == -398277519) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == 622876772) {
            return 4096;
        }
        int position = byteBuffer.position();
        byte b6 = byteBuffer.get(position);
        if (b6 != -2) {
            if (b6 == -1) {
                i4 = (byteBuffer.get(position + 4) & 7) << 4;
                b5 = byteBuffer.get(position + 7);
            } else if (b6 != 31) {
                i4 = (byteBuffer.get(position + 4) & 1) << 6;
                b2 = byteBuffer.get(position + 5);
            } else {
                i4 = (byteBuffer.get(position + 5) & 7) << 4;
                b5 = byteBuffer.get(position + 6);
            }
            i5 = b5 & 60;
            return (((i5 >> 2) | i4) + 1) * 32;
        }
        i4 = (byteBuffer.get(position + 5) & 1) << 6;
        b2 = byteBuffer.get(position + 4);
        i5 = b2 & 252;
        return (((i5 >> 2) | i4) + 1) * 32;
    }

    public static int g(byte[] bArr) {
        int i4;
        byte b2;
        int i5;
        byte b5;
        byte b6 = bArr[0];
        if (b6 != -2) {
            if (b6 == -1) {
                i4 = (bArr[4] & 7) << 4;
                b5 = bArr[7];
            } else if (b6 != 31) {
                i4 = (bArr[4] & 1) << 6;
                b2 = bArr[5];
            } else {
                i4 = (bArr[5] & 7) << 4;
                b5 = bArr[6];
            }
            i5 = b5 & 60;
            return (((i5 >> 2) | i4) + 1) * 32;
        }
        i4 = (bArr[5] & 1) << 6;
        b2 = bArr[4];
        i5 = b2 & 252;
        return (((i5 >> 2) | i4) + 1) * 32;
    }

    public static androidx.media3.common.a h(byte[] bArr, String str, String str2, int i4, DrmInitData drmInitData) {
        y0.a0 d3 = d(bArr);
        d3.r(60);
        int i5 = a[d3.h(6)];
        int i6 = f14247b[d3.h(4)];
        int h4 = d3.h(5);
        int[] iArr = f14248c;
        int i7 = h4 >= iArr.length ? -1 : (iArr[h4] * AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT) / 2;
        d3.r(10);
        return new a.b().a0(str).o0("audio/vnd.dts").M(i7).N(i5 + (d3.h(2) > 0 ? 1 : 0)).p0(i6).U(drmInitData).e0(str2).m0(i4).K();
    }

    public static b i(byte[] bArr) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        long j2;
        int i9;
        y0.a0 d3 = d(bArr);
        d3.r(40);
        int h4 = d3.h(2);
        if (d3.g()) {
            i4 = 20;
            i5 = 12;
        } else {
            i4 = 16;
            i5 = 8;
        }
        d3.r(i5);
        int h5 = d3.h(i4) + 1;
        boolean g4 = d3.g();
        int i10 = 0;
        if (g4) {
            i6 = d3.h(2);
            int h6 = (d3.h(3) + 1) * 512;
            if (d3.g()) {
                d3.r(36);
            }
            int h7 = d3.h(3) + 1;
            int h8 = d3.h(3) + 1;
            if (h7 != 1 || h8 != 1) {
                throw ParserException.d("Multiple audio presentations or assets not supported");
            }
            int i11 = h4 + 1;
            int h9 = d3.h(i11);
            for (int i12 = 0; i12 < i11; i12++) {
                if (((h9 >> i12) & 1) == 1) {
                    d3.r(8);
                }
            }
            if (d3.g()) {
                d3.r(2);
                int h10 = (d3.h(2) + 1) << 2;
                int h11 = d3.h(2) + 1;
                while (i10 < h11) {
                    d3.r(h10);
                    i10++;
                }
            }
            i10 = h6;
        } else {
            i6 = -1;
        }
        d3.r(i4);
        d3.r(12);
        if (g4) {
            if (d3.g()) {
                d3.r(4);
            }
            if (d3.g()) {
                d3.r(24);
            }
            if (d3.g()) {
                d3.s(d3.h(10) + 1);
            }
            d3.r(5);
            int i13 = f14249d[d3.h(4)];
            i8 = d3.h(8) + 1;
            i7 = i13;
        } else {
            i7 = -2147483647;
            i8 = -1;
        }
        if (g4) {
            if (i6 == 0) {
                i9 = 32000;
            } else if (i6 == 1) {
                i9 = 44100;
            } else {
                if (i6 != 2) {
                    throw ParserException.a("Unsupported reference clock code in DTS HD header: " + i6, null);
                }
                i9 = 48000;
            }
            j2 = y0.n0.S0(i10, 1000000L, i9);
        } else {
            j2 = -9223372036854775807L;
        }
        return new b("audio/vnd.dts.hd;profile=lbr", i8, i7, h5, j2, 0);
    }

    public static int j(byte[] bArr) {
        y0.a0 d3 = d(bArr);
        d3.r(42);
        return d3.h(d3.g() ? 12 : 8) + 1;
    }

    public static b k(byte[] bArr, AtomicInteger atomicInteger) {
        int i4;
        long j2;
        int i5;
        int i6;
        y0.a0 d3 = d(bArr);
        int i7 = d3.h(32) == 1078008818 ? 1 : 0;
        int m4 = m(d3, f14250e, true) + 1;
        if (i7 == 0) {
            i4 = -2147483647;
            j2 = -9223372036854775807L;
        } else {
            if (!d3.g()) {
                throw ParserException.d("Only supports full channel mask-based audio presentation");
            }
            a(bArr, m4);
            int h4 = d3.h(2);
            if (h4 == 0) {
                i5 = 512;
            } else if (h4 == 1) {
                i5 = 480;
            } else {
                if (h4 != 2) {
                    throw ParserException.a("Unsupported base duration index in DTS UHD header: " + h4, null);
                }
                i5 = 384;
            }
            int h5 = i5 * (d3.h(3) + 1);
            int h6 = d3.h(2);
            if (h6 == 0) {
                i6 = 32000;
            } else if (h6 == 1) {
                i6 = 44100;
            } else {
                if (h6 != 2) {
                    throw ParserException.a("Unsupported clock rate index in DTS UHD header: " + h6, null);
                }
                i6 = 48000;
            }
            if (d3.g()) {
                d3.r(36);
            }
            i4 = (1 << d3.h(2)) * i6;
            j2 = y0.n0.S0(h5, 1000000L, i6);
        }
        int i8 = i4;
        long j4 = j2;
        int i9 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            i9 += m(d3, f14251f, true);
        }
        if (i7 != 0) {
            atomicInteger.set(m(d3, f14252g, true));
        }
        return new b("audio/vnd.dts.uhd;profile=p2", 2, i8, m4 + i9 + (atomicInteger.get() != 0 ? m(d3, f14253h, true) : 0), j4, 0);
    }

    public static int l(byte[] bArr) {
        y0.a0 d3 = d(bArr);
        d3.r(32);
        return m(d3, f14254i, true) + 1;
    }

    private static int m(y0.a0 a0Var, int[] iArr, boolean z4) {
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < 3 && a0Var.g(); i6++) {
            i5++;
        }
        if (z4) {
            int i7 = 0;
            while (i4 < i5) {
                i7 += 1 << iArr[i4];
                i4++;
            }
            i4 = i7;
        }
        return i4 + a0Var.h(iArr[i5]);
    }
}
