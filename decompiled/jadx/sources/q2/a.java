package q2;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.recyclerview.widget.RecyclerView;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.net.HttpStatus;
import g.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p2.k;
import p2.o;
import p2.p;
import x0.a;
import y0.b0;
import y0.n;

/* loaded from: classes.dex */
public final class a extends e {

    /* renamed from: i, reason: collision with root package name */
    private final int f13247i;

    /* renamed from: j, reason: collision with root package name */
    private final int f13248j;

    /* renamed from: k, reason: collision with root package name */
    private final int f13249k;

    /* renamed from: l, reason: collision with root package name */
    private final long f13250l;

    /* renamed from: o, reason: collision with root package name */
    private List f13253o;

    /* renamed from: p, reason: collision with root package name */
    private List f13254p;

    /* renamed from: q, reason: collision with root package name */
    private int f13255q;

    /* renamed from: r, reason: collision with root package name */
    private int f13256r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f13257s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f13258t;

    /* renamed from: u, reason: collision with root package name */
    private byte f13259u;

    /* renamed from: v, reason: collision with root package name */
    private byte f13260v;

    /* renamed from: x, reason: collision with root package name */
    private boolean f13262x;

    /* renamed from: y, reason: collision with root package name */
    private long f13263y;

    /* renamed from: z, reason: collision with root package name */
    private static final int[] f13245z = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] A = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final int[] B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, Input.Keys.COLON, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, Input.Keys.CAPS_LOCK, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    private static final int[] D = {174, 176, Input.Keys.F19, Input.Keys.F21, 8482, Input.Keys.NUMPAD_LEFT_PAREN, Input.Keys.NUMPAD_RIGHT_PAREN, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] E = {Input.Keys.F23, HttpStatus.SC_CREATED, 211, 218, 220, 252, 8216, Input.Keys.NUMPAD_EQUALS, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, Input.Keys.F22, Input.Keys.F24, 199, HttpStatus.SC_OK, HttpStatus.SC_ACCEPTED, HttpStatus.SC_NON_AUTHORITATIVE_INFORMATION, 235, HttpStatus.SC_PARTIAL_CONTENT, HttpStatus.SC_MULTI_STATUS, 239, 212, 217, 249, 219, 171, Input.Keys.F17};
    private static final int[] F = {195, 227, HttpStatus.SC_RESET_CONTENT, HttpStatus.SC_NO_CONTENT, 236, 210, 242, 213, 245, 123, j.N0, 92, 94, 95, 124, j.O0, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    private static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: h, reason: collision with root package name */
    private final b0 f13246h = new b0();

    /* renamed from: m, reason: collision with root package name */
    private final ArrayList f13251m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    private C0123a f13252n = new C0123a(0, 4);

    /* renamed from: w, reason: collision with root package name */
    private int f13261w = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q2.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0123a {
        private final List a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private final List f13264b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private final StringBuilder f13265c = new StringBuilder();

        /* renamed from: d, reason: collision with root package name */
        private int f13266d;

        /* renamed from: e, reason: collision with root package name */
        private int f13267e;

        /* renamed from: f, reason: collision with root package name */
        private int f13268f;

        /* renamed from: g, reason: collision with root package name */
        private int f13269g;

        /* renamed from: h, reason: collision with root package name */
        private int f13270h;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: q2.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0124a {
            public final int a;

            /* renamed from: b, reason: collision with root package name */
            public final boolean f13271b;

            /* renamed from: c, reason: collision with root package name */
            public int f13272c;

            public C0124a(int i4, boolean z4, int i5) {
                this.a = i4;
                this.f13271b = z4;
                this.f13272c = i5;
            }
        }

        public C0123a(int i4, int i5) {
            j(i4);
            this.f13270h = i5;
        }

        private SpannableString h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13265c);
            int length = spannableStringBuilder.length();
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = 0;
            int i9 = 0;
            boolean z4 = false;
            while (i8 < this.a.size()) {
                C0124a c0124a = (C0124a) this.a.get(i8);
                boolean z5 = c0124a.f13271b;
                int i10 = c0124a.a;
                if (i10 != 8) {
                    boolean z6 = i10 == 7;
                    if (i10 != 7) {
                        i7 = a.B[i10];
                    }
                    z4 = z6;
                }
                int i11 = c0124a.f13272c;
                i8++;
                if (i11 != (i8 < this.a.size() ? ((C0124a) this.a.get(i8)).f13272c : length)) {
                    if (i4 != -1 && !z5) {
                        q(spannableStringBuilder, i4, i11);
                        i4 = -1;
                    } else if (i4 == -1 && z5) {
                        i4 = i11;
                    }
                    if (i5 != -1 && !z4) {
                        o(spannableStringBuilder, i5, i11);
                        i5 = -1;
                    } else if (i5 == -1 && z4) {
                        i5 = i11;
                    }
                    if (i7 != i6) {
                        n(spannableStringBuilder, i9, i11, i6);
                        i6 = i7;
                        i9 = i11;
                    }
                }
            }
            if (i4 != -1 && i4 != length) {
                q(spannableStringBuilder, i4, length);
            }
            if (i5 != -1 && i5 != length) {
                o(spannableStringBuilder, i5, length);
            }
            if (i9 != length) {
                n(spannableStringBuilder, i9, length, i6);
            }
            return new SpannableString(spannableStringBuilder);
        }

        private static void n(SpannableStringBuilder spannableStringBuilder, int i4, int i5, int i6) {
            if (i6 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i6), i4, i5, 33);
        }

        private static void o(SpannableStringBuilder spannableStringBuilder, int i4, int i5) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i4, i5, 33);
        }

        private static void q(SpannableStringBuilder spannableStringBuilder, int i4, int i5) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i4, i5, 33);
        }

        public void e(char c2) {
            if (this.f13265c.length() < 32) {
                this.f13265c.append(c2);
            }
        }

        public void f() {
            int length = this.f13265c.length();
            if (length > 0) {
                this.f13265c.delete(length - 1, length);
                for (int size = this.a.size() - 1; size >= 0; size--) {
                    C0124a c0124a = (C0124a) this.a.get(size);
                    int i4 = c0124a.f13272c;
                    if (i4 != length) {
                        return;
                    }
                    c0124a.f13272c = i4 - 1;
                }
            }
        }

        public x0.a g(int i4) {
            float f4;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i5 = 0; i5 < this.f13264b.size(); i5++) {
                spannableStringBuilder.append((CharSequence) this.f13264b.get(i5));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i6 = this.f13267e + this.f13268f;
            int length = (32 - i6) - spannableStringBuilder.length();
            int i7 = i6 - length;
            if (i4 == Integer.MIN_VALUE) {
                i4 = (this.f13269g != 2 || (Math.abs(i7) >= 3 && length >= 0)) ? (this.f13269g != 2 || i7 <= 0) ? 0 : 2 : 1;
            }
            if (i4 != 1) {
                if (i4 == 2) {
                    i6 = 32 - length;
                }
                f4 = ((i6 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f4 = 0.5f;
            }
            int i8 = this.f13266d;
            if (i8 > 7) {
                i8 -= 17;
            } else if (this.f13269g == 1) {
                i8 -= this.f13270h - 1;
            }
            return new a.b().o(spannableStringBuilder).p(Layout.Alignment.ALIGN_NORMAL).h(i8, 1).k(f4).l(i4).a();
        }

        public boolean i() {
            return this.a.isEmpty() && this.f13264b.isEmpty() && this.f13265c.length() == 0;
        }

        public void j(int i4) {
            this.f13269g = i4;
            this.a.clear();
            this.f13264b.clear();
            this.f13265c.setLength(0);
            this.f13266d = 15;
            this.f13267e = 0;
            this.f13268f = 0;
        }

        public void k() {
            this.f13264b.add(h());
            this.f13265c.setLength(0);
            this.a.clear();
            int min = Math.min(this.f13270h, this.f13266d);
            while (this.f13264b.size() >= min) {
                this.f13264b.remove(0);
            }
        }

        public void l(int i4) {
            this.f13269g = i4;
        }

        public void m(int i4) {
            this.f13270h = i4;
        }

        public void p(int i4, boolean z4) {
            this.a.add(new C0124a(i4, z4, this.f13265c.length()));
        }
    }

    public a(String str, int i4, long j2) {
        if (j2 != -9223372036854775807L) {
            y0.a.a(j2 >= 16000);
            this.f13250l = j2 * 1000;
        } else {
            this.f13250l = -9223372036854775807L;
        }
        this.f13247i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i4 == 1) {
            this.f13249k = 0;
            this.f13248j = 0;
        } else if (i4 == 2) {
            this.f13249k = 1;
            this.f13248j = 0;
        } else if (i4 == 3) {
            this.f13249k = 0;
            this.f13248j = 1;
        } else if (i4 != 4) {
            n.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f13249k = 0;
            this.f13248j = 0;
        } else {
            this.f13249k = 1;
            this.f13248j = 1;
        }
        O(0);
        N();
        this.f13262x = true;
        this.f13263y = -9223372036854775807L;
    }

    private void A(byte b2, byte b5) {
        int i4 = f13245z[b2 & 7];
        if ((b5 & 32) != 0) {
            i4++;
        }
        if (i4 != this.f13252n.f13266d) {
            if (this.f13255q != 1 && !this.f13252n.i()) {
                C0123a c0123a = new C0123a(this.f13255q, this.f13256r);
                this.f13252n = c0123a;
                this.f13251m.add(c0123a);
            }
            this.f13252n.f13266d = i4;
        }
        boolean z4 = (b5 & 16) == 16;
        boolean z5 = (b5 & 1) == 1;
        int i5 = (b5 >> 1) & 7;
        this.f13252n.p(z4 ? 8 : i5, z5);
        if (z4) {
            this.f13252n.f13267e = A[i5];
        }
    }

    private static boolean B(byte b2) {
        return (b2 & 224) == 0;
    }

    private static boolean C(byte b2, byte b5) {
        return (b2 & 246) == 18 && (b5 & 224) == 32;
    }

    private static boolean D(byte b2, byte b5) {
        return (b2 & 247) == 17 && (b5 & 240) == 32;
    }

    private static boolean E(byte b2, byte b5) {
        return (b2 & 246) == 20 && (b5 & 240) == 32;
    }

    private static boolean F(byte b2, byte b5) {
        return (b2 & 240) == 16 && (b5 & 192) == 64;
    }

    private static boolean G(byte b2) {
        return (b2 & 240) == 16;
    }

    private boolean H(boolean z4, byte b2, byte b5) {
        if (!z4 || !G(b2)) {
            this.f13258t = false;
        } else {
            if (this.f13258t && this.f13259u == b2 && this.f13260v == b5) {
                this.f13258t = false;
                return true;
            }
            this.f13258t = true;
            this.f13259u = b2;
            this.f13260v = b5;
        }
        return false;
    }

    private static boolean I(byte b2) {
        return (b2 & 246) == 20;
    }

    private static boolean J(byte b2, byte b5) {
        return (b2 & 247) == 17 && (b5 & 240) == 48;
    }

    private static boolean K(byte b2, byte b5) {
        return (b2 & 247) == 23 && b5 >= 33 && b5 <= 35;
    }

    private static boolean L(byte b2) {
        return 1 <= b2 && b2 <= 15;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0018. Please report as an issue. */
    private void M(byte b2, byte b5) {
        if (L(b2)) {
            this.f13262x = false;
            return;
        }
        if (I(b2)) {
            if (b5 != 32 && b5 != 47) {
                switch (b5) {
                    default:
                        switch (b5) {
                            case 41:
                                break;
                            case 42:
                            case 43:
                                this.f13262x = false;
                                return;
                            default:
                                return;
                        }
                    case 37:
                    case 38:
                    case 39:
                        this.f13262x = true;
                }
            }
            this.f13262x = true;
        }
    }

    private void N() {
        this.f13252n.j(this.f13255q);
        this.f13251m.clear();
        this.f13251m.add(this.f13252n);
    }

    private void O(int i4) {
        int i5 = this.f13255q;
        if (i5 == i4) {
            return;
        }
        this.f13255q = i4;
        if (i4 == 3) {
            for (int i6 = 0; i6 < this.f13251m.size(); i6++) {
                ((C0123a) this.f13251m.get(i6)).l(i4);
            }
            return;
        }
        N();
        if (i5 == 3 || i4 == 1 || i4 == 0) {
            this.f13253o = Collections.emptyList();
        }
    }

    private void P(int i4) {
        this.f13256r = i4;
        this.f13252n.m(i4);
    }

    private boolean Q() {
        return (this.f13250l == -9223372036854775807L || this.f13263y == -9223372036854775807L || l() - this.f13263y < this.f13250l) ? false : true;
    }

    private boolean R(byte b2) {
        if (B(b2)) {
            this.f13261w = s(b2);
        }
        return this.f13261w == this.f13249k;
    }

    private static char r(byte b2) {
        return (char) C[(b2 & Byte.MAX_VALUE) - 32];
    }

    private static int s(byte b2) {
        return (b2 >> 3) & 1;
    }

    private List t() {
        int size = this.f13251m.size();
        ArrayList arrayList = new ArrayList(size);
        int i4 = 2;
        for (int i5 = 0; i5 < size; i5++) {
            x0.a g4 = ((C0123a) this.f13251m.get(i5)).g(RecyclerView.UNDEFINED_DURATION);
            arrayList.add(g4);
            if (g4 != null) {
                i4 = Math.min(i4, g4.f14435i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i6 = 0; i6 < size; i6++) {
            x0.a aVar = (x0.a) arrayList.get(i6);
            if (aVar != null) {
                if (aVar.f14435i != i4) {
                    aVar = (x0.a) y0.a.e(((C0123a) this.f13251m.get(i6)).g(i4));
                }
                arrayList2.add(aVar);
            }
        }
        return arrayList2;
    }

    private static char u(byte b2) {
        return (char) E[b2 & 31];
    }

    private static char v(byte b2) {
        return (char) F[b2 & 31];
    }

    private static char w(byte b2, byte b5) {
        return (b2 & 1) == 0 ? u(b5) : v(b5);
    }

    private static char x(byte b2) {
        return (char) D[b2 & 15];
    }

    private void y(byte b2) {
        this.f13252n.e(' ');
        this.f13252n.p((b2 >> 1) & 7, (b2 & 1) == 1);
    }

    private void z(byte b2) {
        if (b2 == 32) {
            O(2);
            return;
        }
        if (b2 == 41) {
            O(3);
            return;
        }
        switch (b2) {
            case 37:
                O(1);
                P(2);
                return;
            case 38:
                O(1);
                P(3);
                return;
            case 39:
                O(1);
                P(4);
                return;
            default:
                int i4 = this.f13255q;
                if (i4 == 0) {
                    return;
                }
                if (b2 == 33) {
                    this.f13252n.f();
                    return;
                }
                switch (b2) {
                    case 44:
                        this.f13253o = Collections.emptyList();
                        int i5 = this.f13255q;
                        if (i5 == 1 || i5 == 3) {
                            N();
                            return;
                        }
                        return;
                    case 45:
                        if (i4 != 1 || this.f13252n.i()) {
                            return;
                        }
                        this.f13252n.k();
                        return;
                    case 46:
                        N();
                        return;
                    case 47:
                        this.f13253o = t();
                        N();
                        return;
                    default:
                        return;
                }
        }
    }

    @Override // q2.e, p2.l
    public /* bridge */ /* synthetic */ void b(long j2) {
        super.b(j2);
    }

    @Override // q2.e, d1.g
    public void flush() {
        super.flush();
        this.f13253o = null;
        this.f13254p = null;
        O(0);
        P(4);
        N();
        this.f13257s = false;
        this.f13258t = false;
        this.f13259u = (byte) 0;
        this.f13260v = (byte) 0;
        this.f13261w = 0;
        this.f13262x = true;
        this.f13263y = -9223372036854775807L;
    }

    @Override // q2.e
    protected k g() {
        List list = this.f13253o;
        this.f13254p = list;
        return new f((List) y0.a.e(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0017 A[SYNTHETIC] */
    @Override // q2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void h(p2.o r10) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q2.a.h(p2.o):void");
    }

    @Override // q2.e
    /* renamed from: i */
    public /* bridge */ /* synthetic */ o e() {
        return super.e();
    }

    @Override // q2.e, d1.g
    /* renamed from: j */
    public p a() {
        p k4;
        p a = super.a();
        if (a != null) {
            return a;
        }
        if (!Q() || (k4 = k()) == null) {
            return null;
        }
        this.f13253o = Collections.emptyList();
        this.f13263y = -9223372036854775807L;
        k4.p(l(), g(), Long.MAX_VALUE);
        return k4;
    }

    @Override // q2.e
    protected boolean m() {
        return this.f13253o != this.f13254p;
    }

    @Override // q2.e
    /* renamed from: n */
    public /* bridge */ /* synthetic */ void c(o oVar) {
        super.c(oVar);
    }

    @Override // q2.e, d1.g
    public void release() {
    }
}
