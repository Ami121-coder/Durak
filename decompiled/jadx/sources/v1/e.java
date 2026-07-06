package v1;

import v1.m0;

/* loaded from: classes.dex */
public abstract class e {
    protected final a a;

    /* renamed from: b, reason: collision with root package name */
    protected final f f14175b;

    /* renamed from: c, reason: collision with root package name */
    protected c f14176c;

    /* renamed from: d, reason: collision with root package name */
    private final int f14177d;

    /* loaded from: classes.dex */
    public static class a implements m0 {
        private final d a;

        /* renamed from: b, reason: collision with root package name */
        private final long f14178b;

        /* renamed from: c, reason: collision with root package name */
        private final long f14179c;

        /* renamed from: d, reason: collision with root package name */
        private final long f14180d;

        /* renamed from: e, reason: collision with root package name */
        private final long f14181e;

        /* renamed from: f, reason: collision with root package name */
        private final long f14182f;

        /* renamed from: g, reason: collision with root package name */
        private final long f14183g;

        public a(d dVar, long j2, long j4, long j5, long j6, long j7, long j8) {
            this.a = dVar;
            this.f14178b = j2;
            this.f14179c = j4;
            this.f14180d = j5;
            this.f14181e = j6;
            this.f14182f = j7;
            this.f14183g = j8;
        }

        @Override // v1.m0
        public m0.a d(long j2) {
            return new m0.a(new n0(j2, c.h(this.a.a(j2), this.f14179c, this.f14180d, this.f14181e, this.f14182f, this.f14183g)));
        }

        @Override // v1.m0
        public boolean h() {
            return true;
        }

        @Override // v1.m0
        public long k() {
            return this.f14178b;
        }

        public long l(long j2) {
            return this.a.a(j2);
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements d {
        @Override // v1.e.d
        public long a(long j2) {
            return j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class c {
        private final long a;

        /* renamed from: b, reason: collision with root package name */
        private final long f14184b;

        /* renamed from: c, reason: collision with root package name */
        private final long f14185c;

        /* renamed from: d, reason: collision with root package name */
        private long f14186d;

        /* renamed from: e, reason: collision with root package name */
        private long f14187e;

        /* renamed from: f, reason: collision with root package name */
        private long f14188f;

        /* renamed from: g, reason: collision with root package name */
        private long f14189g;

        /* renamed from: h, reason: collision with root package name */
        private long f14190h;

        protected c(long j2, long j4, long j5, long j6, long j7, long j8, long j9) {
            this.a = j2;
            this.f14184b = j4;
            this.f14186d = j5;
            this.f14187e = j6;
            this.f14188f = j7;
            this.f14189g = j8;
            this.f14185c = j9;
            this.f14190h = h(j4, j5, j6, j7, j8, j9);
        }

        protected static long h(long j2, long j4, long j5, long j6, long j7, long j8) {
            if (j6 + 1 >= j7 || j4 + 1 >= j5) {
                return j6;
            }
            long j9 = ((float) (j2 - j4)) * (((float) (j7 - j6)) / ((float) (j5 - j4)));
            return y0.n0.p(((j9 + j6) - j8) - (j9 / 20), j6, j7 - 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long i() {
            return this.f14189g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long j() {
            return this.f14188f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long k() {
            return this.f14190h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long l() {
            return this.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            return this.f14184b;
        }

        private void n() {
            this.f14190h = h(this.f14184b, this.f14186d, this.f14187e, this.f14188f, this.f14189g, this.f14185c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j2, long j4) {
            this.f14187e = j2;
            this.f14189g = j4;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j2, long j4) {
            this.f14186d = j2;
            this.f14188f = j4;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public interface d {
        long a(long j2);
    }

    /* renamed from: v1.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0138e {

        /* renamed from: d, reason: collision with root package name */
        public static final C0138e f14191d = new C0138e(-3, -9223372036854775807L, -1);
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final long f14192b;

        /* renamed from: c, reason: collision with root package name */
        private final long f14193c;

        private C0138e(int i4, long j2, long j4) {
            this.a = i4;
            this.f14192b = j2;
            this.f14193c = j4;
        }

        public static C0138e d(long j2, long j4) {
            return new C0138e(-1, j2, j4);
        }

        public static C0138e e(long j2) {
            return new C0138e(0, -9223372036854775807L, j2);
        }

        public static C0138e f(long j2, long j4) {
            return new C0138e(-2, j2, j4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public interface f {
        C0138e a(s sVar, long j2);

        void b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e(d dVar, f fVar, long j2, long j4, long j5, long j6, long j7, long j8, int i4) {
        this.f14175b = fVar;
        this.f14177d = i4;
        this.a = new a(dVar, j2, j4, j5, j6, j7, j8);
    }

    protected c a(long j2) {
        return new c(j2, this.a.l(j2), this.a.f14179c, this.a.f14180d, this.a.f14181e, this.a.f14182f, this.a.f14183g);
    }

    public final m0 b() {
        return this.a;
    }

    public int c(s sVar, l0 l0Var) {
        while (true) {
            c cVar = (c) y0.a.i(this.f14176c);
            long j2 = cVar.j();
            long i4 = cVar.i();
            long k4 = cVar.k();
            if (i4 - j2 <= this.f14177d) {
                e(false, j2);
                return g(sVar, j2, l0Var);
            }
            if (!i(sVar, k4)) {
                return g(sVar, k4, l0Var);
            }
            sVar.c();
            C0138e a3 = this.f14175b.a(sVar, cVar.m());
            int i5 = a3.a;
            if (i5 == -3) {
                e(false, k4);
                return g(sVar, k4, l0Var);
            }
            if (i5 == -2) {
                cVar.p(a3.f14192b, a3.f14193c);
            } else {
                if (i5 != -1) {
                    if (i5 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(sVar, a3.f14193c);
                    e(true, a3.f14193c);
                    return g(sVar, a3.f14193c, l0Var);
                }
                cVar.o(a3.f14192b, a3.f14193c);
            }
        }
    }

    public final boolean d() {
        return this.f14176c != null;
    }

    protected final void e(boolean z4, long j2) {
        this.f14176c = null;
        this.f14175b.b();
        f(z4, j2);
    }

    protected void f(boolean z4, long j2) {
    }

    protected final int g(s sVar, long j2, l0 l0Var) {
        if (j2 == sVar.getPosition()) {
            return 0;
        }
        l0Var.a = j2;
        return 1;
    }

    public final void h(long j2) {
        c cVar = this.f14176c;
        if (cVar == null || cVar.l() != j2) {
            this.f14176c = a(j2);
        }
    }

    protected final boolean i(s sVar, long j2) {
        long position = j2 - sVar.getPosition();
        if (position < 0 || position > 262144) {
            return false;
        }
        sVar.h((int) position);
        return true;
    }
}
