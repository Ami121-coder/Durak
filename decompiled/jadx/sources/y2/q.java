package y2;

import androidx.media3.common.a;
import java.util.Collections;
import v0.h;
import v1.s0;
import y0.b0;
import y0.e;
import y0.n0;
import y2.k0;
import z0.a;

/* loaded from: classes.dex */
public final class q implements m {
    private final f0 a;

    /* renamed from: b, reason: collision with root package name */
    private String f14823b;

    /* renamed from: c, reason: collision with root package name */
    private s0 f14824c;

    /* renamed from: d, reason: collision with root package name */
    private a f14825d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14826e;

    /* renamed from: l, reason: collision with root package name */
    private long f14833l;

    /* renamed from: f, reason: collision with root package name */
    private final boolean[] f14827f = new boolean[3];

    /* renamed from: g, reason: collision with root package name */
    private final w f14828g = new w(32, 128);

    /* renamed from: h, reason: collision with root package name */
    private final w f14829h = new w(33, 128);

    /* renamed from: i, reason: collision with root package name */
    private final w f14830i = new w(34, 128);

    /* renamed from: j, reason: collision with root package name */
    private final w f14831j = new w(39, 128);

    /* renamed from: k, reason: collision with root package name */
    private final w f14832k = new w(40, 128);

    /* renamed from: m, reason: collision with root package name */
    private long f14834m = -9223372036854775807L;

    /* renamed from: n, reason: collision with root package name */
    private final b0 f14835n = new b0();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        private final s0 a;

        /* renamed from: b, reason: collision with root package name */
        private long f14836b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f14837c;

        /* renamed from: d, reason: collision with root package name */
        private int f14838d;

        /* renamed from: e, reason: collision with root package name */
        private long f14839e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f14840f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f14841g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f14842h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f14843i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f14844j;

        /* renamed from: k, reason: collision with root package name */
        private long f14845k;

        /* renamed from: l, reason: collision with root package name */
        private long f14846l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f14847m;

        public a(s0 s0Var) {
            this.a = s0Var;
        }

        private static boolean c(int i4) {
            return (32 <= i4 && i4 <= 35) || i4 == 39;
        }

        private static boolean d(int i4) {
            return i4 < 32 || i4 == 40;
        }

        private void e(int i4) {
            long j2 = this.f14846l;
            if (j2 == -9223372036854775807L) {
                return;
            }
            boolean z4 = this.f14847m;
            this.a.a(j2, z4 ? 1 : 0, (int) (this.f14836b - this.f14845k), i4, null);
        }

        public void a(long j2) {
            this.f14847m = this.f14837c;
            e((int) (j2 - this.f14836b));
            this.f14845k = this.f14836b;
            this.f14836b = j2;
            e(0);
            this.f14843i = false;
        }

        public void b(long j2, int i4, boolean z4) {
            if (this.f14844j && this.f14841g) {
                this.f14847m = this.f14837c;
                this.f14844j = false;
            } else if (this.f14842h || this.f14841g) {
                if (z4 && this.f14843i) {
                    e(i4 + ((int) (j2 - this.f14836b)));
                }
                this.f14845k = this.f14836b;
                this.f14846l = this.f14839e;
                this.f14847m = this.f14837c;
                this.f14843i = true;
            }
        }

        public void f(byte[] bArr, int i4, int i5) {
            if (this.f14840f) {
                int i6 = this.f14838d;
                int i7 = (i4 + 2) - i6;
                if (i7 >= i5) {
                    this.f14838d = i6 + (i5 - i4);
                } else {
                    this.f14841g = (bArr[i7] & 128) != 0;
                    this.f14840f = false;
                }
            }
        }

        public void g() {
            this.f14840f = false;
            this.f14841g = false;
            this.f14842h = false;
            this.f14843i = false;
            this.f14844j = false;
        }

        public void h(long j2, int i4, int i5, long j4, boolean z4) {
            this.f14841g = false;
            this.f14842h = false;
            this.f14839e = j4;
            this.f14838d = 0;
            this.f14836b = j2;
            if (!d(i5)) {
                if (this.f14843i && !this.f14844j) {
                    if (z4) {
                        e(i4);
                    }
                    this.f14843i = false;
                }
                if (c(i5)) {
                    this.f14842h = !this.f14844j;
                    this.f14844j = true;
                }
            }
            boolean z5 = i5 >= 16 && i5 <= 21;
            this.f14837c = z5;
            this.f14840f = z5 || i5 <= 9;
        }
    }

    public q(f0 f0Var) {
        this.a = f0Var;
    }

    private void b() {
        y0.a.i(this.f14824c);
        n0.h(this.f14825d);
    }

    private void g(long j2, int i4, int i5, long j4) {
        this.f14825d.b(j2, i4, this.f14826e);
        if (!this.f14826e) {
            this.f14828g.b(i5);
            this.f14829h.b(i5);
            this.f14830i.b(i5);
            if (this.f14828g.c() && this.f14829h.c() && this.f14830i.c()) {
                this.f14824c.b(i(this.f14823b, this.f14828g, this.f14829h, this.f14830i));
                this.f14826e = true;
            }
        }
        if (this.f14831j.b(i5)) {
            w wVar = this.f14831j;
            this.f14835n.S(this.f14831j.f14913d, z0.a.r(wVar.f14913d, wVar.f14914e));
            this.f14835n.V(5);
            this.a.a(j4, this.f14835n);
        }
        if (this.f14832k.b(i5)) {
            w wVar2 = this.f14832k;
            this.f14835n.S(this.f14832k.f14913d, z0.a.r(wVar2.f14913d, wVar2.f14914e));
            this.f14835n.V(5);
            this.a.a(j4, this.f14835n);
        }
    }

    private void h(byte[] bArr, int i4, int i5) {
        this.f14825d.f(bArr, i4, i5);
        if (!this.f14826e) {
            this.f14828g.a(bArr, i4, i5);
            this.f14829h.a(bArr, i4, i5);
            this.f14830i.a(bArr, i4, i5);
        }
        this.f14831j.a(bArr, i4, i5);
        this.f14832k.a(bArr, i4, i5);
    }

    private static androidx.media3.common.a i(String str, w wVar, w wVar2, w wVar3) {
        int i4 = wVar.f14914e;
        byte[] bArr = new byte[wVar2.f14914e + i4 + wVar3.f14914e];
        System.arraycopy(wVar.f14913d, 0, bArr, 0, i4);
        System.arraycopy(wVar2.f14913d, 0, bArr, wVar.f14914e, wVar2.f14914e);
        System.arraycopy(wVar3.f14913d, 0, bArr, wVar.f14914e + wVar2.f14914e, wVar3.f14914e);
        a.C0148a h4 = z0.a.h(wVar2.f14913d, 3, wVar2.f14914e);
        return new a.b().a0(str).o0("video/hevc").O(e.c(h4.a, h4.f14932b, h4.f14933c, h4.f14934d, h4.f14938h, h4.f14939i)).v0(h4.f14941k).Y(h4.f14942l).P(new h.b().d(h4.f14945o).c(h4.f14946p).e(h4.f14947q).g(h4.f14936f + 8).b(h4.f14937g + 8).a()).k0(h4.f14943m).g0(h4.f14944n).b0(Collections.singletonList(bArr)).K();
    }

    private void j(long j2, int i4, int i5, long j4) {
        this.f14825d.h(j2, i4, i5, j4, this.f14826e);
        if (!this.f14826e) {
            this.f14828g.e(i5);
            this.f14829h.e(i5);
            this.f14830i.e(i5);
        }
        this.f14831j.e(i5);
        this.f14832k.e(i5);
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        b();
        while (b0Var.a() > 0) {
            int f4 = b0Var.f();
            int g4 = b0Var.g();
            byte[] e4 = b0Var.e();
            this.f14833l += b0Var.a();
            this.f14824c.e(b0Var, b0Var.a());
            while (f4 < g4) {
                int c2 = z0.a.c(e4, f4, g4, this.f14827f);
                if (c2 == g4) {
                    h(e4, f4, g4);
                    return;
                }
                int e5 = z0.a.e(e4, c2);
                int i4 = c2 - f4;
                if (i4 > 0) {
                    h(e4, f4, c2);
                }
                int i5 = g4 - c2;
                long j2 = this.f14833l - i5;
                g(j2, i5, i4 < 0 ? -i4 : 0, this.f14834m);
                j(j2, i5, e5, this.f14834m);
                f4 = c2 + 3;
            }
        }
    }

    @Override // y2.m
    public void c() {
        this.f14833l = 0L;
        this.f14834m = -9223372036854775807L;
        z0.a.a(this.f14827f);
        this.f14828g.d();
        this.f14829h.d();
        this.f14830i.d();
        this.f14831j.d();
        this.f14832k.d();
        a aVar = this.f14825d;
        if (aVar != null) {
            aVar.g();
        }
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14823b = dVar.b();
        s0 d3 = tVar.d(dVar.c(), 2);
        this.f14824c = d3;
        this.f14825d = new a(d3);
        this.a.b(tVar, dVar);
    }

    @Override // y2.m
    public void e(boolean z4) {
        b();
        if (z4) {
            this.f14825d.a(this.f14833l);
        }
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14834m = j2;
    }
}
