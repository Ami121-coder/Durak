package z0;

import java.nio.ByteBuffer;
import java.util.Arrays;
import v0.h;
import y0.n;

/* loaded from: classes.dex */
public abstract class a {
    public static final byte[] a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f14929b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c, reason: collision with root package name */
    private static final Object f14930c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static int[] f14931d = new int[10];

    /* renamed from: z0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0148a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f14932b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14933c;

        /* renamed from: d, reason: collision with root package name */
        public final int f14934d;

        /* renamed from: e, reason: collision with root package name */
        public final int f14935e;

        /* renamed from: f, reason: collision with root package name */
        public final int f14936f;

        /* renamed from: g, reason: collision with root package name */
        public final int f14937g;

        /* renamed from: h, reason: collision with root package name */
        public final int[] f14938h;

        /* renamed from: i, reason: collision with root package name */
        public final int f14939i;

        /* renamed from: j, reason: collision with root package name */
        public final int f14940j;

        /* renamed from: k, reason: collision with root package name */
        public final int f14941k;

        /* renamed from: l, reason: collision with root package name */
        public final int f14942l;

        /* renamed from: m, reason: collision with root package name */
        public final float f14943m;

        /* renamed from: n, reason: collision with root package name */
        public final int f14944n;

        /* renamed from: o, reason: collision with root package name */
        public final int f14945o;

        /* renamed from: p, reason: collision with root package name */
        public final int f14946p;

        /* renamed from: q, reason: collision with root package name */
        public final int f14947q;

        public C0148a(int i4, boolean z4, int i5, int i6, int i7, int i8, int i9, int[] iArr, int i10, int i11, int i12, int i13, float f4, int i14, int i15, int i16, int i17) {
            this.a = i4;
            this.f14932b = z4;
            this.f14933c = i5;
            this.f14934d = i6;
            this.f14935e = i7;
            this.f14936f = i8;
            this.f14937g = i9;
            this.f14938h = iArr;
            this.f14939i = i10;
            this.f14940j = i11;
            this.f14941k = i12;
            this.f14942l = i13;
            this.f14943m = f4;
            this.f14944n = i14;
            this.f14945o = i15;
            this.f14946p = i16;
            this.f14947q = i17;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14948b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f14949c;

        public b(int i4, int i5, boolean z4) {
            this.a = i4;
            this.f14948b = i5;
            this.f14949c = z4;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14950b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14951c;

        /* renamed from: d, reason: collision with root package name */
        public final int f14952d;

        /* renamed from: e, reason: collision with root package name */
        public final int f14953e;

        /* renamed from: f, reason: collision with root package name */
        public final int f14954f;

        /* renamed from: g, reason: collision with root package name */
        public final int f14955g;

        /* renamed from: h, reason: collision with root package name */
        public final float f14956h;

        /* renamed from: i, reason: collision with root package name */
        public final int f14957i;

        /* renamed from: j, reason: collision with root package name */
        public final int f14958j;

        /* renamed from: k, reason: collision with root package name */
        public final boolean f14959k;

        /* renamed from: l, reason: collision with root package name */
        public final boolean f14960l;

        /* renamed from: m, reason: collision with root package name */
        public final int f14961m;

        /* renamed from: n, reason: collision with root package name */
        public final int f14962n;

        /* renamed from: o, reason: collision with root package name */
        public final int f14963o;

        /* renamed from: p, reason: collision with root package name */
        public final boolean f14964p;

        /* renamed from: q, reason: collision with root package name */
        public final int f14965q;

        /* renamed from: r, reason: collision with root package name */
        public final int f14966r;

        /* renamed from: s, reason: collision with root package name */
        public final int f14967s;

        /* renamed from: t, reason: collision with root package name */
        public final int f14968t;

        public c(int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f4, int i11, int i12, boolean z4, boolean z5, int i13, int i14, int i15, boolean z6, int i16, int i17, int i18, int i19) {
            this.a = i4;
            this.f14950b = i5;
            this.f14951c = i6;
            this.f14952d = i7;
            this.f14953e = i8;
            this.f14954f = i9;
            this.f14955g = i10;
            this.f14956h = f4;
            this.f14957i = i11;
            this.f14958j = i12;
            this.f14959k = z4;
            this.f14960l = z5;
            this.f14961m = i13;
            this.f14962n = i14;
            this.f14963o = i15;
            this.f14964p = z6;
            this.f14965q = i16;
            this.f14966r = i17;
            this.f14967s = i18;
            this.f14968t = i19;
        }
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = i4 + 1;
            if (i6 >= position) {
                byteBuffer.clear();
                return;
            }
            int i7 = byteBuffer.get(i4) & 255;
            if (i5 == 3) {
                if (i7 == 1 && (byteBuffer.get(i6) & 31) == 7) {
                    ByteBuffer duplicate = byteBuffer.duplicate();
                    duplicate.position(i4 - 3);
                    duplicate.limit(position);
                    byteBuffer.position(0);
                    byteBuffer.put(duplicate);
                    return;
                }
            } else if (i7 == 0) {
                i5++;
            }
            if (i7 != 0) {
                i5 = 0;
            }
            i4 = i6;
        }
    }

    public static int c(byte[] bArr, int i4, int i5, boolean[] zArr) {
        int i6 = i5 - i4;
        y0.a.g(i6 >= 0);
        if (i6 == 0) {
            return i5;
        }
        if (zArr[0]) {
            a(zArr);
            return i4 - 3;
        }
        if (i6 > 1 && zArr[1] && bArr[i4] == 1) {
            a(zArr);
            return i4 - 2;
        }
        if (i6 > 2 && zArr[2] && bArr[i4] == 0 && bArr[i4 + 1] == 1) {
            a(zArr);
            return i4 - 1;
        }
        int i7 = i5 - 1;
        int i8 = i4 + 2;
        while (i8 < i7) {
            byte b2 = bArr[i8];
            if ((b2 & 254) == 0) {
                int i9 = i8 - 2;
                if (bArr[i9] == 0 && bArr[i8 - 1] == 0 && b2 == 1) {
                    a(zArr);
                    return i9;
                }
                i8 -= 2;
            }
            i8 += 3;
        }
        zArr[0] = i6 <= 2 ? !(i6 != 2 ? !(zArr[1] && bArr[i7] == 1) : !(zArr[2] && bArr[i5 + (-2)] == 0 && bArr[i7] == 1)) : bArr[i5 + (-3)] == 0 && bArr[i5 + (-2)] == 0 && bArr[i7] == 1;
        zArr[1] = i6 <= 1 ? zArr[2] && bArr[i7] == 0 : bArr[i5 + (-2)] == 0 && bArr[i7] == 0;
        zArr[2] = bArr[i7] == 0;
        return i5;
    }

    private static int d(byte[] bArr, int i4, int i5) {
        while (i4 < i5 - 2) {
            if (bArr[i4] == 0 && bArr[i4 + 1] == 0 && bArr[i4 + 2] == 3) {
                return i4;
            }
            i4++;
        }
        return i5;
    }

    public static int e(byte[] bArr, int i4) {
        return (bArr[i4 + 3] & 126) >> 1;
    }

    public static int f(byte[] bArr, int i4) {
        return bArr[i4 + 3] & 31;
    }

    public static boolean g(String str, byte b2) {
        if ("video/avc".equals(str) && (b2 & 31) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b2 & 126) >> 1) == 39;
    }

    public static C0148a h(byte[] bArr, int i4, int i5) {
        return i(bArr, i4 + 2, i5);
    }

    public static C0148a i(byte[] bArr, int i4, int i5) {
        float f4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        z0.b bVar = new z0.b(bArr, i4, i5);
        bVar.l(4);
        int e4 = bVar.e(3);
        bVar.k();
        int e5 = bVar.e(2);
        boolean d3 = bVar.d();
        int e6 = bVar.e(5);
        int i11 = 0;
        for (int i12 = 0; i12 < 32; i12++) {
            if (bVar.d()) {
                i11 |= 1 << i12;
            }
        }
        int[] iArr = new int[6];
        for (int i13 = 0; i13 < 6; i13++) {
            iArr[i13] = bVar.e(8);
        }
        int e7 = bVar.e(8);
        int i14 = 0;
        for (int i15 = 0; i15 < e4; i15++) {
            if (bVar.d()) {
                i14 += 89;
            }
            if (bVar.d()) {
                i14 += 8;
            }
        }
        bVar.l(i14);
        if (e4 > 0) {
            bVar.l((8 - e4) * 2);
        }
        int h4 = bVar.h();
        int h5 = bVar.h();
        if (h5 == 3) {
            bVar.k();
        }
        int h6 = bVar.h();
        int h7 = bVar.h();
        if (bVar.d()) {
            int h8 = bVar.h();
            int h9 = bVar.h();
            int h10 = bVar.h();
            int h11 = bVar.h();
            h6 -= ((h5 == 1 || h5 == 2) ? 2 : 1) * (h8 + h9);
            h7 -= (h5 == 1 ? 2 : 1) * (h10 + h11);
        }
        int i16 = h7;
        int i17 = h6;
        int i18 = i16;
        int h12 = bVar.h();
        int h13 = bVar.h();
        int h14 = bVar.h();
        int i19 = -1;
        int i20 = -1;
        for (int i21 = bVar.d() ? 0 : e4; i21 <= e4; i21++) {
            bVar.h();
            i20 = Math.max(bVar.h(), i20);
            bVar.h();
        }
        bVar.h();
        bVar.h();
        bVar.h();
        bVar.h();
        bVar.h();
        bVar.h();
        if (bVar.d() && bVar.d()) {
            n(bVar);
        }
        bVar.l(2);
        if (bVar.d()) {
            bVar.l(8);
            bVar.h();
            bVar.h();
            bVar.k();
        }
        q(bVar);
        if (bVar.d()) {
            int h15 = bVar.h();
            for (int i22 = 0; i22 < h15; i22++) {
                bVar.l(h14 + 5);
            }
        }
        bVar.l(2);
        float f5 = 1.0f;
        if (bVar.d()) {
            if (bVar.d()) {
                int e8 = bVar.e(8);
                if (e8 == 255) {
                    int e9 = bVar.e(16);
                    int e10 = bVar.e(16);
                    if (e9 != 0 && e10 != 0) {
                        f5 = e9 / e10;
                    }
                } else {
                    float[] fArr = f14929b;
                    if (e8 < fArr.length) {
                        f5 = fArr[e8];
                    } else {
                        n.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + e8);
                    }
                }
            }
            if (bVar.d()) {
                bVar.k();
            }
            if (bVar.d()) {
                bVar.l(3);
                i10 = bVar.d() ? 1 : 2;
                if (bVar.d()) {
                    int e11 = bVar.e(8);
                    int e12 = bVar.e(8);
                    bVar.l(8);
                    i19 = h.j(e11);
                    i9 = h.k(e12);
                } else {
                    i9 = -1;
                }
            } else {
                i9 = -1;
                i10 = -1;
            }
            if (bVar.d()) {
                bVar.h();
                bVar.h();
            }
            bVar.k();
            if (bVar.d()) {
                i18 *= 2;
            }
            i8 = i9;
            i7 = i10;
            f4 = f5;
            i6 = i18;
        } else {
            f4 = 1.0f;
            i6 = i18;
            i7 = -1;
            i8 = -1;
        }
        return new C0148a(e5, d3, e6, i11, h5, h12, h13, iArr, e7, h4, i17, i6, f4, i20, i19, i7, i8);
    }

    public static b j(byte[] bArr, int i4, int i5) {
        return k(bArr, i4 + 1, i5);
    }

    public static b k(byte[] bArr, int i4, int i5) {
        z0.b bVar = new z0.b(bArr, i4, i5);
        int h4 = bVar.h();
        int h5 = bVar.h();
        bVar.k();
        return new b(h4, h5, bVar.d());
    }

    public static c l(byte[] bArr, int i4, int i5) {
        return m(bArr, i4 + 1, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static z0.a.c m(byte[] r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.a.m(byte[], int, int):z0.a$c");
    }

    private static void n(z0.b bVar) {
        for (int i4 = 0; i4 < 4; i4++) {
            int i5 = 0;
            while (i5 < 6) {
                int i6 = 1;
                if (bVar.d()) {
                    int min = Math.min(64, 1 << ((i4 << 1) + 4));
                    if (i4 > 1) {
                        bVar.g();
                    }
                    for (int i7 = 0; i7 < min; i7++) {
                        bVar.g();
                    }
                } else {
                    bVar.h();
                }
                if (i4 == 3) {
                    i6 = 3;
                }
                i5 += i6;
            }
        }
    }

    private static void o(z0.b bVar) {
        int h4 = bVar.h() + 1;
        bVar.l(8);
        for (int i4 = 0; i4 < h4; i4++) {
            bVar.h();
            bVar.h();
            bVar.k();
        }
        bVar.l(20);
    }

    private static void p(z0.b bVar, int i4) {
        int i5 = 8;
        int i6 = 8;
        for (int i7 = 0; i7 < i4; i7++) {
            if (i5 != 0) {
                i5 = ((bVar.g() + i6) + 256) % 256;
            }
            if (i5 != 0) {
                i6 = i5;
            }
        }
    }

    private static void q(z0.b bVar) {
        int h4 = bVar.h();
        int[] iArr = new int[0];
        int[] iArr2 = new int[0];
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < h4; i6++) {
            if (i6 == 0 || !bVar.d()) {
                int h5 = bVar.h();
                int h6 = bVar.h();
                int[] iArr3 = new int[h5];
                int i7 = 0;
                while (i7 < h5) {
                    iArr3[i7] = (i7 > 0 ? iArr3[i7 - 1] : 0) - (bVar.h() + 1);
                    bVar.k();
                    i7++;
                }
                int[] iArr4 = new int[h6];
                int i8 = 0;
                while (i8 < h6) {
                    iArr4[i8] = (i8 > 0 ? iArr4[i8 - 1] : 0) + bVar.h() + 1;
                    bVar.k();
                    i8++;
                }
                i4 = h5;
                iArr = iArr3;
                i5 = h6;
                iArr2 = iArr4;
            } else {
                int i9 = i4 + i5;
                int h7 = (1 - ((bVar.d() ? 1 : 0) * 2)) * (bVar.h() + 1);
                int i10 = i9 + 1;
                boolean[] zArr = new boolean[i10];
                for (int i11 = 0; i11 <= i9; i11++) {
                    if (bVar.d()) {
                        zArr[i11] = true;
                    } else {
                        zArr[i11] = bVar.d();
                    }
                }
                int[] iArr5 = new int[i10];
                int[] iArr6 = new int[i10];
                int i12 = 0;
                for (int i13 = i5 - 1; i13 >= 0; i13--) {
                    int i14 = iArr2[i13] + h7;
                    if (i14 < 0 && zArr[i4 + i13]) {
                        iArr5[i12] = i14;
                        i12++;
                    }
                }
                if (h7 < 0 && zArr[i9]) {
                    iArr5[i12] = h7;
                    i12++;
                }
                for (int i15 = 0; i15 < i4; i15++) {
                    int i16 = iArr[i15] + h7;
                    if (i16 < 0 && zArr[i15]) {
                        iArr5[i12] = i16;
                        i12++;
                    }
                }
                int[] copyOf = Arrays.copyOf(iArr5, i12);
                int i17 = 0;
                for (int i18 = i4 - 1; i18 >= 0; i18--) {
                    int i19 = iArr[i18] + h7;
                    if (i19 > 0 && zArr[i18]) {
                        iArr6[i17] = i19;
                        i17++;
                    }
                }
                if (h7 > 0 && zArr[i9]) {
                    iArr6[i17] = h7;
                    i17++;
                }
                for (int i20 = 0; i20 < i5; i20++) {
                    int i21 = iArr2[i20] + h7;
                    if (i21 > 0 && zArr[i4 + i20]) {
                        iArr6[i17] = i21;
                        i17++;
                    }
                }
                iArr2 = Arrays.copyOf(iArr6, i17);
                iArr = copyOf;
                i4 = i12;
                i5 = i17;
            }
        }
    }

    public static int r(byte[] bArr, int i4) {
        int i5;
        synchronized (f14930c) {
            int i6 = 0;
            int i7 = 0;
            while (i6 < i4) {
                try {
                    i6 = d(bArr, i6, i4);
                    if (i6 < i4) {
                        int[] iArr = f14931d;
                        if (iArr.length <= i7) {
                            f14931d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f14931d[i7] = i6;
                        i6 += 3;
                        i7++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i5 = i4 - i7;
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < i7; i10++) {
                int i11 = f14931d[i10] - i9;
                System.arraycopy(bArr, i9, bArr, i8, i11);
                int i12 = i8 + i11;
                int i13 = i12 + 1;
                bArr[i12] = 0;
                i8 = i12 + 2;
                bArr[i13] = 0;
                i9 += i11 + 3;
            }
            System.arraycopy(bArr, i9, bArr, i8, i5 - i8);
        }
        return i5;
    }
}
