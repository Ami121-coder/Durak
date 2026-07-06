package v1;

import android.util.Base64;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.vorbis.VorbisComment;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class v0 {

    /* loaded from: classes.dex */
    public static final class a {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        public final String[] f14273b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14274c;

        public a(String str, String[] strArr, int i4) {
            this.a = str;
            this.f14273b = strArr;
            this.f14274c = i4;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final boolean a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14275b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14276c;

        /* renamed from: d, reason: collision with root package name */
        public final int f14277d;

        public b(boolean z4, int i4, int i5, int i6) {
            this.a = z4;
            this.f14275b = i4;
            this.f14276c = i5;
            this.f14277d = i6;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14278b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14279c;

        /* renamed from: d, reason: collision with root package name */
        public final int f14280d;

        /* renamed from: e, reason: collision with root package name */
        public final int f14281e;

        /* renamed from: f, reason: collision with root package name */
        public final int f14282f;

        /* renamed from: g, reason: collision with root package name */
        public final int f14283g;

        /* renamed from: h, reason: collision with root package name */
        public final int f14284h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f14285i;

        /* renamed from: j, reason: collision with root package name */
        public final byte[] f14286j;

        public c(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z4, byte[] bArr) {
            this.a = i4;
            this.f14278b = i5;
            this.f14279c = i6;
            this.f14280d = i7;
            this.f14281e = i8;
            this.f14282f = i9;
            this.f14283g = i10;
            this.f14284h = i11;
            this.f14285i = z4;
            this.f14286j = bArr;
        }
    }

    public static int[] a(int i4) {
        if (i4 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i4 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i4 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i4 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i4 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static int b(int i4) {
        int i5 = 0;
        while (i4 > 0) {
            i5++;
            i4 >>>= 1;
        }
        return i5;
    }

    private static long c(long j2, long j4) {
        return (long) Math.floor(Math.pow(j2, 1.0d / j4));
    }

    public static Metadata d(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            String str = (String) list.get(i4);
            String[] a12 = y0.n0.a1(str, "=");
            if (a12.length != 2) {
                y0.n.h("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (a12[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(PictureFrame.a(new y0.b0(Base64.decode(a12[1], 0))));
                } catch (RuntimeException e4) {
                    y0.n.i("VorbisUtil", "Failed to parse vorbis picture", e4);
                }
            } else {
                arrayList.add(new VorbisComment(a12[0], a12[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static ImmutableList e(byte[] bArr) {
        y0.b0 b0Var = new y0.b0(bArr);
        b0Var.V(1);
        int i4 = 0;
        while (b0Var.a() > 0 && b0Var.j() == 255) {
            i4 += 255;
            b0Var.V(1);
        }
        int H = i4 + b0Var.H();
        int i5 = 0;
        while (b0Var.a() > 0 && b0Var.j() == 255) {
            i5 += 255;
            b0Var.V(1);
        }
        int H2 = i5 + b0Var.H();
        byte[] bArr2 = new byte[H];
        int f4 = b0Var.f();
        System.arraycopy(bArr, f4, bArr2, 0, H);
        int i6 = f4 + H + H2;
        int length = bArr.length - i6;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i6, bArr3, 0, length);
        return ImmutableList.of(bArr2, bArr3);
    }

    private static void f(u0 u0Var) {
        int d3 = u0Var.d(6) + 1;
        for (int i4 = 0; i4 < d3; i4++) {
            int d4 = u0Var.d(16);
            if (d4 == 0) {
                u0Var.e(8);
                u0Var.e(16);
                u0Var.e(16);
                u0Var.e(6);
                u0Var.e(8);
                int d5 = u0Var.d(4) + 1;
                for (int i5 = 0; i5 < d5; i5++) {
                    u0Var.e(8);
                }
            } else {
                if (d4 != 1) {
                    throw ParserException.a("floor type greater than 1 not decodable: " + d4, null);
                }
                int d6 = u0Var.d(5);
                int[] iArr = new int[d6];
                int i6 = -1;
                for (int i7 = 0; i7 < d6; i7++) {
                    int d7 = u0Var.d(4);
                    iArr[i7] = d7;
                    if (d7 > i6) {
                        i6 = d7;
                    }
                }
                int i8 = i6 + 1;
                int[] iArr2 = new int[i8];
                for (int i9 = 0; i9 < i8; i9++) {
                    iArr2[i9] = u0Var.d(3) + 1;
                    int d8 = u0Var.d(2);
                    if (d8 > 0) {
                        u0Var.e(8);
                    }
                    for (int i10 = 0; i10 < (1 << d8); i10++) {
                        u0Var.e(8);
                    }
                }
                u0Var.e(2);
                int d9 = u0Var.d(4);
                int i11 = 0;
                int i12 = 0;
                for (int i13 = 0; i13 < d6; i13++) {
                    i11 += iArr2[iArr[i13]];
                    while (i12 < i11) {
                        u0Var.e(d9);
                        i12++;
                    }
                }
            }
        }
    }

    private static void g(int i4, u0 u0Var) {
        int d3 = u0Var.d(6) + 1;
        for (int i5 = 0; i5 < d3; i5++) {
            int d4 = u0Var.d(16);
            if (d4 != 0) {
                y0.n.c("VorbisUtil", "mapping type other than 0 not supported: " + d4);
            } else {
                int d5 = u0Var.c() ? u0Var.d(4) + 1 : 1;
                if (u0Var.c()) {
                    int d6 = u0Var.d(8) + 1;
                    for (int i6 = 0; i6 < d6; i6++) {
                        int i7 = i4 - 1;
                        u0Var.e(b(i7));
                        u0Var.e(b(i7));
                    }
                }
                if (u0Var.d(2) != 0) {
                    throw ParserException.a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (d5 > 1) {
                    for (int i8 = 0; i8 < i4; i8++) {
                        u0Var.e(4);
                    }
                }
                for (int i9 = 0; i9 < d5; i9++) {
                    u0Var.e(8);
                    u0Var.e(8);
                    u0Var.e(8);
                }
            }
        }
    }

    private static b[] h(u0 u0Var) {
        int d3 = u0Var.d(6) + 1;
        b[] bVarArr = new b[d3];
        for (int i4 = 0; i4 < d3; i4++) {
            bVarArr[i4] = new b(u0Var.c(), u0Var.d(16), u0Var.d(16), u0Var.d(8));
        }
        return bVarArr;
    }

    private static void i(u0 u0Var) {
        int d3 = u0Var.d(6) + 1;
        for (int i4 = 0; i4 < d3; i4++) {
            if (u0Var.d(16) > 2) {
                throw ParserException.a("residueType greater than 2 is not decodable", null);
            }
            u0Var.e(24);
            u0Var.e(24);
            u0Var.e(24);
            int d4 = u0Var.d(6) + 1;
            u0Var.e(8);
            int[] iArr = new int[d4];
            for (int i5 = 0; i5 < d4; i5++) {
                iArr[i5] = ((u0Var.c() ? u0Var.d(5) : 0) * 8) + u0Var.d(3);
            }
            for (int i6 = 0; i6 < d4; i6++) {
                for (int i7 = 0; i7 < 8; i7++) {
                    if ((iArr[i6] & (1 << i7)) != 0) {
                        u0Var.e(8);
                    }
                }
            }
        }
    }

    public static a j(y0.b0 b0Var) {
        return k(b0Var, true, true);
    }

    public static a k(y0.b0 b0Var, boolean z4, boolean z5) {
        if (z4) {
            o(3, b0Var, false);
        }
        String E = b0Var.E((int) b0Var.x());
        int length = E.length();
        long x4 = b0Var.x();
        String[] strArr = new String[(int) x4];
        int i4 = length + 15;
        for (int i5 = 0; i5 < x4; i5++) {
            String E2 = b0Var.E((int) b0Var.x());
            strArr[i5] = E2;
            i4 = i4 + 4 + E2.length();
        }
        if (z5 && (b0Var.H() & 1) == 0) {
            throw ParserException.a("framing bit expected to be set", null);
        }
        return new a(E, strArr, i4 + 1);
    }

    public static c l(y0.b0 b0Var) {
        o(1, b0Var, false);
        int y4 = b0Var.y();
        int H = b0Var.H();
        int y5 = b0Var.y();
        int u2 = b0Var.u();
        if (u2 <= 0) {
            u2 = -1;
        }
        int u4 = b0Var.u();
        if (u4 <= 0) {
            u4 = -1;
        }
        int u5 = b0Var.u();
        if (u5 <= 0) {
            u5 = -1;
        }
        int H2 = b0Var.H();
        return new c(y4, H, y5, u2, u4, u5, (int) Math.pow(2.0d, H2 & 15), (int) Math.pow(2.0d, (H2 & 240) >> 4), (b0Var.H() & 1) > 0, Arrays.copyOf(b0Var.e(), b0Var.g()));
    }

    public static b[] m(y0.b0 b0Var, int i4) {
        o(5, b0Var, false);
        int H = b0Var.H() + 1;
        u0 u0Var = new u0(b0Var.e());
        u0Var.e(b0Var.f() * 8);
        for (int i5 = 0; i5 < H; i5++) {
            n(u0Var);
        }
        int d3 = u0Var.d(6) + 1;
        for (int i6 = 0; i6 < d3; i6++) {
            if (u0Var.d(16) != 0) {
                throw ParserException.a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        f(u0Var);
        i(u0Var);
        g(i4, u0Var);
        b[] h4 = h(u0Var);
        if (u0Var.c()) {
            return h4;
        }
        throw ParserException.a("framing bit after modes not set as expected", null);
    }

    private static void n(u0 u0Var) {
        if (u0Var.d(24) != 5653314) {
            throw ParserException.a("expected code book to start with [0x56, 0x43, 0x42] at " + u0Var.b(), null);
        }
        int d3 = u0Var.d(16);
        int d4 = u0Var.d(24);
        int i4 = 0;
        if (u0Var.c()) {
            u0Var.e(5);
            while (i4 < d4) {
                i4 += u0Var.d(b(d4 - i4));
            }
        } else {
            boolean c2 = u0Var.c();
            while (i4 < d4) {
                if (!c2) {
                    u0Var.e(5);
                } else if (u0Var.c()) {
                    u0Var.e(5);
                }
                i4++;
            }
        }
        int d5 = u0Var.d(4);
        if (d5 > 2) {
            throw ParserException.a("lookup type greater than 2 not decodable: " + d5, null);
        }
        if (d5 == 1 || d5 == 2) {
            u0Var.e(32);
            u0Var.e(32);
            int d6 = u0Var.d(4) + 1;
            u0Var.e(1);
            u0Var.e((int) ((d5 == 1 ? d3 != 0 ? c(d4, d3) : 0L : d3 * d4) * d6));
        }
    }

    public static boolean o(int i4, y0.b0 b0Var, boolean z4) {
        if (b0Var.a() < 7) {
            if (z4) {
                return false;
            }
            throw ParserException.a("too short header: " + b0Var.a(), null);
        }
        if (b0Var.H() != i4) {
            if (z4) {
                return false;
            }
            throw ParserException.a("expected header type " + Integer.toHexString(i4), null);
        }
        if (b0Var.H() == 118 && b0Var.H() == 111 && b0Var.H() == 114 && b0Var.H() == 98 && b0Var.H() == 105 && b0Var.H() == 115) {
            return true;
        }
        if (z4) {
            return false;
        }
        throw ParserException.a("expected characters 'vorbis'", null);
    }
}
