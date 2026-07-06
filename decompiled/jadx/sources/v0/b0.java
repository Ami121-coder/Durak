package v0;

import android.net.Uri;
import android.util.Pair;
import v0.a;
import v0.r;
import y0.n0;

/* loaded from: classes.dex */
public abstract class b0 {
    public static final b0 a = new a();

    /* renamed from: b, reason: collision with root package name */
    private static final String f13802b = n0.t0(0);

    /* renamed from: c, reason: collision with root package name */
    private static final String f13803c = n0.t0(1);

    /* renamed from: d, reason: collision with root package name */
    private static final String f13804d = n0.t0(2);

    /* loaded from: classes.dex */
    class a extends b0 {
        a() {
        }

        @Override // v0.b0
        public int b(Object obj) {
            return -1;
        }

        @Override // v0.b0
        public b g(int i4, b bVar, boolean z4) {
            throw new IndexOutOfBoundsException();
        }

        @Override // v0.b0
        public int i() {
            return 0;
        }

        @Override // v0.b0
        public Object m(int i4) {
            throw new IndexOutOfBoundsException();
        }

        @Override // v0.b0
        public c o(int i4, c cVar, long j2) {
            throw new IndexOutOfBoundsException();
        }

        @Override // v0.b0
        public int p() {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: h, reason: collision with root package name */
        private static final String f13805h = n0.t0(0);

        /* renamed from: i, reason: collision with root package name */
        private static final String f13806i = n0.t0(1);

        /* renamed from: j, reason: collision with root package name */
        private static final String f13807j = n0.t0(2);

        /* renamed from: k, reason: collision with root package name */
        private static final String f13808k = n0.t0(3);

        /* renamed from: l, reason: collision with root package name */
        private static final String f13809l = n0.t0(4);
        public Object a;

        /* renamed from: b, reason: collision with root package name */
        public Object f13810b;

        /* renamed from: c, reason: collision with root package name */
        public int f13811c;

        /* renamed from: d, reason: collision with root package name */
        public long f13812d;

        /* renamed from: e, reason: collision with root package name */
        public long f13813e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f13814f;

        /* renamed from: g, reason: collision with root package name */
        private v0.a f13815g = v0.a.f13759g;

        public int a(int i4) {
            return this.f13815g.a(i4).f13779b;
        }

        public long b(int i4, int i5) {
            a.C0134a a = this.f13815g.a(i4);
            if (a.f13779b != -1) {
                return a.f13784g[i5];
            }
            return -9223372036854775807L;
        }

        public int c() {
            return this.f13815g.f13765b;
        }

        public int d(long j2) {
            return this.f13815g.b(j2, this.f13812d);
        }

        public int e(long j2) {
            return this.f13815g.c(j2, this.f13812d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return n0.c(this.a, bVar.a) && n0.c(this.f13810b, bVar.f13810b) && this.f13811c == bVar.f13811c && this.f13812d == bVar.f13812d && this.f13813e == bVar.f13813e && this.f13814f == bVar.f13814f && n0.c(this.f13815g, bVar.f13815g);
        }

        public long f(int i4) {
            return this.f13815g.a(i4).a;
        }

        public long g() {
            return this.f13815g.f13766c;
        }

        public int h(int i4, int i5) {
            a.C0134a a = this.f13815g.a(i4);
            if (a.f13779b != -1) {
                return a.f13783f[i5];
            }
            return 0;
        }

        public int hashCode() {
            Object obj = this.a;
            int hashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f13810b;
            int hashCode2 = (((hashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f13811c) * 31;
            long j2 = this.f13812d;
            int i4 = (hashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j4 = this.f13813e;
            return ((((i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f13814f ? 1 : 0)) * 31) + this.f13815g.hashCode();
        }

        public long i(int i4) {
            return this.f13815g.a(i4).f13785h;
        }

        public long j() {
            return this.f13812d;
        }

        public int k(int i4) {
            return this.f13815g.a(i4).d();
        }

        public int l(int i4, int i5) {
            return this.f13815g.a(i4).e(i5);
        }

        public long m() {
            return n0.j1(this.f13813e);
        }

        public long n() {
            return this.f13813e;
        }

        public int o() {
            return this.f13815g.f13768e;
        }

        public boolean p(int i4) {
            return !this.f13815g.a(i4).f();
        }

        public boolean q(int i4) {
            return i4 == c() - 1 && this.f13815g.d(i4);
        }

        public boolean r(int i4) {
            return this.f13815g.a(i4).f13786i;
        }

        public b s(Object obj, Object obj2, int i4, long j2, long j4) {
            return t(obj, obj2, i4, j2, j4, v0.a.f13759g, false);
        }

        public b t(Object obj, Object obj2, int i4, long j2, long j4, v0.a aVar, boolean z4) {
            this.a = obj;
            this.f13810b = obj2;
            this.f13811c = i4;
            this.f13812d = j2;
            this.f13813e = j4;
            this.f13815g = aVar;
            this.f13814f = z4;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: b, reason: collision with root package name */
        public Object f13826b;

        /* renamed from: d, reason: collision with root package name */
        public Object f13828d;

        /* renamed from: e, reason: collision with root package name */
        public long f13829e;

        /* renamed from: f, reason: collision with root package name */
        public long f13830f;

        /* renamed from: g, reason: collision with root package name */
        public long f13831g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f13832h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f13833i;

        /* renamed from: j, reason: collision with root package name */
        public r.g f13834j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f13835k;

        /* renamed from: l, reason: collision with root package name */
        public long f13836l;

        /* renamed from: m, reason: collision with root package name */
        public long f13837m;

        /* renamed from: n, reason: collision with root package name */
        public int f13838n;

        /* renamed from: o, reason: collision with root package name */
        public int f13839o;

        /* renamed from: p, reason: collision with root package name */
        public long f13840p;

        /* renamed from: q, reason: collision with root package name */
        public static final Object f13816q = new Object();

        /* renamed from: r, reason: collision with root package name */
        private static final Object f13817r = new Object();

        /* renamed from: s, reason: collision with root package name */
        private static final r f13818s = new r.c().c("androidx.media3.common.Timeline").f(Uri.EMPTY).a();

        /* renamed from: t, reason: collision with root package name */
        private static final String f13819t = n0.t0(1);

        /* renamed from: u, reason: collision with root package name */
        private static final String f13820u = n0.t0(2);

        /* renamed from: v, reason: collision with root package name */
        private static final String f13821v = n0.t0(3);

        /* renamed from: w, reason: collision with root package name */
        private static final String f13822w = n0.t0(4);

        /* renamed from: x, reason: collision with root package name */
        private static final String f13823x = n0.t0(5);

        /* renamed from: y, reason: collision with root package name */
        private static final String f13824y = n0.t0(6);

        /* renamed from: z, reason: collision with root package name */
        private static final String f13825z = n0.t0(7);
        private static final String A = n0.t0(8);
        private static final String B = n0.t0(9);
        private static final String C = n0.t0(10);
        private static final String D = n0.t0(11);
        private static final String E = n0.t0(12);
        private static final String F = n0.t0(13);
        public Object a = f13816q;

        /* renamed from: c, reason: collision with root package name */
        public r f13827c = f13818s;

        public long a() {
            return n0.b0(this.f13831g);
        }

        public long b() {
            return n0.j1(this.f13836l);
        }

        public long c() {
            return this.f13836l;
        }

        public long d() {
            return n0.j1(this.f13837m);
        }

        public long e() {
            return this.f13840p;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !c.class.equals(obj.getClass())) {
                return false;
            }
            c cVar = (c) obj;
            return n0.c(this.a, cVar.a) && n0.c(this.f13827c, cVar.f13827c) && n0.c(this.f13828d, cVar.f13828d) && n0.c(this.f13834j, cVar.f13834j) && this.f13829e == cVar.f13829e && this.f13830f == cVar.f13830f && this.f13831g == cVar.f13831g && this.f13832h == cVar.f13832h && this.f13833i == cVar.f13833i && this.f13835k == cVar.f13835k && this.f13836l == cVar.f13836l && this.f13837m == cVar.f13837m && this.f13838n == cVar.f13838n && this.f13839o == cVar.f13839o && this.f13840p == cVar.f13840p;
        }

        public boolean f() {
            return this.f13834j != null;
        }

        public c g(Object obj, r rVar, Object obj2, long j2, long j4, long j5, boolean z4, boolean z5, r.g gVar, long j6, long j7, int i4, int i5, long j8) {
            r.h hVar;
            this.a = obj;
            this.f13827c = rVar != null ? rVar : f13818s;
            this.f13826b = (rVar == null || (hVar = rVar.f13986b) == null) ? null : hVar.f14077h;
            this.f13828d = obj2;
            this.f13829e = j2;
            this.f13830f = j4;
            this.f13831g = j5;
            this.f13832h = z4;
            this.f13833i = z5;
            this.f13834j = gVar;
            this.f13836l = j6;
            this.f13837m = j7;
            this.f13838n = i4;
            this.f13839o = i5;
            this.f13840p = j8;
            this.f13835k = false;
            return this;
        }

        public int hashCode() {
            int hashCode = (((217 + this.a.hashCode()) * 31) + this.f13827c.hashCode()) * 31;
            Object obj = this.f13828d;
            int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            r.g gVar = this.f13834j;
            int hashCode3 = (hashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
            long j2 = this.f13829e;
            int i4 = (hashCode3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j4 = this.f13830f;
            int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f13831g;
            int i6 = (((((((i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.f13832h ? 1 : 0)) * 31) + (this.f13833i ? 1 : 0)) * 31) + (this.f13835k ? 1 : 0)) * 31;
            long j6 = this.f13836l;
            int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f13837m;
            int i8 = (((((i7 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f13838n) * 31) + this.f13839o) * 31;
            long j8 = this.f13840p;
            return i8 + ((int) (j8 ^ (j8 >>> 32)));
        }
    }

    public int a(boolean z4) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z4) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i4, b bVar, c cVar, int i5, boolean z4) {
        int i6 = f(i4, bVar).f13811c;
        if (n(i6, cVar).f13839o != i4) {
            return i4 + 1;
        }
        int e4 = e(i6, i5, z4);
        if (e4 == -1) {
            return -1;
        }
        return n(e4, cVar).f13838n;
    }

    public int e(int i4, int i5, boolean z4) {
        if (i5 == 0) {
            if (i4 == c(z4)) {
                return -1;
            }
            return i4 + 1;
        }
        if (i5 == 1) {
            return i4;
        }
        if (i5 == 2) {
            return i4 == c(z4) ? a(z4) : i4 + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        int c2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (b0Var.p() != p() || b0Var.i() != i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i4 = 0; i4 < p(); i4++) {
            if (!n(i4, cVar).equals(b0Var.n(i4, cVar2))) {
                return false;
            }
        }
        for (int i5 = 0; i5 < i(); i5++) {
            if (!g(i5, bVar, true).equals(b0Var.g(i5, bVar2, true))) {
                return false;
            }
        }
        int a3 = a(true);
        if (a3 != b0Var.a(true) || (c2 = c(true)) != b0Var.c(true)) {
            return false;
        }
        while (a3 != c2) {
            int e4 = e(a3, 0, true);
            if (e4 != b0Var.e(a3, 0, true)) {
                return false;
            }
            a3 = e4;
        }
        return true;
    }

    public final b f(int i4, b bVar) {
        return g(i4, bVar, false);
    }

    public abstract b g(int i4, b bVar, boolean z4);

    public b h(Object obj, b bVar) {
        return g(b(obj), bVar, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int p4 = 217 + p();
        for (int i4 = 0; i4 < p(); i4++) {
            p4 = (p4 * 31) + n(i4, cVar).hashCode();
        }
        int i5 = (p4 * 31) + i();
        for (int i6 = 0; i6 < i(); i6++) {
            i5 = (i5 * 31) + g(i6, bVar, true).hashCode();
        }
        int a3 = a(true);
        while (a3 != -1) {
            i5 = (i5 * 31) + a3;
            a3 = e(a3, 0, true);
        }
        return i5;
    }

    public abstract int i();

    public final Pair j(c cVar, b bVar, int i4, long j2) {
        return (Pair) y0.a.e(k(cVar, bVar, i4, j2, 0L));
    }

    public final Pair k(c cVar, b bVar, int i4, long j2, long j4) {
        y0.a.c(i4, 0, p());
        o(i4, cVar, j4);
        if (j2 == -9223372036854775807L) {
            j2 = cVar.c();
            if (j2 == -9223372036854775807L) {
                return null;
            }
        }
        int i5 = cVar.f13838n;
        f(i5, bVar);
        while (i5 < cVar.f13839o && bVar.f13813e != j2) {
            int i6 = i5 + 1;
            if (f(i6, bVar).f13813e > j2) {
                break;
            }
            i5 = i6;
        }
        g(i5, bVar, true);
        long j5 = j2 - bVar.f13813e;
        long j6 = bVar.f13812d;
        if (j6 != -9223372036854775807L) {
            j5 = Math.min(j5, j6 - 1);
        }
        return Pair.create(y0.a.e(bVar.f13810b), Long.valueOf(Math.max(0L, j5)));
    }

    public int l(int i4, int i5, boolean z4) {
        if (i5 == 0) {
            if (i4 == a(z4)) {
                return -1;
            }
            return i4 - 1;
        }
        if (i5 == 1) {
            return i4;
        }
        if (i5 == 2) {
            return i4 == a(z4) ? c(z4) : i4 - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int i4);

    public final c n(int i4, c cVar) {
        return o(i4, cVar, 0L);
    }

    public abstract c o(int i4, c cVar, long j2);

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }

    public final boolean r(int i4, b bVar, c cVar, int i5, boolean z4) {
        return d(i4, bVar, cVar, i5, z4) == -1;
    }
}
