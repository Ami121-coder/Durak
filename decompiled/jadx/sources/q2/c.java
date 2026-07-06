package q2;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.badlogic.gdx.Input;
import g.j;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p2.k;
import p2.o;
import p2.p;
import x0.a;
import y0.a0;
import y0.b0;
import y0.n;

/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: h, reason: collision with root package name */
    private final b0 f13273h = new b0();

    /* renamed from: i, reason: collision with root package name */
    private final a0 f13274i = new a0();

    /* renamed from: j, reason: collision with root package name */
    private int f13275j = -1;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f13276k;

    /* renamed from: l, reason: collision with root package name */
    private final int f13277l;

    /* renamed from: m, reason: collision with root package name */
    private final b[] f13278m;

    /* renamed from: n, reason: collision with root package name */
    private b f13279n;

    /* renamed from: o, reason: collision with root package name */
    private List f13280o;

    /* renamed from: p, reason: collision with root package name */
    private List f13281p;

    /* renamed from: q, reason: collision with root package name */
    private C0125c f13282q;

    /* renamed from: r, reason: collision with root package name */
    private int f13283r;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: c, reason: collision with root package name */
        private static final Comparator f13284c = new q2.b();
        public final x0.a a;

        /* renamed from: b, reason: collision with root package name */
        public final int f13285b;

        public a(CharSequence charSequence, Layout.Alignment alignment, float f4, int i4, int i5, float f5, int i6, float f6, boolean z4, int i7, int i8) {
            a.b n4 = new a.b().o(charSequence).p(alignment).h(f4, i4).i(i5).k(f5).l(i6).n(f6);
            if (z4) {
                n4.s(i7);
            }
            this.a = n4.a();
            this.f13285b = i8;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int c(a aVar, a aVar2) {
            return Integer.compare(aVar2.f13285b, aVar.f13285b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        private static final int[] A;
        private static final boolean[] B;
        private static final int[] C;
        private static final int[] D;
        private static final int[] E;
        private static final int[] F;

        /* renamed from: v, reason: collision with root package name */
        public static final int f13286v = h(2, 2, 2, 0);

        /* renamed from: w, reason: collision with root package name */
        public static final int f13287w;

        /* renamed from: x, reason: collision with root package name */
        public static final int f13288x;

        /* renamed from: y, reason: collision with root package name */
        private static final int[] f13289y;

        /* renamed from: z, reason: collision with root package name */
        private static final int[] f13290z;
        private final List a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        private final SpannableStringBuilder f13291b = new SpannableStringBuilder();

        /* renamed from: c, reason: collision with root package name */
        private boolean f13292c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f13293d;

        /* renamed from: e, reason: collision with root package name */
        private int f13294e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f13295f;

        /* renamed from: g, reason: collision with root package name */
        private int f13296g;

        /* renamed from: h, reason: collision with root package name */
        private int f13297h;

        /* renamed from: i, reason: collision with root package name */
        private int f13298i;

        /* renamed from: j, reason: collision with root package name */
        private int f13299j;

        /* renamed from: k, reason: collision with root package name */
        private int f13300k;

        /* renamed from: l, reason: collision with root package name */
        private int f13301l;

        /* renamed from: m, reason: collision with root package name */
        private int f13302m;

        /* renamed from: n, reason: collision with root package name */
        private int f13303n;

        /* renamed from: o, reason: collision with root package name */
        private int f13304o;

        /* renamed from: p, reason: collision with root package name */
        private int f13305p;

        /* renamed from: q, reason: collision with root package name */
        private int f13306q;

        /* renamed from: r, reason: collision with root package name */
        private int f13307r;

        /* renamed from: s, reason: collision with root package name */
        private int f13308s;

        /* renamed from: t, reason: collision with root package name */
        private int f13309t;

        /* renamed from: u, reason: collision with root package name */
        private int f13310u;

        static {
            int h4 = h(0, 0, 0, 0);
            f13287w = h4;
            int h5 = h(0, 0, 0, 3);
            f13288x = h5;
            f13289y = new int[]{0, 0, 0, 0, 0, 2, 0};
            f13290z = new int[]{0, 0, 0, 0, 0, 0, 2};
            A = new int[]{3, 3, 3, 3, 3, 3, 1};
            B = new boolean[]{false, false, false, true, true, true, false};
            C = new int[]{h4, h5, h4, h4, h5, h4, h4};
            D = new int[]{0, 1, 2, 3, 4, 3, 4};
            E = new int[]{0, 0, 0, 0, 0, 3, 3};
            F = new int[]{h4, h4, h4, h4, h4, h5, h5};
        }

        public b() {
            l();
        }

        public static int g(int i4, int i5, int i6) {
            return h(i4, i5, i6, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0025  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int h(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                y0.a.c(r4, r0, r1)
                y0.a.c(r5, r0, r1)
                y0.a.c(r6, r0, r1)
                y0.a.c(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L1b
                if (r7 == r1) goto L1b
                r3 = 2
                if (r7 == r3) goto L1f
                r3 = 3
                if (r7 == r3) goto L1d
            L1b:
                r7 = r2
                goto L21
            L1d:
                r7 = r0
                goto L21
            L1f:
                r7 = 127(0x7f, float:1.78E-43)
            L21:
                if (r4 <= r1) goto L25
                r4 = r2
                goto L26
            L25:
                r4 = r0
            L26:
                if (r5 <= r1) goto L2a
                r5 = r2
                goto L2b
            L2a:
                r5 = r0
            L2b:
                if (r6 <= r1) goto L2e
                r0 = r2
            L2e:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: q2.c.b.h(int, int, int, int):int");
        }

        public void a(char c2) {
            if (c2 != '\n') {
                this.f13291b.append(c2);
                return;
            }
            this.a.add(d());
            this.f13291b.clear();
            if (this.f13304o != -1) {
                this.f13304o = 0;
            }
            if (this.f13305p != -1) {
                this.f13305p = 0;
            }
            if (this.f13306q != -1) {
                this.f13306q = 0;
            }
            if (this.f13308s != -1) {
                this.f13308s = 0;
            }
            while (true) {
                if (this.a.size() < this.f13299j && this.a.size() < 15) {
                    this.f13310u = this.a.size();
                    return;
                }
                this.a.remove(0);
            }
        }

        public void b() {
            int length = this.f13291b.length();
            if (length > 0) {
                this.f13291b.delete(length - 1, length);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public q2.c.a c() {
            /*
                Method dump skipped, instructions count: 194
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: q2.c.b.c():q2.c$a");
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f13291b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f13304o != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f13304o, length, 33);
                }
                if (this.f13305p != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f13305p, length, 33);
                }
                if (this.f13306q != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f13307r), this.f13306q, length, 33);
                }
                if (this.f13308s != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f13309t), this.f13308s, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.a.clear();
            this.f13291b.clear();
            this.f13304o = -1;
            this.f13305p = -1;
            this.f13306q = -1;
            this.f13308s = -1;
            this.f13310u = 0;
        }

        public void f(boolean z4, int i4, boolean z5, int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f13292c = true;
            this.f13293d = z4;
            this.f13294e = i4;
            this.f13295f = z5;
            this.f13296g = i5;
            this.f13297h = i6;
            this.f13298i = i8;
            int i11 = i7 + 1;
            if (this.f13299j != i11) {
                this.f13299j = i11;
                while (true) {
                    if (this.a.size() < this.f13299j && this.a.size() < 15) {
                        break;
                    } else {
                        this.a.remove(0);
                    }
                }
            }
            if (i9 != 0 && this.f13301l != i9) {
                this.f13301l = i9;
                int i12 = i9 - 1;
                q(C[i12], f13288x, B[i12], 0, f13290z[i12], A[i12], f13289y[i12]);
            }
            if (i10 == 0 || this.f13302m == i10) {
                return;
            }
            this.f13302m = i10;
            int i13 = i10 - 1;
            m(0, 1, 1, false, false, E[i13], D[i13]);
            n(f13286v, F[i13], f13287w);
        }

        public boolean i() {
            return this.f13292c;
        }

        public boolean j() {
            return !i() || (this.a.isEmpty() && this.f13291b.length() == 0);
        }

        public boolean k() {
            return this.f13293d;
        }

        public void l() {
            e();
            this.f13292c = false;
            this.f13293d = false;
            this.f13294e = 4;
            this.f13295f = false;
            this.f13296g = 0;
            this.f13297h = 0;
            this.f13298i = 0;
            this.f13299j = 15;
            this.f13300k = 0;
            this.f13301l = 0;
            this.f13302m = 0;
            int i4 = f13287w;
            this.f13303n = i4;
            this.f13307r = f13286v;
            this.f13309t = i4;
        }

        public void m(int i4, int i5, int i6, boolean z4, boolean z5, int i7, int i8) {
            if (this.f13304o != -1) {
                if (!z4) {
                    this.f13291b.setSpan(new StyleSpan(2), this.f13304o, this.f13291b.length(), 33);
                    this.f13304o = -1;
                }
            } else if (z4) {
                this.f13304o = this.f13291b.length();
            }
            if (this.f13305p == -1) {
                if (z5) {
                    this.f13305p = this.f13291b.length();
                }
            } else {
                if (z5) {
                    return;
                }
                this.f13291b.setSpan(new UnderlineSpan(), this.f13305p, this.f13291b.length(), 33);
                this.f13305p = -1;
            }
        }

        public void n(int i4, int i5, int i6) {
            if (this.f13306q != -1 && this.f13307r != i4) {
                this.f13291b.setSpan(new ForegroundColorSpan(this.f13307r), this.f13306q, this.f13291b.length(), 33);
            }
            if (i4 != f13286v) {
                this.f13306q = this.f13291b.length();
                this.f13307r = i4;
            }
            if (this.f13308s != -1 && this.f13309t != i5) {
                this.f13291b.setSpan(new BackgroundColorSpan(this.f13309t), this.f13308s, this.f13291b.length(), 33);
            }
            if (i5 != f13287w) {
                this.f13308s = this.f13291b.length();
                this.f13309t = i5;
            }
        }

        public void o(int i4, int i5) {
            if (this.f13310u != i4) {
                a('\n');
            }
            this.f13310u = i4;
        }

        public void p(boolean z4) {
            this.f13293d = z4;
        }

        public void q(int i4, int i5, boolean z4, int i6, int i7, int i8, int i9) {
            this.f13303n = i4;
            this.f13300k = i9;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q2.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0125c {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f13311b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f13312c;

        /* renamed from: d, reason: collision with root package name */
        int f13313d = 0;

        public C0125c(int i4, int i5) {
            this.a = i4;
            this.f13311b = i5;
            this.f13312c = new byte[(i5 * 2) - 1];
        }
    }

    public c(int i4, List list) {
        this.f13277l = i4 == -1 ? 1 : i4;
        this.f13276k = list != null && y0.e.f(list);
        this.f13278m = new b[8];
        for (int i5 = 0; i5 < 8; i5++) {
            this.f13278m[i5] = new b();
        }
        this.f13279n = this.f13278m[0];
    }

    private void A(int i4) {
        if (i4 == 160) {
            this.f13279n.a((char) 13252);
            return;
        }
        n.h("Cea708Decoder", "Invalid G3 character: " + i4);
        this.f13279n.a('_');
    }

    private void B() {
        this.f13279n.m(this.f13274i.h(4), this.f13274i.h(2), this.f13274i.h(2), this.f13274i.g(), this.f13274i.g(), this.f13274i.h(3), this.f13274i.h(3));
    }

    private void C() {
        int h4 = b.h(this.f13274i.h(2), this.f13274i.h(2), this.f13274i.h(2), this.f13274i.h(2));
        int h5 = b.h(this.f13274i.h(2), this.f13274i.h(2), this.f13274i.h(2), this.f13274i.h(2));
        this.f13274i.r(2);
        this.f13279n.n(h4, h5, b.g(this.f13274i.h(2), this.f13274i.h(2), this.f13274i.h(2)));
    }

    private void D() {
        this.f13274i.r(4);
        int h4 = this.f13274i.h(4);
        this.f13274i.r(2);
        this.f13279n.o(h4, this.f13274i.h(6));
    }

    private void E() {
        int h4 = b.h(this.f13274i.h(2), this.f13274i.h(2), this.f13274i.h(2), this.f13274i.h(2));
        int h5 = this.f13274i.h(2);
        int g4 = b.g(this.f13274i.h(2), this.f13274i.h(2), this.f13274i.h(2));
        if (this.f13274i.g()) {
            h5 |= 4;
        }
        boolean g5 = this.f13274i.g();
        int h6 = this.f13274i.h(2);
        int h7 = this.f13274i.h(2);
        int h8 = this.f13274i.h(2);
        this.f13274i.r(8);
        this.f13279n.q(h4, g4, g5, h5, h6, h7, h8);
    }

    private void F() {
        C0125c c0125c = this.f13282q;
        if (c0125c.f13313d != (c0125c.f13311b * 2) - 1) {
            n.b("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f13282q.f13311b * 2) - 1) + ", but current index is " + this.f13282q.f13313d + " (sequence number " + this.f13282q.a + ");");
        }
        a0 a0Var = this.f13274i;
        C0125c c0125c2 = this.f13282q;
        a0Var.o(c0125c2.f13312c, c0125c2.f13313d);
        boolean z4 = false;
        while (true) {
            if (this.f13274i.b() <= 0) {
                break;
            }
            int h4 = this.f13274i.h(3);
            int h5 = this.f13274i.h(5);
            if (h4 == 7) {
                this.f13274i.r(2);
                h4 = this.f13274i.h(6);
                if (h4 < 7) {
                    n.h("Cea708Decoder", "Invalid extended service number: " + h4);
                }
            }
            if (h5 == 0) {
                if (h4 != 0) {
                    n.h("Cea708Decoder", "serviceNumber is non-zero (" + h4 + ") when blockSize is 0");
                }
            } else if (h4 != this.f13277l) {
                this.f13274i.s(h5);
            } else {
                int e4 = this.f13274i.e() + (h5 * 8);
                while (this.f13274i.e() < e4) {
                    int h6 = this.f13274i.h(8);
                    if (h6 == 16) {
                        int h7 = this.f13274i.h(8);
                        if (h7 <= 31) {
                            u(h7);
                        } else {
                            if (h7 <= 127) {
                                z(h7);
                            } else if (h7 <= 159) {
                                v(h7);
                            } else if (h7 <= 255) {
                                A(h7);
                            } else {
                                n.h("Cea708Decoder", "Invalid extended command: " + h7);
                            }
                            z4 = true;
                        }
                    } else if (h6 <= 31) {
                        s(h6);
                    } else {
                        if (h6 <= 127) {
                            x(h6);
                        } else if (h6 <= 159) {
                            t(h6);
                        } else if (h6 <= 255) {
                            y(h6);
                        } else {
                            n.h("Cea708Decoder", "Invalid base command: " + h6);
                        }
                        z4 = true;
                    }
                }
            }
        }
        if (z4) {
            this.f13280o = r();
        }
    }

    private void G() {
        for (int i4 = 0; i4 < 8; i4++) {
            this.f13278m[i4].l();
        }
    }

    private void q() {
        if (this.f13282q == null) {
            return;
        }
        F();
        this.f13282q = null;
    }

    private List r() {
        a c2;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < 8; i4++) {
            if (!this.f13278m[i4].j() && this.f13278m[i4].k() && (c2 = this.f13278m[i4].c()) != null) {
                arrayList.add(c2);
            }
        }
        Collections.sort(arrayList, a.f13284c);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            arrayList2.add(((a) arrayList.get(i5)).a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    private void s(int i4) {
        if (i4 != 0) {
            if (i4 == 3) {
                this.f13280o = r();
                return;
            }
            if (i4 == 8) {
                this.f13279n.b();
                return;
            }
            switch (i4) {
                case 12:
                    G();
                    return;
                case 13:
                    this.f13279n.a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i4 >= 17 && i4 <= 23) {
                        n.h("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i4);
                        this.f13274i.r(8);
                        return;
                    }
                    if (i4 < 24 || i4 > 31) {
                        n.h("Cea708Decoder", "Invalid C0 command: " + i4);
                        return;
                    }
                    n.h("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i4);
                    this.f13274i.r(16);
                    return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0005. Please report as an issue. */
    private void t(int i4) {
        int i5 = 1;
        switch (i4) {
            case 128:
            case Input.Keys.CONTROL_LEFT /* 129 */:
            case Input.Keys.CONTROL_RIGHT /* 130 */:
            case Input.Keys.F1 /* 131 */:
            case Input.Keys.F2 /* 132 */:
            case Input.Keys.F3 /* 133 */:
            case Input.Keys.F4 /* 134 */:
            case Input.Keys.F5 /* 135 */:
                int i6 = i4 - 128;
                if (this.f13283r != i6) {
                    this.f13283r = i6;
                    this.f13279n = this.f13278m[i6];
                    return;
                }
                return;
            case Input.Keys.F6 /* 136 */:
                while (i5 <= 8) {
                    if (this.f13274i.g()) {
                        this.f13278m[8 - i5].e();
                    }
                    i5++;
                }
                return;
            case Input.Keys.F7 /* 137 */:
                for (int i7 = 1; i7 <= 8; i7++) {
                    if (this.f13274i.g()) {
                        this.f13278m[8 - i7].p(true);
                    }
                }
                return;
            case Input.Keys.F8 /* 138 */:
                while (i5 <= 8) {
                    if (this.f13274i.g()) {
                        this.f13278m[8 - i5].p(false);
                    }
                    i5++;
                }
                return;
            case Input.Keys.F9 /* 139 */:
                for (int i8 = 1; i8 <= 8; i8++) {
                    if (this.f13274i.g()) {
                        this.f13278m[8 - i8].p(!r0.k());
                    }
                }
                return;
            case Input.Keys.F10 /* 140 */:
                while (i5 <= 8) {
                    if (this.f13274i.g()) {
                        this.f13278m[8 - i5].l();
                    }
                    i5++;
                }
                return;
            case Input.Keys.F11 /* 141 */:
                this.f13274i.r(8);
                return;
            case Input.Keys.F12 /* 142 */:
                return;
            case Input.Keys.NUM_LOCK /* 143 */:
                G();
                return;
            case Input.Keys.NUMPAD_0 /* 144 */:
                if (this.f13279n.i()) {
                    B();
                    return;
                } else {
                    this.f13274i.r(16);
                    return;
                }
            case Input.Keys.NUMPAD_1 /* 145 */:
                if (this.f13279n.i()) {
                    C();
                    return;
                } else {
                    this.f13274i.r(24);
                    return;
                }
            case Input.Keys.NUMPAD_2 /* 146 */:
                if (this.f13279n.i()) {
                    D();
                    return;
                } else {
                    this.f13274i.r(16);
                    return;
                }
            case Input.Keys.NUMPAD_3 /* 147 */:
            case Input.Keys.NUMPAD_4 /* 148 */:
            case Input.Keys.NUMPAD_5 /* 149 */:
            case Input.Keys.NUMPAD_6 /* 150 */:
            default:
                n.h("Cea708Decoder", "Invalid C1 command: " + i4);
                return;
            case Input.Keys.NUMPAD_7 /* 151 */:
                if (this.f13279n.i()) {
                    E();
                    return;
                } else {
                    this.f13274i.r(32);
                    return;
                }
            case Input.Keys.NUMPAD_8 /* 152 */:
            case Input.Keys.NUMPAD_9 /* 153 */:
            case Input.Keys.NUMPAD_DIVIDE /* 154 */:
            case Input.Keys.NUMPAD_MULTIPLY /* 155 */:
            case Input.Keys.NUMPAD_SUBTRACT /* 156 */:
            case Input.Keys.NUMPAD_ADD /* 157 */:
            case Input.Keys.NUMPAD_DOT /* 158 */:
            case Input.Keys.NUMPAD_COMMA /* 159 */:
                int i9 = i4 - 152;
                w(i9);
                if (this.f13283r != i9) {
                    this.f13283r = i9;
                    this.f13279n = this.f13278m[i9];
                    return;
                }
                return;
        }
    }

    private void u(int i4) {
        if (i4 <= 7) {
            return;
        }
        if (i4 <= 15) {
            this.f13274i.r(8);
        } else if (i4 <= 23) {
            this.f13274i.r(16);
        } else if (i4 <= 31) {
            this.f13274i.r(24);
        }
    }

    private void v(int i4) {
        if (i4 <= 135) {
            this.f13274i.r(32);
            return;
        }
        if (i4 <= 143) {
            this.f13274i.r(40);
        } else if (i4 <= 159) {
            this.f13274i.r(2);
            this.f13274i.r(this.f13274i.h(6) * 8);
        }
    }

    private void w(int i4) {
        b bVar = this.f13278m[i4];
        this.f13274i.r(2);
        boolean g4 = this.f13274i.g();
        this.f13274i.r(2);
        int h4 = this.f13274i.h(3);
        boolean g5 = this.f13274i.g();
        int h5 = this.f13274i.h(7);
        int h6 = this.f13274i.h(8);
        int h7 = this.f13274i.h(4);
        int h8 = this.f13274i.h(4);
        this.f13274i.r(2);
        this.f13274i.r(6);
        this.f13274i.r(2);
        bVar.f(g4, h4, g5, h5, h6, h8, h7, this.f13274i.h(3), this.f13274i.h(3));
    }

    private void x(int i4) {
        if (i4 == 127) {
            this.f13279n.a((char) 9835);
        } else {
            this.f13279n.a((char) (i4 & 255));
        }
    }

    private void y(int i4) {
        this.f13279n.a((char) (i4 & 255));
    }

    private void z(int i4) {
        if (i4 == 32) {
            this.f13279n.a(' ');
            return;
        }
        if (i4 == 33) {
            this.f13279n.a((char) 160);
            return;
        }
        if (i4 == 37) {
            this.f13279n.a((char) 8230);
            return;
        }
        if (i4 == 42) {
            this.f13279n.a((char) 352);
            return;
        }
        if (i4 == 44) {
            this.f13279n.a((char) 338);
            return;
        }
        if (i4 == 63) {
            this.f13279n.a((char) 376);
            return;
        }
        if (i4 == 57) {
            this.f13279n.a((char) 8482);
            return;
        }
        if (i4 == 58) {
            this.f13279n.a((char) 353);
            return;
        }
        if (i4 == 60) {
            this.f13279n.a((char) 339);
            return;
        }
        if (i4 == 61) {
            this.f13279n.a((char) 8480);
            return;
        }
        switch (i4) {
            case 48:
                this.f13279n.a((char) 9608);
                return;
            case 49:
                this.f13279n.a((char) 8216);
                return;
            case 50:
                this.f13279n.a((char) 8217);
                return;
            case 51:
                this.f13279n.a((char) 8220);
                return;
            case 52:
                this.f13279n.a((char) 8221);
                return;
            case 53:
                this.f13279n.a((char) 8226);
                return;
            default:
                switch (i4) {
                    case 118:
                        this.f13279n.a((char) 8539);
                        return;
                    case 119:
                        this.f13279n.a((char) 8540);
                        return;
                    case 120:
                        this.f13279n.a((char) 8541);
                        return;
                    case 121:
                        this.f13279n.a((char) 8542);
                        return;
                    case 122:
                        this.f13279n.a((char) 9474);
                        return;
                    case 123:
                        this.f13279n.a((char) 9488);
                        return;
                    case 124:
                        this.f13279n.a((char) 9492);
                        return;
                    case j.N0 /* 125 */:
                        this.f13279n.a((char) 9472);
                        return;
                    case j.O0 /* 126 */:
                        this.f13279n.a((char) 9496);
                        return;
                    case 127:
                        this.f13279n.a((char) 9484);
                        return;
                    default:
                        n.h("Cea708Decoder", "Invalid G2 character: " + i4);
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
        this.f13280o = null;
        this.f13281p = null;
        this.f13283r = 0;
        this.f13279n = this.f13278m[0];
        G();
        this.f13282q = null;
    }

    @Override // q2.e
    protected k g() {
        List list = this.f13280o;
        this.f13281p = list;
        return new f((List) y0.a.e(list));
    }

    @Override // q2.e
    protected void h(o oVar) {
        ByteBuffer byteBuffer = (ByteBuffer) y0.a.e(oVar.f6053e);
        this.f13273h.S(byteBuffer.array(), byteBuffer.limit());
        while (this.f13273h.a() >= 3) {
            int H = this.f13273h.H();
            int i4 = H & 3;
            boolean z4 = (H & 4) == 4;
            byte H2 = (byte) this.f13273h.H();
            byte H3 = (byte) this.f13273h.H();
            if (i4 == 2 || i4 == 3) {
                if (z4) {
                    if (i4 == 3) {
                        q();
                        int i5 = (H2 & 192) >> 6;
                        int i6 = this.f13275j;
                        if (i6 != -1 && i5 != (i6 + 1) % 4) {
                            G();
                            n.h("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f13275j + " current=" + i5);
                        }
                        this.f13275j = i5;
                        int i7 = H2 & 63;
                        if (i7 == 0) {
                            i7 = 64;
                        }
                        C0125c c0125c = new C0125c(i5, i7);
                        this.f13282q = c0125c;
                        byte[] bArr = c0125c.f13312c;
                        int i8 = c0125c.f13313d;
                        c0125c.f13313d = i8 + 1;
                        bArr[i8] = H3;
                    } else {
                        y0.a.a(i4 == 2);
                        C0125c c0125c2 = this.f13282q;
                        if (c0125c2 == null) {
                            n.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c0125c2.f13312c;
                            int i9 = c0125c2.f13313d;
                            int i10 = i9 + 1;
                            c0125c2.f13313d = i10;
                            bArr2[i9] = H2;
                            c0125c2.f13313d = i9 + 2;
                            bArr2[i10] = H3;
                        }
                    }
                    C0125c c0125c3 = this.f13282q;
                    if (c0125c3.f13313d == (c0125c3.f13311b * 2) - 1) {
                        q();
                    }
                }
            }
        }
    }

    @Override // q2.e
    /* renamed from: i */
    public /* bridge */ /* synthetic */ o e() {
        return super.e();
    }

    @Override // q2.e
    /* renamed from: j */
    public /* bridge */ /* synthetic */ p a() {
        return super.a();
    }

    @Override // q2.e
    protected boolean m() {
        return this.f13280o != this.f13281p;
    }

    @Override // q2.e
    /* renamed from: n */
    public /* bridge */ /* synthetic */ void c(o oVar) {
        super.c(oVar);
    }

    @Override // q2.e, d1.g
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
