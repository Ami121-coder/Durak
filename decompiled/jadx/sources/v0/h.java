package v0;

import java.util.Arrays;
import y0.n0;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: h, reason: collision with root package name */
    public static final h f13929h = new b().d(1).c(2).e(3).a();

    /* renamed from: i, reason: collision with root package name */
    public static final h f13930i = new b().d(1).c(1).e(2).a();

    /* renamed from: j, reason: collision with root package name */
    private static final String f13931j = n0.t0(0);

    /* renamed from: k, reason: collision with root package name */
    private static final String f13932k = n0.t0(1);

    /* renamed from: l, reason: collision with root package name */
    private static final String f13933l = n0.t0(2);

    /* renamed from: m, reason: collision with root package name */
    private static final String f13934m = n0.t0(3);

    /* renamed from: n, reason: collision with root package name */
    private static final String f13935n = n0.t0(4);

    /* renamed from: o, reason: collision with root package name */
    private static final String f13936o = n0.t0(5);
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13937b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13938c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f13939d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13940e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13941f;

    /* renamed from: g, reason: collision with root package name */
    private int f13942g;

    /* loaded from: classes.dex */
    public static final class b {
        private int a;

        /* renamed from: b, reason: collision with root package name */
        private int f13943b;

        /* renamed from: c, reason: collision with root package name */
        private int f13944c;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f13945d;

        /* renamed from: e, reason: collision with root package name */
        private int f13946e;

        /* renamed from: f, reason: collision with root package name */
        private int f13947f;

        public b() {
            this.a = -1;
            this.f13943b = -1;
            this.f13944c = -1;
            this.f13946e = -1;
            this.f13947f = -1;
        }

        private b(h hVar) {
            this.a = hVar.a;
            this.f13943b = hVar.f13937b;
            this.f13944c = hVar.f13938c;
            this.f13945d = hVar.f13939d;
            this.f13946e = hVar.f13940e;
            this.f13947f = hVar.f13941f;
        }

        public h a() {
            return new h(this.a, this.f13943b, this.f13944c, this.f13945d, this.f13946e, this.f13947f);
        }

        public b b(int i4) {
            this.f13947f = i4;
            return this;
        }

        public b c(int i4) {
            this.f13943b = i4;
            return this;
        }

        public b d(int i4) {
            this.a = i4;
            return this;
        }

        public b e(int i4) {
            this.f13944c = i4;
            return this;
        }

        public b f(byte[] bArr) {
            this.f13945d = bArr;
            return this;
        }

        public b g(int i4) {
            this.f13946e = i4;
            return this;
        }
    }

    private h(int i4, int i5, int i6, byte[] bArr, int i7, int i8) {
        this.a = i4;
        this.f13937b = i5;
        this.f13938c = i6;
        this.f13939d = bArr;
        this.f13940e = i7;
        this.f13941f = i8;
    }

    private static String b(int i4) {
        if (i4 == -1) {
            return "NA";
        }
        return i4 + "bit Chroma";
    }

    private static String c(int i4) {
        if (i4 == -1) {
            return "Unset color range";
        }
        if (i4 == 1) {
            return "Full range";
        }
        if (i4 == 2) {
            return "Limited range";
        }
        return "Undefined color range " + i4;
    }

    private static String d(int i4) {
        if (i4 == -1) {
            return "Unset color space";
        }
        if (i4 == 6) {
            return "BT2020";
        }
        if (i4 == 1) {
            return "BT709";
        }
        if (i4 == 2) {
            return "BT601";
        }
        return "Undefined color space " + i4;
    }

    private static String e(int i4) {
        if (i4 == -1) {
            return "Unset color transfer";
        }
        if (i4 == 10) {
            return "Gamma 2.2";
        }
        if (i4 == 1) {
            return "Linear";
        }
        if (i4 == 2) {
            return "sRGB";
        }
        if (i4 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i4 == 6) {
            return "ST2084 PQ";
        }
        if (i4 == 7) {
            return "HLG";
        }
        return "Undefined color transfer " + i4;
    }

    public static boolean h(h hVar) {
        int i4;
        int i5;
        int i6;
        int i7;
        if (hVar == null) {
            return true;
        }
        int i8 = hVar.a;
        return (i8 == -1 || i8 == 1 || i8 == 2) && ((i4 = hVar.f13937b) == -1 || i4 == 2) && (((i5 = hVar.f13938c) == -1 || i5 == 3) && hVar.f13939d == null && (((i6 = hVar.f13941f) == -1 || i6 == 8) && ((i7 = hVar.f13940e) == -1 || i7 == 8)));
    }

    public static int j(int i4) {
        if (i4 == 1) {
            return 1;
        }
        if (i4 != 9) {
            return (i4 == 4 || i4 == 5 || i4 == 6 || i4 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int k(int i4) {
        if (i4 == 1) {
            return 3;
        }
        if (i4 == 4) {
            return 10;
        }
        if (i4 == 13) {
            return 2;
        }
        if (i4 == 16) {
            return 6;
        }
        if (i4 != 18) {
            return (i4 == 6 || i4 == 7) ? 3 : -1;
        }
        return 7;
    }

    private static String l(int i4) {
        if (i4 == -1) {
            return "NA";
        }
        return i4 + "bit Luma";
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.a == hVar.a && this.f13937b == hVar.f13937b && this.f13938c == hVar.f13938c && Arrays.equals(this.f13939d, hVar.f13939d) && this.f13940e == hVar.f13940e && this.f13941f == hVar.f13941f;
    }

    public boolean f() {
        return (this.f13940e == -1 || this.f13941f == -1) ? false : true;
    }

    public boolean g() {
        return (this.a == -1 || this.f13937b == -1 || this.f13938c == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f13942g == 0) {
            this.f13942g = ((((((((((527 + this.a) * 31) + this.f13937b) * 31) + this.f13938c) * 31) + Arrays.hashCode(this.f13939d)) * 31) + this.f13940e) * 31) + this.f13941f;
        }
        return this.f13942g;
    }

    public boolean i() {
        return f() || g();
    }

    public String m() {
        String str;
        String F = g() ? n0.F("%s/%s/%s", new Object[]{d(this.a), c(this.f13937b), e(this.f13938c)}) : "NA/NA/NA";
        if (f()) {
            str = this.f13940e + "/" + this.f13941f;
        } else {
            str = "NA/NA";
        }
        return F + "/" + str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(d(this.a));
        sb.append(", ");
        sb.append(c(this.f13937b));
        sb.append(", ");
        sb.append(e(this.f13938c));
        sb.append(", ");
        sb.append(this.f13939d != null);
        sb.append(", ");
        sb.append(l(this.f13940e));
        sb.append(", ");
        sb.append(b(this.f13941f));
        sb.append(")");
        return sb.toString();
    }
}
