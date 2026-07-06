package y2;

import android.util.SparseArray;
import androidx.media3.common.a;
import java.util.ArrayList;
import java.util.Arrays;
import v0.h;
import v1.s0;
import y0.b0;
import y0.e;
import y0.n0;
import y2.k0;
import z0.a;

/* loaded from: classes.dex */
public final class p implements m {
    private final f0 a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f14776b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f14777c;

    /* renamed from: g, reason: collision with root package name */
    private long f14781g;

    /* renamed from: i, reason: collision with root package name */
    private String f14783i;

    /* renamed from: j, reason: collision with root package name */
    private s0 f14784j;

    /* renamed from: k, reason: collision with root package name */
    private b f14785k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f14786l;

    /* renamed from: n, reason: collision with root package name */
    private boolean f14788n;

    /* renamed from: h, reason: collision with root package name */
    private final boolean[] f14782h = new boolean[3];

    /* renamed from: d, reason: collision with root package name */
    private final w f14778d = new w(7, 128);

    /* renamed from: e, reason: collision with root package name */
    private final w f14779e = new w(8, 128);

    /* renamed from: f, reason: collision with root package name */
    private final w f14780f = new w(6, 128);

    /* renamed from: m, reason: collision with root package name */
    private long f14787m = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    private final b0 f14789o = new b0();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        private final s0 a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f14790b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f14791c;

        /* renamed from: d, reason: collision with root package name */
        private final SparseArray f14792d = new SparseArray();

        /* renamed from: e, reason: collision with root package name */
        private final SparseArray f14793e = new SparseArray();

        /* renamed from: f, reason: collision with root package name */
        private final z0.b f14794f;

        /* renamed from: g, reason: collision with root package name */
        private byte[] f14795g;

        /* renamed from: h, reason: collision with root package name */
        private int f14796h;

        /* renamed from: i, reason: collision with root package name */
        private int f14797i;

        /* renamed from: j, reason: collision with root package name */
        private long f14798j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f14799k;

        /* renamed from: l, reason: collision with root package name */
        private long f14800l;

        /* renamed from: m, reason: collision with root package name */
        private a f14801m;

        /* renamed from: n, reason: collision with root package name */
        private a f14802n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f14803o;

        /* renamed from: p, reason: collision with root package name */
        private long f14804p;

        /* renamed from: q, reason: collision with root package name */
        private long f14805q;

        /* renamed from: r, reason: collision with root package name */
        private boolean f14806r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f14807s;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static final class a {
            private boolean a;

            /* renamed from: b, reason: collision with root package name */
            private boolean f14808b;

            /* renamed from: c, reason: collision with root package name */
            private a.c f14809c;

            /* renamed from: d, reason: collision with root package name */
            private int f14810d;

            /* renamed from: e, reason: collision with root package name */
            private int f14811e;

            /* renamed from: f, reason: collision with root package name */
            private int f14812f;

            /* renamed from: g, reason: collision with root package name */
            private int f14813g;

            /* renamed from: h, reason: collision with root package name */
            private boolean f14814h;

            /* renamed from: i, reason: collision with root package name */
            private boolean f14815i;

            /* renamed from: j, reason: collision with root package name */
            private boolean f14816j;

            /* renamed from: k, reason: collision with root package name */
            private boolean f14817k;

            /* renamed from: l, reason: collision with root package name */
            private int f14818l;

            /* renamed from: m, reason: collision with root package name */
            private int f14819m;

            /* renamed from: n, reason: collision with root package name */
            private int f14820n;

            /* renamed from: o, reason: collision with root package name */
            private int f14821o;

            /* renamed from: p, reason: collision with root package name */
            private int f14822p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i4;
                int i5;
                int i6;
                boolean z4;
                if (!this.a) {
                    return false;
                }
                if (!aVar.a) {
                    return true;
                }
                a.c cVar = (a.c) y0.a.i(this.f14809c);
                a.c cVar2 = (a.c) y0.a.i(aVar.f14809c);
                return (this.f14812f == aVar.f14812f && this.f14813g == aVar.f14813g && this.f14814h == aVar.f14814h && (!this.f14815i || !aVar.f14815i || this.f14816j == aVar.f14816j) && (((i4 = this.f14810d) == (i5 = aVar.f14810d) || (i4 != 0 && i5 != 0)) && (((i6 = cVar.f14962n) != 0 || cVar2.f14962n != 0 || (this.f14819m == aVar.f14819m && this.f14820n == aVar.f14820n)) && ((i6 != 1 || cVar2.f14962n != 1 || (this.f14821o == aVar.f14821o && this.f14822p == aVar.f14822p)) && (z4 = this.f14817k) == aVar.f14817k && (!z4 || this.f14818l == aVar.f14818l))))) ? false : true;
            }

            public void b() {
                this.f14808b = false;
                this.a = false;
            }

            public boolean d() {
                int i4;
                return this.f14808b && ((i4 = this.f14811e) == 7 || i4 == 2);
            }

            public void e(a.c cVar, int i4, int i5, int i6, int i7, boolean z4, boolean z5, boolean z6, boolean z7, int i8, int i9, int i10, int i11, int i12) {
                this.f14809c = cVar;
                this.f14810d = i4;
                this.f14811e = i5;
                this.f14812f = i6;
                this.f14813g = i7;
                this.f14814h = z4;
                this.f14815i = z5;
                this.f14816j = z6;
                this.f14817k = z7;
                this.f14818l = i8;
                this.f14819m = i9;
                this.f14820n = i10;
                this.f14821o = i11;
                this.f14822p = i12;
                this.a = true;
                this.f14808b = true;
            }

            public void f(int i4) {
                this.f14811e = i4;
                this.f14808b = true;
            }
        }

        public b(s0 s0Var, boolean z4, boolean z5) {
            this.a = s0Var;
            this.f14790b = z4;
            this.f14791c = z5;
            this.f14801m = new a();
            this.f14802n = new a();
            byte[] bArr = new byte[128];
            this.f14795g = bArr;
            this.f14794f = new z0.b(bArr, 0, 0);
            h();
        }

        private void e(int i4) {
            long j2 = this.f14805q;
            if (j2 == -9223372036854775807L) {
                return;
            }
            boolean z4 = this.f14806r;
            this.a.a(j2, z4 ? 1 : 0, (int) (this.f14798j - this.f14804p), i4, null);
        }

        private void i() {
            boolean d3 = this.f14790b ? this.f14802n.d() : this.f14807s;
            boolean z4 = this.f14806r;
            int i4 = this.f14797i;
            boolean z5 = true;
            if (i4 != 5 && (!d3 || i4 != 1)) {
                z5 = false;
            }
            this.f14806r = z4 | z5;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0107  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0157  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(byte[] r24, int r25, int r26) {
            /*
                Method dump skipped, instructions count: 416
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: y2.p.b.a(byte[], int, int):void");
        }

        public void b(long j2) {
            i();
            this.f14798j = j2;
            e(0);
            this.f14803o = false;
        }

        public boolean c(long j2, int i4, boolean z4) {
            if (this.f14797i == 9 || (this.f14791c && this.f14802n.c(this.f14801m))) {
                if (z4 && this.f14803o) {
                    e(i4 + ((int) (j2 - this.f14798j)));
                }
                this.f14804p = this.f14798j;
                this.f14805q = this.f14800l;
                this.f14806r = false;
                this.f14803o = true;
            }
            i();
            return this.f14806r;
        }

        public boolean d() {
            return this.f14791c;
        }

        public void f(a.b bVar) {
            this.f14793e.append(bVar.a, bVar);
        }

        public void g(a.c cVar) {
            this.f14792d.append(cVar.f14952d, cVar);
        }

        public void h() {
            this.f14799k = false;
            this.f14803o = false;
            this.f14802n.b();
        }

        public void j(long j2, int i4, long j4, boolean z4) {
            this.f14797i = i4;
            this.f14800l = j4;
            this.f14798j = j2;
            this.f14807s = z4;
            if (!this.f14790b || i4 != 1) {
                if (!this.f14791c) {
                    return;
                }
                if (i4 != 5 && i4 != 1 && i4 != 2) {
                    return;
                }
            }
            a aVar = this.f14801m;
            this.f14801m = this.f14802n;
            this.f14802n = aVar;
            aVar.b();
            this.f14796h = 0;
            this.f14799k = true;
        }
    }

    public p(f0 f0Var, boolean z4, boolean z5) {
        this.a = f0Var;
        this.f14776b = z4;
        this.f14777c = z5;
    }

    private void b() {
        y0.a.i(this.f14784j);
        n0.h(this.f14785k);
    }

    private void g(long j2, int i4, int i5, long j4) {
        if (!this.f14786l || this.f14785k.d()) {
            this.f14778d.b(i5);
            this.f14779e.b(i5);
            if (this.f14786l) {
                if (this.f14778d.c()) {
                    w wVar = this.f14778d;
                    this.f14785k.g(z0.a.l(wVar.f14913d, 3, wVar.f14914e));
                    this.f14778d.d();
                } else if (this.f14779e.c()) {
                    w wVar2 = this.f14779e;
                    this.f14785k.f(z0.a.j(wVar2.f14913d, 3, wVar2.f14914e));
                    this.f14779e.d();
                }
            } else if (this.f14778d.c() && this.f14779e.c()) {
                ArrayList arrayList = new ArrayList();
                w wVar3 = this.f14778d;
                arrayList.add(Arrays.copyOf(wVar3.f14913d, wVar3.f14914e));
                w wVar4 = this.f14779e;
                arrayList.add(Arrays.copyOf(wVar4.f14913d, wVar4.f14914e));
                w wVar5 = this.f14778d;
                a.c l4 = z0.a.l(wVar5.f14913d, 3, wVar5.f14914e);
                w wVar6 = this.f14779e;
                a.b j5 = z0.a.j(wVar6.f14913d, 3, wVar6.f14914e);
                this.f14784j.b(new a.b().a0(this.f14783i).o0("video/avc").O(e.a(l4.a, l4.f14950b, l4.f14951c)).v0(l4.f14954f).Y(l4.f14955g).P(new h.b().d(l4.f14965q).c(l4.f14966r).e(l4.f14967s).g(l4.f14957i + 8).b(l4.f14958j + 8).a()).k0(l4.f14956h).b0(arrayList).g0(l4.f14968t).K());
                this.f14786l = true;
                this.f14785k.g(l4);
                this.f14785k.f(j5);
                this.f14778d.d();
                this.f14779e.d();
            }
        }
        if (this.f14780f.b(i5)) {
            w wVar7 = this.f14780f;
            this.f14789o.S(this.f14780f.f14913d, z0.a.r(wVar7.f14913d, wVar7.f14914e));
            this.f14789o.U(4);
            this.a.a(j4, this.f14789o);
        }
        if (this.f14785k.c(j2, i4, this.f14786l)) {
            this.f14788n = false;
        }
    }

    private void h(byte[] bArr, int i4, int i5) {
        if (!this.f14786l || this.f14785k.d()) {
            this.f14778d.a(bArr, i4, i5);
            this.f14779e.a(bArr, i4, i5);
        }
        this.f14780f.a(bArr, i4, i5);
        this.f14785k.a(bArr, i4, i5);
    }

    private void i(long j2, int i4, long j4) {
        if (!this.f14786l || this.f14785k.d()) {
            this.f14778d.e(i4);
            this.f14779e.e(i4);
        }
        this.f14780f.e(i4);
        this.f14785k.j(j2, i4, j4, this.f14788n);
    }

    @Override // y2.m
    public void a(b0 b0Var) {
        b();
        int f4 = b0Var.f();
        int g4 = b0Var.g();
        byte[] e4 = b0Var.e();
        this.f14781g += b0Var.a();
        this.f14784j.e(b0Var, b0Var.a());
        while (true) {
            int c2 = z0.a.c(e4, f4, g4, this.f14782h);
            if (c2 == g4) {
                h(e4, f4, g4);
                return;
            }
            int f5 = z0.a.f(e4, c2);
            int i4 = c2 - f4;
            if (i4 > 0) {
                h(e4, f4, c2);
            }
            int i5 = g4 - c2;
            long j2 = this.f14781g - i5;
            g(j2, i5, i4 < 0 ? -i4 : 0, this.f14787m);
            i(j2, f5, this.f14787m);
            f4 = c2 + 3;
        }
    }

    @Override // y2.m
    public void c() {
        this.f14781g = 0L;
        this.f14788n = false;
        this.f14787m = -9223372036854775807L;
        z0.a.a(this.f14782h);
        this.f14778d.d();
        this.f14779e.d();
        this.f14780f.d();
        b bVar = this.f14785k;
        if (bVar != null) {
            bVar.h();
        }
    }

    @Override // y2.m
    public void d(v1.t tVar, k0.d dVar) {
        dVar.a();
        this.f14783i = dVar.b();
        s0 d3 = tVar.d(dVar.c(), 2);
        this.f14784j = d3;
        this.f14785k = new b(d3, this.f14776b, this.f14777c);
        this.a.b(tVar, dVar);
    }

    @Override // y2.m
    public void e(boolean z4) {
        b();
        if (z4) {
            this.f14785k.b(this.f14781g);
        }
    }

    @Override // y2.m
    public void f(long j2, int i4) {
        this.f14787m = j2;
        this.f14788n |= (i4 & 2) != 0;
    }
}
