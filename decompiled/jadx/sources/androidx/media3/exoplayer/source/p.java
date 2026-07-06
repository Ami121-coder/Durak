package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.r;
import v0.b0;
import y0.n0;

/* loaded from: classes.dex */
public final class p extends k0 {

    /* renamed from: m, reason: collision with root package name */
    private final boolean f7046m;

    /* renamed from: n, reason: collision with root package name */
    private final b0.c f7047n;

    /* renamed from: o, reason: collision with root package name */
    private final b0.b f7048o;

    /* renamed from: p, reason: collision with root package name */
    private a f7049p;

    /* renamed from: q, reason: collision with root package name */
    private o f7050q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f7051r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f7052s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7053t;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a extends m {

        /* renamed from: h, reason: collision with root package name */
        public static final Object f7054h = new Object();

        /* renamed from: f, reason: collision with root package name */
        private final Object f7055f;

        /* renamed from: g, reason: collision with root package name */
        private final Object f7056g;

        private a(v0.b0 b0Var, Object obj, Object obj2) {
            super(b0Var);
            this.f7055f = obj;
            this.f7056g = obj2;
        }

        public static a u(v0.r rVar) {
            return new a(new b(rVar), b0.c.f13816q, f7054h);
        }

        public static a v(v0.b0 b0Var, Object obj, Object obj2) {
            return new a(b0Var, obj, obj2);
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public int b(Object obj) {
            Object obj2;
            v0.b0 b0Var = this.f7032e;
            if (f7054h.equals(obj) && (obj2 = this.f7056g) != null) {
                obj = obj2;
            }
            return b0Var.b(obj);
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public b0.b g(int i4, b0.b bVar, boolean z4) {
            this.f7032e.g(i4, bVar, z4);
            if (n0.c(bVar.f13810b, this.f7056g) && z4) {
                bVar.f13810b = f7054h;
            }
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public Object m(int i4) {
            Object m4 = this.f7032e.m(i4);
            return n0.c(m4, this.f7056g) ? f7054h : m4;
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public b0.c o(int i4, b0.c cVar, long j2) {
            this.f7032e.o(i4, cVar, j2);
            if (n0.c(cVar.a, this.f7055f)) {
                cVar.a = b0.c.f13816q;
            }
            return cVar;
        }

        public a t(v0.b0 b0Var) {
            return new a(b0Var, this.f7055f, this.f7056g);
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends v0.b0 {

        /* renamed from: e, reason: collision with root package name */
        private final v0.r f7057e;

        public b(v0.r rVar) {
            this.f7057e = rVar;
        }

        @Override // v0.b0
        public int b(Object obj) {
            return obj == a.f7054h ? 0 : -1;
        }

        @Override // v0.b0
        public b0.b g(int i4, b0.b bVar, boolean z4) {
            bVar.t(z4 ? 0 : null, z4 ? a.f7054h : null, 0, -9223372036854775807L, 0L, v0.a.f13759g, true);
            return bVar;
        }

        @Override // v0.b0
        public int i() {
            return 1;
        }

        @Override // v0.b0
        public Object m(int i4) {
            return a.f7054h;
        }

        @Override // v0.b0
        public b0.c o(int i4, b0.c cVar, long j2) {
            cVar.g(b0.c.f13816q, this.f7057e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f13835k = true;
            return cVar;
        }

        @Override // v0.b0
        public int p() {
            return 1;
        }
    }

    public p(r rVar, boolean z4) {
        super(rVar);
        this.f7046m = z4 && rVar.n();
        this.f7047n = new b0.c();
        this.f7048o = new b0.b();
        v0.b0 o2 = rVar.o();
        if (o2 == null) {
            this.f7049p = a.u(rVar.e());
        } else {
            this.f7049p = a.v(o2, null, null);
            this.f7053t = true;
        }
    }

    private Object T(Object obj) {
        return (this.f7049p.f7056g == null || !this.f7049p.f7056g.equals(obj)) ? obj : a.f7054h;
    }

    private Object U(Object obj) {
        return (this.f7049p.f7056g == null || !obj.equals(a.f7054h)) ? obj : this.f7049p.f7056g;
    }

    private boolean W(long j2) {
        o oVar = this.f7050q;
        int b2 = this.f7049p.b(oVar.f7037b.a);
        if (b2 == -1) {
            return false;
        }
        long j4 = this.f7049p.f(b2, this.f7048o).f13812d;
        if (j4 != -9223372036854775807L && j2 >= j4) {
            j2 = Math.max(0L, j4 - 1);
        }
        oVar.l(j2);
        return true;
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.a
    public void A() {
        this.f7052s = false;
        this.f7051r = false;
        super.A();
    }

    @Override // androidx.media3.exoplayer.source.k0
    protected r.b I(r.b bVar) {
        return bVar.a(T(bVar.a));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00be  */
    @Override // androidx.media3.exoplayer.source.k0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void P(v0.b0 r15) {
        /*
            r14 = this;
            boolean r0 = r14.f7052s
            if (r0 == 0) goto L19
            androidx.media3.exoplayer.source.p$a r0 = r14.f7049p
            androidx.media3.exoplayer.source.p$a r15 = r0.t(r15)
            r14.f7049p = r15
            androidx.media3.exoplayer.source.o r15 = r14.f7050q
            if (r15 == 0) goto Lb1
            long r0 = r15.f()
            r14.W(r0)
            goto Lb1
        L19:
            boolean r0 = r15.q()
            if (r0 == 0) goto L36
            boolean r0 = r14.f7053t
            if (r0 == 0) goto L2a
            androidx.media3.exoplayer.source.p$a r0 = r14.f7049p
            androidx.media3.exoplayer.source.p$a r15 = r0.t(r15)
            goto L32
        L2a:
            java.lang.Object r0 = v0.b0.c.f13816q
            java.lang.Object r1 = androidx.media3.exoplayer.source.p.a.f7054h
            androidx.media3.exoplayer.source.p$a r15 = androidx.media3.exoplayer.source.p.a.v(r15, r0, r1)
        L32:
            r14.f7049p = r15
            goto Lb1
        L36:
            v0.b0$c r0 = r14.f7047n
            r1 = 0
            r15.n(r1, r0)
            v0.b0$c r0 = r14.f7047n
            long r2 = r0.c()
            v0.b0$c r0 = r14.f7047n
            java.lang.Object r0 = r0.a
            androidx.media3.exoplayer.source.o r4 = r14.f7050q
            if (r4 == 0) goto L74
            long r4 = r4.h()
            androidx.media3.exoplayer.source.p$a r6 = r14.f7049p
            androidx.media3.exoplayer.source.o r7 = r14.f7050q
            androidx.media3.exoplayer.source.r$b r7 = r7.f7037b
            java.lang.Object r7 = r7.a
            v0.b0$b r8 = r14.f7048o
            r6.h(r7, r8)
            v0.b0$b r6 = r14.f7048o
            long r6 = r6.n()
            long r6 = r6 + r4
            androidx.media3.exoplayer.source.p$a r4 = r14.f7049p
            v0.b0$c r5 = r14.f7047n
            v0.b0$c r1 = r4.n(r1, r5)
            long r4 = r1.c()
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L74
            r12 = r6
            goto L75
        L74:
            r12 = r2
        L75:
            v0.b0$c r9 = r14.f7047n
            v0.b0$b r10 = r14.f7048o
            r11 = 0
            r8 = r15
            android.util.Pair r1 = r8.j(r9, r10, r11, r12)
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            boolean r1 = r14.f7053t
            if (r1 == 0) goto L94
            androidx.media3.exoplayer.source.p$a r0 = r14.f7049p
            androidx.media3.exoplayer.source.p$a r15 = r0.t(r15)
            goto L98
        L94:
            androidx.media3.exoplayer.source.p$a r15 = androidx.media3.exoplayer.source.p.a.v(r15, r0, r2)
        L98:
            r14.f7049p = r15
            androidx.media3.exoplayer.source.o r15 = r14.f7050q
            if (r15 == 0) goto Lb1
            boolean r0 = r14.W(r3)
            if (r0 == 0) goto Lb1
            androidx.media3.exoplayer.source.r$b r15 = r15.f7037b
            java.lang.Object r0 = r15.a
            java.lang.Object r0 = r14.U(r0)
            androidx.media3.exoplayer.source.r$b r15 = r15.a(r0)
            goto Lb2
        Lb1:
            r15 = 0
        Lb2:
            r0 = 1
            r14.f7053t = r0
            r14.f7052s = r0
            androidx.media3.exoplayer.source.p$a r0 = r14.f7049p
            r14.z(r0)
            if (r15 == 0) goto Lc9
            androidx.media3.exoplayer.source.o r0 = r14.f7050q
            java.lang.Object r0 = y0.a.e(r0)
            androidx.media3.exoplayer.source.o r0 = (androidx.media3.exoplayer.source.o) r0
            r0.a(r15)
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.p.P(v0.b0):void");
    }

    @Override // androidx.media3.exoplayer.source.k0
    public void R() {
        if (this.f7046m) {
            return;
        }
        this.f7051r = true;
        Q();
    }

    @Override // androidx.media3.exoplayer.source.r
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public o d(r.b bVar, r1.b bVar2, long j2) {
        o oVar = new o(bVar, bVar2, j2);
        oVar.n(this.f7029k);
        if (this.f7052s) {
            oVar.a(bVar.a(U(bVar.a)));
        } else {
            this.f7050q = oVar;
            if (!this.f7051r) {
                this.f7051r = true;
                Q();
            }
        }
        return oVar;
    }

    public v0.b0 V() {
        return this.f7049p;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        ((o) qVar).m();
        if (qVar == this.f7050q) {
            this.f7050q = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.r
    public void m() {
    }

    @Override // androidx.media3.exoplayer.source.k0, androidx.media3.exoplayer.source.a, androidx.media3.exoplayer.source.r
    public void p(v0.r rVar) {
        if (this.f7053t) {
            this.f7049p = this.f7049p.t(new n1.w(this.f7049p.f7032e, rVar));
        } else {
            this.f7049p = a.u(rVar);
        }
        this.f7029k.p(rVar);
    }
}
