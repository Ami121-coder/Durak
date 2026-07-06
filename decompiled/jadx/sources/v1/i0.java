package v1;

import com.badlogic.gdx.Input;

/* loaded from: classes.dex */
public abstract class i0 {
    private static final String[] a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: b, reason: collision with root package name */
    private static final int[] f14221b = {44100, 48000, 32000};

    /* renamed from: c, reason: collision with root package name */
    private static final int[] f14222c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f14223d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f14224e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f14225f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: g, reason: collision with root package name */
    private static final int[] f14226g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* loaded from: classes.dex */
    public static final class a {
        public int a;

        /* renamed from: b, reason: collision with root package name */
        public String f14227b;

        /* renamed from: c, reason: collision with root package name */
        public int f14228c;

        /* renamed from: d, reason: collision with root package name */
        public int f14229d;

        /* renamed from: e, reason: collision with root package name */
        public int f14230e;

        /* renamed from: f, reason: collision with root package name */
        public int f14231f;

        /* renamed from: g, reason: collision with root package name */
        public int f14232g;

        public a() {
        }

        public a(a aVar) {
            this.a = aVar.a;
            this.f14227b = aVar.f14227b;
            this.f14228c = aVar.f14228c;
            this.f14229d = aVar.f14229d;
            this.f14230e = aVar.f14230e;
            this.f14231f = aVar.f14231f;
            this.f14232g = aVar.f14232g;
        }

        public boolean a(int i4) {
            int i5;
            int i6;
            int i7;
            int i8;
            if (!i0.l(i4) || (i5 = (i4 >>> 19) & 3) == 1 || (i6 = (i4 >>> 17) & 3) == 0 || (i7 = (i4 >>> 12) & 15) == 0 || i7 == 15 || (i8 = (i4 >>> 10) & 3) == 3) {
                return false;
            }
            this.a = i5;
            this.f14227b = i0.a[3 - i6];
            int i9 = i0.f14221b[i8];
            this.f14229d = i9;
            if (i5 == 2) {
                this.f14229d = i9 / 2;
            } else if (i5 == 0) {
                this.f14229d = i9 / 4;
            }
            int i10 = (i4 >>> 9) & 1;
            this.f14232g = i0.k(i5, i6);
            if (i6 == 3) {
                int i11 = i5 == 3 ? i0.f14222c[i7 - 1] : i0.f14223d[i7 - 1];
                this.f14231f = i11;
                this.f14228c = (((i11 * 12) / this.f14229d) + i10) * 4;
            } else {
                int i12 = Input.Keys.NUMPAD_0;
                if (i5 == 3) {
                    int i13 = i6 == 2 ? i0.f14224e[i7 - 1] : i0.f14225f[i7 - 1];
                    this.f14231f = i13;
                    this.f14228c = ((i13 * Input.Keys.NUMPAD_0) / this.f14229d) + i10;
                } else {
                    int i14 = i0.f14226g[i7 - 1];
                    this.f14231f = i14;
                    if (i6 == 1) {
                        i12 = 72;
                    }
                    this.f14228c = ((i12 * i14) / this.f14229d) + i10;
                }
            }
            this.f14230e = ((i4 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static int j(int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (!l(i4) || (i5 = (i4 >>> 19) & 3) == 1 || (i6 = (i4 >>> 17) & 3) == 0 || (i7 = (i4 >>> 12) & 15) == 0 || i7 == 15 || (i8 = (i4 >>> 10) & 3) == 3) {
            return -1;
        }
        int i9 = f14221b[i8];
        if (i5 == 2) {
            i9 /= 2;
        } else if (i5 == 0) {
            i9 /= 4;
        }
        int i10 = (i4 >>> 9) & 1;
        if (i6 == 3) {
            return ((((i5 == 3 ? f14222c[i7 - 1] : f14223d[i7 - 1]) * 12) / i9) + i10) * 4;
        }
        int i11 = i5 == 3 ? i6 == 2 ? f14224e[i7 - 1] : f14225f[i7 - 1] : f14226g[i7 - 1];
        int i12 = Input.Keys.NUMPAD_0;
        if (i5 == 3) {
            return ((i11 * Input.Keys.NUMPAD_0) / i9) + i10;
        }
        if (i6 == 1) {
            i12 = 72;
        }
        return ((i12 * i11) / i9) + i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(int i4, int i5) {
        if (i5 == 1) {
            return i4 == 3 ? 1152 : 576;
        }
        if (i5 == 2) {
            return 1152;
        }
        if (i5 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(int i4) {
        return (i4 & (-2097152)) == -2097152;
    }

    public static int m(int i4) {
        int i5;
        int i6;
        if (!l(i4) || (i5 = (i4 >>> 19) & 3) == 1 || (i6 = (i4 >>> 17) & 3) == 0) {
            return -1;
        }
        int i7 = (i4 >>> 12) & 15;
        int i8 = (i4 >>> 10) & 3;
        if (i7 == 0 || i7 == 15 || i8 == 3) {
            return -1;
        }
        return k(i5, i6);
    }
}
