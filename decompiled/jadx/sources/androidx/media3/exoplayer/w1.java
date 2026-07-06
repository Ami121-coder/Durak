package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.t1;
import androidx.media3.exoplayer.v;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import v0.b0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class w1 {

    /* renamed from: c, reason: collision with root package name */
    private final e1.a f7366c;

    /* renamed from: d, reason: collision with root package name */
    private final y0.j f7367d;

    /* renamed from: e, reason: collision with root package name */
    private final t1.a f7368e;

    /* renamed from: f, reason: collision with root package name */
    private long f7369f;

    /* renamed from: g, reason: collision with root package name */
    private int f7370g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7371h;

    /* renamed from: i, reason: collision with root package name */
    private t1 f7372i;

    /* renamed from: j, reason: collision with root package name */
    private t1 f7373j;

    /* renamed from: k, reason: collision with root package name */
    private t1 f7374k;

    /* renamed from: l, reason: collision with root package name */
    private int f7375l;

    /* renamed from: m, reason: collision with root package name */
    private Object f7376m;

    /* renamed from: n, reason: collision with root package name */
    private long f7377n;

    /* renamed from: o, reason: collision with root package name */
    private v.c f7378o;
    private final b0.b a = new b0.b();

    /* renamed from: b, reason: collision with root package name */
    private final b0.c f7365b = new b0.c();

    /* renamed from: p, reason: collision with root package name */
    private List f7379p = new ArrayList();

    public w1(e1.a aVar, y0.j jVar, t1.a aVar2, v.c cVar) {
        this.f7366c = aVar;
        this.f7367d = jVar;
        this.f7368e = aVar2;
        this.f7378o = cVar;
    }

    private boolean A(v0.b0 b0Var, r.b bVar) {
        if (y(bVar)) {
            return b0Var.n(b0Var.h(bVar.a, this.a).f13811c, this.f7365b).f13839o == b0Var.b(bVar.a);
        }
        return false;
    }

    private static boolean C(b0.b bVar) {
        int c2 = bVar.c();
        if (c2 == 0) {
            return false;
        }
        if ((c2 == 1 && bVar.q(0)) || !bVar.r(bVar.o())) {
            return false;
        }
        long j2 = 0;
        if (bVar.e(0L) != -1) {
            return false;
        }
        if (bVar.f13812d == 0) {
            return true;
        }
        int i4 = c2 - (bVar.q(c2 + (-1)) ? 2 : 1);
        for (int i5 = 0; i5 <= i4; i5++) {
            j2 += bVar.i(i5);
        }
        return bVar.f13812d <= j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(ImmutableList.Builder builder, r.b bVar) {
        this.f7366c.z(builder.build(), bVar);
    }

    private void E() {
        final ImmutableList.Builder builder = ImmutableList.builder();
        for (t1 t1Var = this.f7372i; t1Var != null; t1Var = t1Var.k()) {
            builder.add(t1Var.f7093f.a);
        }
        t1 t1Var2 = this.f7373j;
        final r.b bVar = t1Var2 == null ? null : t1Var2.f7093f.a;
        this.f7367d.f(new Runnable() { // from class: androidx.media3.exoplayer.v1
            @Override // java.lang.Runnable
            public final void run() {
                w1.this.D(builder, bVar);
            }
        });
    }

    private void G(List list) {
        for (int i4 = 0; i4 < this.f7379p.size(); i4++) {
            ((t1) this.f7379p.get(i4)).v();
        }
        this.f7379p = list;
    }

    private t1 J(u1 u1Var) {
        for (int i4 = 0; i4 < this.f7379p.size(); i4++) {
            if (((t1) this.f7379p.get(i4)).d(u1Var)) {
                return (t1) this.f7379p.remove(i4);
            }
        }
        return null;
    }

    private static r.b K(v0.b0 b0Var, Object obj, long j2, long j4, b0.c cVar, b0.b bVar) {
        b0Var.h(obj, bVar);
        b0Var.n(bVar.f13811c, cVar);
        Object obj2 = obj;
        for (int b2 = b0Var.b(obj); C(bVar) && b2 <= cVar.f13839o; b2++) {
            b0Var.g(b2, bVar, true);
            obj2 = y0.a.e(bVar.f13810b);
        }
        b0Var.h(obj2, bVar);
        int e4 = bVar.e(j2);
        return e4 == -1 ? new r.b(obj2, j4, bVar.d(j2)) : new r.b(obj2, e4, bVar.k(e4), j4);
    }

    private long M(v0.b0 b0Var, Object obj) {
        int b2;
        int i4 = b0Var.h(obj, this.a).f13811c;
        Object obj2 = this.f7376m;
        if (obj2 != null && (b2 = b0Var.b(obj2)) != -1 && b0Var.f(b2, this.a).f13811c == i4) {
            return this.f7377n;
        }
        for (t1 t1Var = this.f7372i; t1Var != null; t1Var = t1Var.k()) {
            if (t1Var.f7089b.equals(obj)) {
                return t1Var.f7093f.a.f7060d;
            }
        }
        for (t1 t1Var2 = this.f7372i; t1Var2 != null; t1Var2 = t1Var2.k()) {
            int b5 = b0Var.b(t1Var2.f7089b);
            if (b5 != -1 && b0Var.f(b5, this.a).f13811c == i4) {
                return t1Var2.f7093f.a.f7060d;
            }
        }
        long N = N(obj);
        if (N != -1) {
            return N;
        }
        long j2 = this.f7369f;
        this.f7369f = 1 + j2;
        if (this.f7372i == null) {
            this.f7376m = obj;
            this.f7377n = j2;
        }
        return j2;
    }

    private long N(Object obj) {
        for (int i4 = 0; i4 < this.f7379p.size(); i4++) {
            t1 t1Var = (t1) this.f7379p.get(i4);
            if (t1Var.f7089b.equals(obj)) {
                return t1Var.f7093f.a.f7060d;
            }
        }
        return -1L;
    }

    private boolean P(v0.b0 b0Var) {
        t1 t1Var = this.f7372i;
        if (t1Var == null) {
            return true;
        }
        int b2 = b0Var.b(t1Var.f7089b);
        while (true) {
            b2 = b0Var.d(b2, this.a, this.f7365b, this.f7370g, this.f7371h);
            while (((t1) y0.a.e(t1Var)).k() != null && !t1Var.f7093f.f7111g) {
                t1Var = t1Var.k();
            }
            t1 k4 = t1Var.k();
            if (b2 == -1 || k4 == null || b0Var.b(k4.f7089b) != b2) {
                break;
            }
            t1Var = k4;
        }
        boolean I = I(t1Var);
        t1Var.f7093f = v(b0Var, t1Var.f7093f);
        return !I;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(long j2, long j4) {
        return j2 == -9223372036854775807L || j2 == j4;
    }

    private boolean e(u1 u1Var, u1 u1Var2) {
        return u1Var.f7106b == u1Var2.f7106b && u1Var.a.equals(u1Var2.a);
    }

    private Pair h(v0.b0 b0Var, Object obj, long j2) {
        int e4 = b0Var.e(b0Var.h(obj, this.a).f13811c, this.f7370g, this.f7371h);
        if (e4 != -1) {
            return b0Var.k(this.f7365b, this.a, e4, -9223372036854775807L, j2);
        }
        return null;
    }

    private u1 i(m2 m2Var) {
        return n(m2Var.a, m2Var.f6557b, m2Var.f6558c, m2Var.f6574s);
    }

    private u1 j(v0.b0 b0Var, t1 t1Var, long j2) {
        u1 u1Var;
        long j4;
        long j5;
        Object obj;
        long j6;
        long j7;
        long N;
        u1 u1Var2 = t1Var.f7093f;
        int d3 = b0Var.d(b0Var.b(u1Var2.a.a), this.a, this.f7365b, this.f7370g, this.f7371h);
        if (d3 == -1) {
            return null;
        }
        int i4 = b0Var.g(d3, this.a, true).f13811c;
        Object e4 = y0.a.e(this.a.f13810b);
        long j8 = u1Var2.a.f7060d;
        if (b0Var.n(i4, this.f7365b).f13838n == d3) {
            u1Var = u1Var2;
            Pair k4 = b0Var.k(this.f7365b, this.a, i4, -9223372036854775807L, Math.max(0L, j2));
            if (k4 == null) {
                return null;
            }
            Object obj2 = k4.first;
            long longValue = ((Long) k4.second).longValue();
            t1 k5 = t1Var.k();
            if (k5 == null || !k5.f7089b.equals(obj2)) {
                N = N(obj2);
                if (N == -1) {
                    N = this.f7369f;
                    this.f7369f = 1 + N;
                }
            } else {
                N = k5.f7093f.a.f7060d;
            }
            j4 = N;
            j5 = -9223372036854775807L;
            obj = obj2;
            j6 = longValue;
        } else {
            u1Var = u1Var2;
            j4 = j8;
            j5 = 0;
            obj = e4;
            j6 = 0;
        }
        r.b K = K(b0Var, obj, j6, j4, this.f7365b, this.a);
        if (j5 != -9223372036854775807L && u1Var.f7107c != -9223372036854775807L) {
            boolean w2 = w(u1Var.a.a, b0Var);
            if (K.b() && w2) {
                j5 = u1Var.f7107c;
            } else if (w2) {
                j7 = u1Var.f7107c;
                return n(b0Var, K, j5, j7);
            }
        }
        j7 = j6;
        return n(b0Var, K, j5, j7);
    }

    private u1 k(v0.b0 b0Var, t1 t1Var, long j2) {
        u1 u1Var = t1Var.f7093f;
        long m4 = (t1Var.m() + u1Var.f7109e) - j2;
        return u1Var.f7111g ? j(b0Var, t1Var, m4) : l(b0Var, t1Var, m4);
    }

    private u1 l(v0.b0 b0Var, t1 t1Var, long j2) {
        u1 u1Var = t1Var.f7093f;
        r.b bVar = u1Var.a;
        b0Var.h(bVar.a, this.a);
        if (!bVar.b()) {
            int i4 = bVar.f7061e;
            if (i4 != -1 && this.a.q(i4)) {
                return j(b0Var, t1Var, j2);
            }
            int k4 = this.a.k(bVar.f7061e);
            boolean z4 = this.a.r(bVar.f7061e) && this.a.h(bVar.f7061e, k4) == 3;
            if (k4 == this.a.a(bVar.f7061e) || z4) {
                return p(b0Var, bVar.a, r(b0Var, bVar.a, bVar.f7061e), u1Var.f7109e, bVar.f7060d);
            }
            return o(b0Var, bVar.a, bVar.f7061e, k4, u1Var.f7109e, bVar.f7060d);
        }
        int i5 = bVar.f7058b;
        int a = this.a.a(i5);
        if (a == -1) {
            return null;
        }
        int l4 = this.a.l(i5, bVar.f7059c);
        if (l4 < a) {
            return o(b0Var, bVar.a, i5, l4, u1Var.f7107c, bVar.f7060d);
        }
        long j4 = u1Var.f7107c;
        if (j4 == -9223372036854775807L) {
            b0.c cVar = this.f7365b;
            b0.b bVar2 = this.a;
            Pair k5 = b0Var.k(cVar, bVar2, bVar2.f13811c, -9223372036854775807L, Math.max(0L, j2));
            if (k5 == null) {
                return null;
            }
            j4 = ((Long) k5.second).longValue();
        }
        return p(b0Var, bVar.a, Math.max(r(b0Var, bVar.a, bVar.f7058b), j4), u1Var.f7107c, bVar.f7060d);
    }

    private u1 n(v0.b0 b0Var, r.b bVar, long j2, long j4) {
        b0Var.h(bVar.a, this.a);
        return bVar.b() ? o(b0Var, bVar.a, bVar.f7058b, bVar.f7059c, j2, bVar.f7060d) : p(b0Var, bVar.a, j4, j2, bVar.f7060d);
    }

    private u1 o(v0.b0 b0Var, Object obj, int i4, int i5, long j2, long j4) {
        r.b bVar = new r.b(obj, i4, i5, j4);
        long b2 = b0Var.h(bVar.a, this.a).b(bVar.f7058b, bVar.f7059c);
        long g4 = i5 == this.a.k(i4) ? this.a.g() : 0L;
        return new u1(bVar, (b2 == -9223372036854775807L || g4 < b2) ? g4 : Math.max(0L, b2 - 1), j2, -9223372036854775807L, b2, this.a.r(bVar.f7058b), false, false, false);
    }

    private u1 p(v0.b0 b0Var, Object obj, long j2, long j4, long j5) {
        boolean z4;
        long j6;
        long j7;
        long j8;
        long j9 = j2;
        b0Var.h(obj, this.a);
        int d3 = this.a.d(j9);
        boolean z5 = d3 != -1 && this.a.q(d3);
        if (d3 == -1) {
            if (this.a.c() > 0) {
                b0.b bVar = this.a;
                if (bVar.r(bVar.o())) {
                    z4 = true;
                }
            }
            z4 = false;
        } else {
            if (this.a.r(d3)) {
                long f4 = this.a.f(d3);
                b0.b bVar2 = this.a;
                if (f4 == bVar2.f13812d && bVar2.p(d3)) {
                    z4 = true;
                    d3 = -1;
                }
            }
            z4 = false;
        }
        r.b bVar3 = new r.b(obj, j5, d3);
        boolean y4 = y(bVar3);
        boolean A = A(b0Var, bVar3);
        boolean z6 = z(b0Var, bVar3, y4);
        boolean z7 = (d3 == -1 || !this.a.r(d3) || z5) ? false : true;
        if (d3 != -1 && !z5) {
            j7 = this.a.f(d3);
        } else {
            if (!z4) {
                j6 = -9223372036854775807L;
                j8 = (j6 != -9223372036854775807L || j6 == Long.MIN_VALUE) ? this.a.f13812d : j6;
                if (j8 != -9223372036854775807L && j9 >= j8) {
                    j9 = Math.max(0L, j8 - ((z6 && z4) ? 0 : 1));
                }
                return new u1(bVar3, j9, j4, j6, j8, z7, y4, A, z6);
            }
            j7 = this.a.f13812d;
        }
        j6 = j7;
        if (j6 != -9223372036854775807L) {
        }
        if (j8 != -9223372036854775807L) {
            j9 = Math.max(0L, j8 - ((z6 && z4) ? 0 : 1));
        }
        return new u1(bVar3, j9, j4, j6, j8, z7, y4, A, z6);
    }

    private u1 q(v0.b0 b0Var, Object obj, long j2, long j4) {
        r.b K = K(b0Var, obj, j2, j4, this.f7365b, this.a);
        return K.b() ? o(b0Var, K.a, K.f7058b, K.f7059c, j2, K.f7060d) : p(b0Var, K.a, j2, -9223372036854775807L, K.f7060d);
    }

    private long r(v0.b0 b0Var, Object obj, int i4) {
        b0Var.h(obj, this.a);
        long f4 = this.a.f(i4);
        return f4 == Long.MIN_VALUE ? this.a.f13812d : f4 + this.a.i(i4);
    }

    private boolean w(Object obj, v0.b0 b0Var) {
        int c2 = b0Var.h(obj, this.a).c();
        int o2 = this.a.o();
        return c2 > 0 && this.a.r(o2) && (c2 > 1 || this.a.f(o2) != Long.MIN_VALUE);
    }

    private boolean y(r.b bVar) {
        return !bVar.b() && bVar.f7061e == -1;
    }

    private boolean z(v0.b0 b0Var, r.b bVar, boolean z4) {
        int b2 = b0Var.b(bVar.a);
        return !b0Var.n(b0Var.f(b2, this.a).f13811c, this.f7365b).f13833i && b0Var.r(b2, this.a, this.f7365b, this.f7370g, this.f7371h) && z4;
    }

    public boolean B(androidx.media3.exoplayer.source.q qVar) {
        t1 t1Var = this.f7374k;
        return t1Var != null && t1Var.a == qVar;
    }

    public void F(long j2) {
        t1 t1Var = this.f7374k;
        if (t1Var != null) {
            t1Var.u(j2);
        }
    }

    public void H() {
        if (this.f7379p.isEmpty()) {
            return;
        }
        G(new ArrayList());
    }

    public boolean I(t1 t1Var) {
        y0.a.i(t1Var);
        boolean z4 = false;
        if (t1Var.equals(this.f7374k)) {
            return false;
        }
        this.f7374k = t1Var;
        while (t1Var.k() != null) {
            t1Var = (t1) y0.a.e(t1Var.k());
            if (t1Var == this.f7373j) {
                this.f7373j = this.f7372i;
                z4 = true;
            }
            t1Var.v();
            this.f7375l--;
        }
        ((t1) y0.a.e(this.f7374k)).y(null);
        E();
        return z4;
    }

    public r.b L(v0.b0 b0Var, Object obj, long j2) {
        long M = M(b0Var, obj);
        b0Var.h(obj, this.a);
        b0Var.n(this.a.f13811c, this.f7365b);
        boolean z4 = false;
        for (int b2 = b0Var.b(obj); b2 >= this.f7365b.f13838n; b2--) {
            b0Var.g(b2, this.a, true);
            boolean z5 = this.a.c() > 0;
            z4 |= z5;
            b0.b bVar = this.a;
            if (bVar.e(bVar.f13812d) != -1) {
                obj = y0.a.e(this.a.f13810b);
            }
            if (z4 && (!z5 || this.a.f13812d != 0)) {
                break;
            }
        }
        return K(b0Var, obj, j2, M, this.f7365b, this.a);
    }

    public boolean O() {
        t1 t1Var = this.f7374k;
        return t1Var == null || (!t1Var.f7093f.f7113i && t1Var.s() && this.f7374k.f7093f.f7109e != -9223372036854775807L && this.f7375l < 100);
    }

    public void Q(v0.b0 b0Var, v.c cVar) {
        this.f7378o = cVar;
        x(b0Var);
    }

    public boolean R(v0.b0 b0Var, long j2, long j4) {
        u1 u1Var;
        t1 t1Var = this.f7372i;
        t1 t1Var2 = null;
        while (t1Var != null) {
            u1 u1Var2 = t1Var.f7093f;
            if (t1Var2 != null) {
                u1 k4 = k(b0Var, t1Var2, j2);
                if (k4 != null && e(u1Var2, k4)) {
                    u1Var = k4;
                }
                return !I(t1Var2);
            }
            u1Var = v(b0Var, u1Var2);
            t1Var.f7093f = u1Var.a(u1Var2.f7107c);
            if (!d(u1Var2.f7109e, u1Var.f7109e)) {
                t1Var.C();
                long j5 = u1Var.f7109e;
                return (I(t1Var) || (t1Var == this.f7373j && !t1Var.f7093f.f7110f && ((j4 > Long.MIN_VALUE ? 1 : (j4 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j4 > ((j5 > (-9223372036854775807L) ? 1 : (j5 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : t1Var.B(j5)) ? 1 : (j4 == ((j5 > (-9223372036854775807L) ? 1 : (j5 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : t1Var.B(j5)) ? 0 : -1)) >= 0))) ? false : true;
            }
            t1Var2 = t1Var;
            t1Var = t1Var.k();
        }
        return true;
    }

    public boolean S(v0.b0 b0Var, int i4) {
        this.f7370g = i4;
        return P(b0Var);
    }

    public boolean T(v0.b0 b0Var, boolean z4) {
        this.f7371h = z4;
        return P(b0Var);
    }

    public t1 b() {
        t1 t1Var = this.f7372i;
        if (t1Var == null) {
            return null;
        }
        if (t1Var == this.f7373j) {
            this.f7373j = t1Var.k();
        }
        this.f7372i.v();
        int i4 = this.f7375l - 1;
        this.f7375l = i4;
        if (i4 == 0) {
            this.f7374k = null;
            t1 t1Var2 = this.f7372i;
            this.f7376m = t1Var2.f7089b;
            this.f7377n = t1Var2.f7093f.a.f7060d;
        }
        this.f7372i = this.f7372i.k();
        E();
        return this.f7372i;
    }

    public t1 c() {
        this.f7373j = ((t1) y0.a.i(this.f7373j)).k();
        E();
        return (t1) y0.a.i(this.f7373j);
    }

    public void f() {
        if (this.f7375l == 0) {
            return;
        }
        t1 t1Var = (t1) y0.a.i(this.f7372i);
        this.f7376m = t1Var.f7089b;
        this.f7377n = t1Var.f7093f.a.f7060d;
        while (t1Var != null) {
            t1Var.v();
            t1Var = t1Var.k();
        }
        this.f7372i = null;
        this.f7374k = null;
        this.f7373j = null;
        this.f7375l = 0;
        E();
    }

    public t1 g(u1 u1Var) {
        t1 t1Var = this.f7374k;
        long m4 = t1Var == null ? 1000000000000L : (t1Var.m() + this.f7374k.f7093f.f7109e) - u1Var.f7106b;
        t1 J = J(u1Var);
        if (J == null) {
            J = this.f7368e.a(u1Var, m4);
        } else {
            J.f7093f = u1Var;
            J.z(m4);
        }
        t1 t1Var2 = this.f7374k;
        if (t1Var2 != null) {
            t1Var2.y(J);
        } else {
            this.f7372i = J;
            this.f7373j = J;
        }
        this.f7376m = null;
        this.f7374k = J;
        this.f7375l++;
        E();
        return J;
    }

    public t1 m() {
        return this.f7374k;
    }

    public u1 s(long j2, m2 m2Var) {
        t1 t1Var = this.f7374k;
        return t1Var == null ? i(m2Var) : k(m2Var.a, t1Var, j2);
    }

    public t1 t() {
        return this.f7372i;
    }

    public t1 u() {
        return this.f7373j;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.media3.exoplayer.u1 v(v0.b0 r19, androidx.media3.exoplayer.u1 r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            androidx.media3.exoplayer.source.r$b r3 = r2.a
            boolean r12 = r0.y(r3)
            boolean r13 = r0.A(r1, r3)
            boolean r14 = r0.z(r1, r3, r12)
            androidx.media3.exoplayer.source.r$b r4 = r2.a
            java.lang.Object r4 = r4.a
            v0.b0$b r5 = r0.a
            r1.h(r4, r5)
            boolean r1 = r3.b()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = -1
            if (r1 != 0) goto L35
            int r1 = r3.f7061e
            if (r1 != r6) goto L2e
            goto L35
        L2e:
            v0.b0$b r7 = r0.a
            long r7 = r7.f(r1)
            goto L36
        L35:
            r7 = r4
        L36:
            boolean r1 = r3.b()
            if (r1 == 0) goto L48
            v0.b0$b r1 = r0.a
            int r4 = r3.f7058b
            int r5 = r3.f7059c
            long r4 = r1.b(r4, r5)
        L46:
            r9 = r4
            goto L5c
        L48:
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 == 0) goto L55
            r4 = -9223372036854775808
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 != 0) goto L53
            goto L55
        L53:
            r9 = r7
            goto L5c
        L55:
            v0.b0$b r1 = r0.a
            long r4 = r1.j()
            goto L46
        L5c:
            boolean r1 = r3.b()
            if (r1 == 0) goto L6c
            v0.b0$b r1 = r0.a
            int r4 = r3.f7058b
            boolean r1 = r1.r(r4)
        L6a:
            r11 = r1
            goto L7c
        L6c:
            int r1 = r3.f7061e
            if (r1 == r6) goto L7a
            v0.b0$b r4 = r0.a
            boolean r1 = r4.r(r1)
            if (r1 == 0) goto L7a
            r1 = 1
            goto L6a
        L7a:
            r1 = 0
            goto L6a
        L7c:
            androidx.media3.exoplayer.u1 r15 = new androidx.media3.exoplayer.u1
            long r4 = r2.f7106b
            long r1 = r2.f7107c
            r16 = r1
            r1 = r15
            r2 = r3
            r3 = r4
            r5 = r16
            r1.<init>(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.w1.v(v0.b0, androidx.media3.exoplayer.u1):androidx.media3.exoplayer.u1");
    }

    public void x(v0.b0 b0Var) {
        t1 t1Var;
        if (this.f7378o.a == -9223372036854775807L || (t1Var = this.f7374k) == null) {
            H();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair h4 = h(b0Var, t1Var.f7093f.a.a, 0L);
        if (h4 != null && !b0Var.n(b0Var.h(h4.first, this.a).f13811c, this.f7365b).f()) {
            long N = N(h4.first);
            if (N == -1) {
                N = this.f7369f;
                this.f7369f = 1 + N;
            }
            u1 q4 = q(b0Var, h4.first, ((Long) h4.second).longValue(), N);
            t1 J = J(q4);
            if (J == null) {
                J = this.f7368e.a(q4, (t1Var.m() + t1Var.f7093f.f7109e) - q4.f7106b);
            }
            arrayList.add(J);
        }
        G(arrayList);
    }
}
