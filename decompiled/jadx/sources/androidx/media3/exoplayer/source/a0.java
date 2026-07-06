package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.h;
import androidx.media3.exoplayer.n1;
import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.e0;
import androidx.media3.exoplayer.source.n;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.source.s;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import androidx.media3.exoplayer.v2;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import b1.h;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import v1.l0;
import v1.m0;
import v1.s0;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a0 implements q, v1.t, Loader.b, Loader.f, e0.d {
    private static final Map P = D();
    private static final androidx.media3.common.a Q = new a.b().a0("icy").o0("application/x-icy").K();
    private f A;
    private m0 B;
    private long C;
    private boolean D;
    private boolean F;
    private boolean G;
    private int H;
    private boolean I;
    private long J;
    private boolean L;
    private int M;
    private boolean N;
    private boolean O;

    /* renamed from: b, reason: collision with root package name */
    private final Uri f6838b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.media3.datasource.a f6839c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.i f6840d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f6841e;

    /* renamed from: f, reason: collision with root package name */
    private final s.a f6842f;

    /* renamed from: g, reason: collision with root package name */
    private final h.a f6843g;

    /* renamed from: h, reason: collision with root package name */
    private final c f6844h;

    /* renamed from: i, reason: collision with root package name */
    private final r1.b f6845i;

    /* renamed from: j, reason: collision with root package name */
    private final String f6846j;

    /* renamed from: k, reason: collision with root package name */
    private final long f6847k;

    /* renamed from: l, reason: collision with root package name */
    private final long f6848l;

    /* renamed from: n, reason: collision with root package name */
    private final v f6850n;

    /* renamed from: s, reason: collision with root package name */
    private q.a f6855s;

    /* renamed from: t, reason: collision with root package name */
    private IcyHeaders f6856t;

    /* renamed from: w, reason: collision with root package name */
    private boolean f6859w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f6860x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f6861y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f6862z;

    /* renamed from: m, reason: collision with root package name */
    private final Loader f6849m = new Loader("ProgressiveMediaPeriod");

    /* renamed from: o, reason: collision with root package name */
    private final y0.g f6851o = new y0.g();

    /* renamed from: p, reason: collision with root package name */
    private final Runnable f6852p = new Runnable() { // from class: androidx.media3.exoplayer.source.x
        @Override // java.lang.Runnable
        public final void run() {
            a0.this.M();
        }
    };

    /* renamed from: q, reason: collision with root package name */
    private final Runnable f6853q = new Runnable() { // from class: androidx.media3.exoplayer.source.y
        @Override // java.lang.Runnable
        public final void run() {
            a0.this.J();
        }
    };

    /* renamed from: r, reason: collision with root package name */
    private final Handler f6854r = n0.z();

    /* renamed from: v, reason: collision with root package name */
    private e[] f6858v = new e[0];

    /* renamed from: u, reason: collision with root package name */
    private e0[] f6857u = new e0[0];
    private long K = -9223372036854775807L;
    private int E = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends v1.d0 {
        a(m0 m0Var) {
            super(m0Var);
        }

        @Override // v1.d0, v1.m0
        public long k() {
            return a0.this.C;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class b implements Loader.e, n.a {

        /* renamed from: b, reason: collision with root package name */
        private final Uri f6864b;

        /* renamed from: c, reason: collision with root package name */
        private final b1.l f6865c;

        /* renamed from: d, reason: collision with root package name */
        private final v f6866d;

        /* renamed from: e, reason: collision with root package name */
        private final v1.t f6867e;

        /* renamed from: f, reason: collision with root package name */
        private final y0.g f6868f;

        /* renamed from: h, reason: collision with root package name */
        private volatile boolean f6870h;

        /* renamed from: j, reason: collision with root package name */
        private long f6872j;

        /* renamed from: l, reason: collision with root package name */
        private s0 f6874l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f6875m;

        /* renamed from: g, reason: collision with root package name */
        private final l0 f6869g = new l0();

        /* renamed from: i, reason: collision with root package name */
        private boolean f6871i = true;
        private final long a = n1.i.a();

        /* renamed from: k, reason: collision with root package name */
        private b1.h f6873k = h(0);

        public b(Uri uri, androidx.media3.datasource.a aVar, v vVar, v1.t tVar, y0.g gVar) {
            this.f6864b = uri;
            this.f6865c = new b1.l(aVar);
            this.f6866d = vVar;
            this.f6867e = tVar;
            this.f6868f = gVar;
        }

        private b1.h h(long j2) {
            return new h.b().i(this.f6864b).h(j2).f(a0.this.f6846j).b(6).e(a0.P).a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(long j2, long j4) {
            this.f6869g.a = j2;
            this.f6872j = j4;
            this.f6871i = true;
            this.f6875m = false;
        }

        @Override // androidx.media3.exoplayer.source.n.a
        public void a(y0.b0 b0Var) {
            long max = !this.f6875m ? this.f6872j : Math.max(a0.this.F(true), this.f6872j);
            int a = b0Var.a();
            s0 s0Var = (s0) y0.a.e(this.f6874l);
            s0Var.e(b0Var, a);
            s0Var.a(max, 1, a, 0, null);
            this.f6875m = true;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void b() {
            this.f6870h = true;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void load() {
            int i4 = 0;
            while (i4 == 0 && !this.f6870h) {
                try {
                    long j2 = this.f6869g.a;
                    b1.h h4 = h(j2);
                    this.f6873k = h4;
                    long open = this.f6865c.open(h4);
                    if (this.f6870h) {
                        if (i4 != 1 && this.f6866d.c() != -1) {
                            this.f6869g.a = this.f6866d.c();
                        }
                        b1.g.a(this.f6865c);
                        return;
                    }
                    if (open != -1) {
                        open += j2;
                        a0.this.R();
                    }
                    long j4 = open;
                    a0.this.f6856t = IcyHeaders.a(this.f6865c.getResponseHeaders());
                    v0.i iVar = this.f6865c;
                    if (a0.this.f6856t != null && a0.this.f6856t.f7510g != -1) {
                        iVar = new n(this.f6865c, a0.this.f6856t.f7510g, this);
                        s0 G = a0.this.G();
                        this.f6874l = G;
                        G.b(a0.Q);
                    }
                    long j5 = j2;
                    this.f6866d.b(iVar, this.f6864b, this.f6865c.getResponseHeaders(), j2, j4, this.f6867e);
                    if (a0.this.f6856t != null) {
                        this.f6866d.a();
                    }
                    if (this.f6871i) {
                        this.f6866d.seek(j5, this.f6872j);
                        this.f6871i = false;
                    }
                    while (true) {
                        long j6 = j5;
                        while (i4 == 0 && !this.f6870h) {
                            try {
                                this.f6868f.a();
                                i4 = this.f6866d.d(this.f6869g);
                                j5 = this.f6866d.c();
                                if (j5 > a0.this.f6847k + j6) {
                                    break;
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                        this.f6868f.c();
                        a0.this.f6854r.post(a0.this.f6853q);
                    }
                    if (i4 == 1) {
                        i4 = 0;
                    } else if (this.f6866d.c() != -1) {
                        this.f6869g.a = this.f6866d.c();
                    }
                    b1.g.a(this.f6865c);
                } catch (Throwable th) {
                    if (i4 != 1 && this.f6866d.c() != -1) {
                        this.f6869g.a = this.f6866d.c();
                    }
                    b1.g.a(this.f6865c);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface c {
        void l(long j2, boolean z4, boolean z5);
    }

    /* loaded from: classes.dex */
    private final class d implements n1.t {

        /* renamed from: b, reason: collision with root package name */
        private final int f6877b;

        public d(int i4) {
            this.f6877b = i4;
        }

        @Override // n1.t
        public void a() {
            a0.this.Q(this.f6877b);
        }

        @Override // n1.t
        public int d(long j2) {
            return a0.this.a0(this.f6877b, j2);
        }

        @Override // n1.t
        public int e(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4) {
            return a0.this.W(this.f6877b, n1Var, decoderInputBuffer, i4);
        }

        @Override // n1.t
        public boolean isReady() {
            return a0.this.I(this.f6877b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f6879b;

        public e(int i4, boolean z4) {
            this.a = i4;
            this.f6879b = z4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.a == eVar.a && this.f6879b == eVar.f6879b;
        }

        public int hashCode() {
            return (this.a * 31) + (this.f6879b ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class f {
        public final n1.y a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean[] f6880b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean[] f6881c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean[] f6882d;

        public f(n1.y yVar, boolean[] zArr) {
            this.a = yVar;
            this.f6880b = zArr;
            int i4 = yVar.a;
            this.f6881c = new boolean[i4];
            this.f6882d = new boolean[i4];
        }
    }

    public a0(Uri uri, androidx.media3.datasource.a aVar, v vVar, androidx.media3.exoplayer.drm.i iVar, h.a aVar2, androidx.media3.exoplayer.upstream.b bVar, s.a aVar3, c cVar, r1.b bVar2, String str, int i4, long j2) {
        this.f6838b = uri;
        this.f6839c = aVar;
        this.f6840d = iVar;
        this.f6843g = aVar2;
        this.f6841e = bVar;
        this.f6842f = aVar3;
        this.f6844h = cVar;
        this.f6845i = bVar2;
        this.f6846j = str;
        this.f6847k = i4;
        this.f6850n = vVar;
        this.f6848l = j2;
    }

    private void B() {
        y0.a.g(this.f6860x);
        y0.a.e(this.A);
        y0.a.e(this.B);
    }

    private boolean C(b bVar, int i4) {
        m0 m0Var;
        if (this.I || !((m0Var = this.B) == null || m0Var.k() == -9223372036854775807L)) {
            this.M = i4;
            return true;
        }
        if (this.f6860x && !c0()) {
            this.L = true;
            return false;
        }
        this.G = this.f6860x;
        this.J = 0L;
        this.M = 0;
        for (e0 e0Var : this.f6857u) {
            e0Var.V();
        }
        bVar.i(0L, 0L);
        return true;
    }

    private static Map D() {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(hashMap);
    }

    private int E() {
        int i4 = 0;
        for (e0 e0Var : this.f6857u) {
            i4 += e0Var.H();
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long F(boolean z4) {
        long j2 = Long.MIN_VALUE;
        for (int i4 = 0; i4 < this.f6857u.length; i4++) {
            if (z4 || ((f) y0.a.e(this.A)).f6881c[i4]) {
                j2 = Math.max(j2, this.f6857u[i4].A());
            }
        }
        return j2;
    }

    private boolean H() {
        return this.K != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        if (this.O) {
            return;
        }
        ((q.a) y0.a.e(this.f6855s)).e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        this.I = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M() {
        if (this.O || this.f6860x || !this.f6859w || this.B == null) {
            return;
        }
        for (e0 e0Var : this.f6857u) {
            if (e0Var.G() == null) {
                return;
            }
        }
        this.f6851o.c();
        int length = this.f6857u.length;
        v0.c0[] c0VarArr = new v0.c0[length];
        boolean[] zArr = new boolean[length];
        for (int i4 = 0; i4 < length; i4++) {
            androidx.media3.common.a aVar = (androidx.media3.common.a) y0.a.e(this.f6857u[i4].G());
            String str = aVar.f5726n;
            boolean m4 = v0.u.m(str);
            boolean z4 = m4 || v0.u.q(str);
            zArr[i4] = z4;
            this.f6861y = z4 | this.f6861y;
            this.f6862z = this.f6848l != -9223372036854775807L && length == 1 && v0.u.n(str);
            IcyHeaders icyHeaders = this.f6856t;
            if (icyHeaders != null) {
                if (m4 || this.f6858v[i4].f6879b) {
                    Metadata metadata = aVar.f5723k;
                    aVar = aVar.a().h0(metadata == null ? new Metadata(icyHeaders) : metadata.a(icyHeaders)).K();
                }
                if (m4 && aVar.f5719g == -1 && aVar.f5720h == -1 && icyHeaders.f7505b != -1) {
                    aVar = aVar.a().M(icyHeaders.f7505b).K();
                }
            }
            c0VarArr[i4] = new v0.c0(Integer.toString(i4), aVar.b(this.f6840d.c(aVar)));
        }
        this.A = new f(new n1.y(c0VarArr), zArr);
        if (this.f6862z && this.C == -9223372036854775807L) {
            this.C = this.f6848l;
            this.B = new a(this.B);
        }
        this.f6844h.l(this.C, this.B.h(), this.D);
        this.f6860x = true;
        ((q.a) y0.a.e(this.f6855s)).d(this);
    }

    private void N(int i4) {
        B();
        f fVar = this.A;
        boolean[] zArr = fVar.f6882d;
        if (zArr[i4]) {
            return;
        }
        androidx.media3.common.a a3 = fVar.a.b(i4).a(0);
        this.f6842f.h(v0.u.i(a3.f5726n), a3, 0, null, this.J);
        zArr[i4] = true;
    }

    private void O(int i4) {
        B();
        boolean[] zArr = this.A.f6880b;
        if (this.L && zArr[i4]) {
            if (this.f6857u[i4].L(false)) {
                return;
            }
            this.K = 0L;
            this.L = false;
            this.G = true;
            this.J = 0L;
            this.M = 0;
            for (e0 e0Var : this.f6857u) {
                e0Var.V();
            }
            ((q.a) y0.a.e(this.f6855s)).e(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        this.f6854r.post(new Runnable() { // from class: androidx.media3.exoplayer.source.w
            @Override // java.lang.Runnable
            public final void run() {
                a0.this.K();
            }
        });
    }

    private s0 V(e eVar) {
        int length = this.f6857u.length;
        for (int i4 = 0; i4 < length; i4++) {
            if (eVar.equals(this.f6858v[i4])) {
                return this.f6857u[i4];
            }
        }
        if (this.f6859w) {
            y0.n.h("ProgressiveMediaPeriod", "Extractor added new track (id=" + eVar.a + ") after finishing tracks.");
            return new v1.n();
        }
        e0 k4 = e0.k(this.f6845i, this.f6840d, this.f6843g);
        k4.d0(this);
        int i5 = length + 1;
        e[] eVarArr = (e[]) Arrays.copyOf(this.f6858v, i5);
        eVarArr[length] = eVar;
        this.f6858v = (e[]) n0.i(eVarArr);
        e0[] e0VarArr = (e0[]) Arrays.copyOf(this.f6857u, i5);
        e0VarArr[length] = k4;
        this.f6857u = (e0[]) n0.i(e0VarArr);
        return k4;
    }

    private boolean Y(boolean[] zArr, long j2) {
        int length = this.f6857u.length;
        for (int i4 = 0; i4 < length; i4++) {
            e0 e0Var = this.f6857u[i4];
            if (!(this.f6862z ? e0Var.Y(e0Var.y()) : e0Var.Z(j2, false)) && (zArr[i4] || !this.f6861y)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void L(m0 m0Var) {
        this.B = this.f6856t == null ? m0Var : new m0.b(-9223372036854775807L);
        this.C = m0Var.k();
        boolean z4 = !this.I && m0Var.k() == -9223372036854775807L;
        this.D = z4;
        this.E = z4 ? 7 : 1;
        if (this.f6860x) {
            this.f6844h.l(this.C, m0Var.h(), this.D);
        } else {
            M();
        }
    }

    private void b0() {
        b bVar = new b(this.f6838b, this.f6839c, this.f6850n, this, this.f6851o);
        if (this.f6860x) {
            y0.a.g(H());
            long j2 = this.C;
            if (j2 != -9223372036854775807L && this.K > j2) {
                this.N = true;
                this.K = -9223372036854775807L;
                return;
            }
            bVar.i(((m0) y0.a.e(this.B)).d(this.K).a.f14244b, this.K);
            for (e0 e0Var : this.f6857u) {
                e0Var.b0(this.K);
            }
            this.K = -9223372036854775807L;
        }
        this.M = E();
        this.f6842f.z(new n1.i(bVar.a, bVar.f6873k, this.f6849m.n(bVar, this, this.f6841e.b(this.E))), 1, -1, null, 0, null, bVar.f6872j, this.C);
    }

    private boolean c0() {
        return this.G || H();
    }

    s0 G() {
        return V(new e(0, true));
    }

    boolean I(int i4) {
        return !c0() && this.f6857u[i4].L(this.N);
    }

    void P() {
        this.f6849m.k(this.f6841e.b(this.E));
    }

    void Q(int i4) {
        this.f6857u[i4].O();
        P();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* renamed from: S, reason: merged with bridge method [inline-methods] */
    public void l(b bVar, long j2, long j4, boolean z4) {
        b1.l lVar = bVar.f6865c;
        n1.i iVar = new n1.i(bVar.a, bVar.f6873k, lVar.l(), lVar.m(), j2, j4, lVar.k());
        this.f6841e.c(bVar.a);
        this.f6842f.q(iVar, 1, -1, null, 0, null, bVar.f6872j, this.C);
        if (z4) {
            return;
        }
        for (e0 e0Var : this.f6857u) {
            e0Var.V();
        }
        if (this.H > 0) {
            ((q.a) y0.a.e(this.f6855s)).e(this);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public void k(b bVar, long j2, long j4) {
        m0 m0Var;
        if (this.C == -9223372036854775807L && (m0Var = this.B) != null) {
            boolean h4 = m0Var.h();
            long F = F(true);
            long j5 = F == Long.MIN_VALUE ? 0L : F + 10000;
            this.C = j5;
            this.f6844h.l(j5, h4, this.D);
        }
        b1.l lVar = bVar.f6865c;
        n1.i iVar = new n1.i(bVar.a, bVar.f6873k, lVar.l(), lVar.m(), j2, j4, lVar.k());
        this.f6841e.c(bVar.a);
        this.f6842f.t(iVar, 1, -1, null, 0, null, bVar.f6872j, this.C);
        this.N = true;
        ((q.a) y0.a.e(this.f6855s)).e(this);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Loader.c f(b bVar, long j2, long j4, IOException iOException, int i4) {
        Loader.c h4;
        b1.l lVar = bVar.f6865c;
        n1.i iVar = new n1.i(bVar.a, bVar.f6873k, lVar.l(), lVar.m(), j2, j4, lVar.k());
        long a3 = this.f6841e.a(new b.c(iVar, new n1.j(1, -1, null, 0, null, n0.j1(bVar.f6872j), n0.j1(this.C)), iOException, i4));
        if (a3 == -9223372036854775807L) {
            h4 = Loader.f7117g;
        } else {
            int E = E();
            h4 = C(bVar, E) ? Loader.h(E > this.M, a3) : Loader.f7116f;
        }
        boolean c2 = h4.c();
        this.f6842f.v(iVar, 1, -1, null, 0, null, bVar.f6872j, this.C, iOException, !c2);
        if (!c2) {
            this.f6841e.c(bVar.a);
        }
        return h4;
    }

    int W(int i4, n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i5) {
        if (c0()) {
            return -3;
        }
        N(i4);
        int S = this.f6857u[i4].S(n1Var, decoderInputBuffer, i5, this.N);
        if (S == -3) {
            O(i4);
        }
        return S;
    }

    public void X() {
        if (this.f6860x) {
            for (e0 e0Var : this.f6857u) {
                e0Var.R();
            }
        }
        this.f6849m.m(this);
        this.f6854r.removeCallbacksAndMessages(null);
        this.f6855s = null;
        this.O = true;
    }

    @Override // androidx.media3.exoplayer.source.e0.d
    public void a(androidx.media3.common.a aVar) {
        this.f6854r.post(this.f6852p);
    }

    int a0(int i4, long j2) {
        if (c0()) {
            return 0;
        }
        N(i4);
        e0 e0Var = this.f6857u[i4];
        int F = e0Var.F(j2, this.N);
        e0Var.e0(F);
        if (F == 0) {
            O(i4);
        }
        return F;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean b(q1 q1Var) {
        if (this.N || this.f6849m.i() || this.L) {
            return false;
        }
        if (this.f6860x && this.H == 0) {
            return false;
        }
        boolean e4 = this.f6851o.e();
        if (this.f6849m.j()) {
            return e4;
        }
        b0();
        return true;
    }

    @Override // androidx.media3.exoplayer.source.q
    public long c(long j2, v2 v2Var) {
        B();
        if (!this.B.h()) {
            return 0L;
        }
        m0.a d3 = this.B.d(j2);
        return v2Var.a(j2, d3.a.a, d3.f14241b.a);
    }

    @Override // v1.t
    public s0 d(int i4, int i5) {
        return V(new e(i4, false));
    }

    @Override // androidx.media3.exoplayer.source.q
    public void discardBuffer(long j2, boolean z4) {
        if (this.f6862z) {
            return;
        }
        B();
        if (H()) {
            return;
        }
        boolean[] zArr = this.A.f6881c;
        int length = this.f6857u.length;
        for (int i4 = 0; i4 < length; i4++) {
            this.f6857u[i4].q(j2, z4, zArr[i4]);
        }
    }

    @Override // v1.t
    public void e(final m0 m0Var) {
        this.f6854r.post(new Runnable() { // from class: androidx.media3.exoplayer.source.z
            @Override // java.lang.Runnable
            public final void run() {
                a0.this.L(m0Var);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.q
    public long g(q1.y[] yVarArr, boolean[] zArr, n1.t[] tVarArr, boolean[] zArr2, long j2) {
        q1.y yVar;
        B();
        f fVar = this.A;
        n1.y yVar2 = fVar.a;
        boolean[] zArr3 = fVar.f6881c;
        int i4 = this.H;
        int i5 = 0;
        for (int i6 = 0; i6 < yVarArr.length; i6++) {
            n1.t tVar = tVarArr[i6];
            if (tVar != null && (yVarArr[i6] == null || !zArr[i6])) {
                int i7 = ((d) tVar).f6877b;
                y0.a.g(zArr3[i7]);
                this.H--;
                zArr3[i7] = false;
                tVarArr[i6] = null;
            }
        }
        boolean z4 = !this.F ? j2 == 0 || this.f6862z : i4 != 0;
        for (int i8 = 0; i8 < yVarArr.length; i8++) {
            if (tVarArr[i8] == null && (yVar = yVarArr[i8]) != null) {
                y0.a.g(yVar.length() == 1);
                y0.a.g(yVar.f(0) == 0);
                int d3 = yVar2.d(yVar.l());
                y0.a.g(!zArr3[d3]);
                this.H++;
                zArr3[d3] = true;
                tVarArr[i8] = new d(d3);
                zArr2[i8] = true;
                if (!z4) {
                    e0 e0Var = this.f6857u[d3];
                    z4 = (e0Var.D() == 0 || e0Var.Z(j2, true)) ? false : true;
                }
            }
        }
        if (this.H == 0) {
            this.L = false;
            this.G = false;
            if (this.f6849m.j()) {
                e0[] e0VarArr = this.f6857u;
                int length = e0VarArr.length;
                while (i5 < length) {
                    e0VarArr[i5].r();
                    i5++;
                }
                this.f6849m.f();
            } else {
                this.N = false;
                e0[] e0VarArr2 = this.f6857u;
                int length2 = e0VarArr2.length;
                while (i5 < length2) {
                    e0VarArr2[i5].V();
                    i5++;
                }
            }
        } else if (z4) {
            j2 = seekToUs(j2);
            while (i5 < tVarArr.length) {
                if (tVarArr[i5] != null) {
                    zArr2[i5] = true;
                }
                i5++;
            }
        }
        this.F = true;
        return j2;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getBufferedPositionUs() {
        long j2;
        B();
        if (this.N || this.H == 0) {
            return Long.MIN_VALUE;
        }
        if (H()) {
            return this.K;
        }
        if (this.f6861y) {
            int length = this.f6857u.length;
            j2 = Long.MAX_VALUE;
            for (int i4 = 0; i4 < length; i4++) {
                f fVar = this.A;
                if (fVar.f6880b[i4] && fVar.f6881c[i4] && !this.f6857u[i4].K()) {
                    j2 = Math.min(j2, this.f6857u[i4].A());
                }
            }
        } else {
            j2 = Long.MAX_VALUE;
        }
        if (j2 == Long.MAX_VALUE) {
            j2 = F(false);
        }
        return j2 == Long.MIN_VALUE ? this.J : j2;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public long getNextLoadPositionUs() {
        return getBufferedPositionUs();
    }

    @Override // androidx.media3.exoplayer.source.q
    public n1.y getTrackGroups() {
        B();
        return this.A.a;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.f
    public void h() {
        for (e0 e0Var : this.f6857u) {
            e0Var.T();
        }
        this.f6850n.release();
    }

    @Override // v1.t
    public void i() {
        this.f6859w = true;
        this.f6854r.post(this.f6852p);
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public boolean isLoading() {
        return this.f6849m.j() && this.f6851o.d();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void j(q.a aVar, long j2) {
        this.f6855s = aVar;
        this.f6851o.e();
        b0();
    }

    @Override // androidx.media3.exoplayer.source.q
    public void maybeThrowPrepareError() {
        P();
        if (this.N && !this.f6860x) {
            throw ParserException.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public long readDiscontinuity() {
        if (!this.G) {
            return -9223372036854775807L;
        }
        if (!this.N && E() <= this.M) {
            return -9223372036854775807L;
        }
        this.G = false;
        return this.J;
    }

    @Override // androidx.media3.exoplayer.source.q, androidx.media3.exoplayer.source.f0
    public void reevaluateBuffer(long j2) {
    }

    @Override // androidx.media3.exoplayer.source.q
    public long seekToUs(long j2) {
        B();
        boolean[] zArr = this.A.f6880b;
        if (!this.B.h()) {
            j2 = 0;
        }
        int i4 = 0;
        this.G = false;
        this.J = j2;
        if (H()) {
            this.K = j2;
            return j2;
        }
        if (this.E != 7 && ((this.N || this.f6849m.j()) && Y(zArr, j2))) {
            return j2;
        }
        this.L = false;
        this.K = j2;
        this.N = false;
        if (this.f6849m.j()) {
            e0[] e0VarArr = this.f6857u;
            int length = e0VarArr.length;
            while (i4 < length) {
                e0VarArr[i4].r();
                i4++;
            }
            this.f6849m.f();
        } else {
            this.f6849m.g();
            e0[] e0VarArr2 = this.f6857u;
            int length2 = e0VarArr2.length;
            while (i4 < length2) {
                e0VarArr2[i4].V();
                i4++;
            }
        }
        return j2;
    }
}
