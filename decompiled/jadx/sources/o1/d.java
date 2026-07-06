package o1;

import android.util.SparseArray;
import androidx.media3.common.a;
import e1.s3;
import java.util.List;
import java.util.Objects;
import o1.f;
import p2.s;
import v0.u;
import v1.l0;
import v1.m0;
import v1.r;
import v1.r0;
import v1.s0;
import v1.t;
import y0.b0;
import y0.g0;
import y0.n0;

/* loaded from: classes.dex */
public final class d implements t, f {

    /* renamed from: k, reason: collision with root package name */
    public static final b f12942k = new b();

    /* renamed from: l, reason: collision with root package name */
    private static final l0 f12943l = new l0();

    /* renamed from: b, reason: collision with root package name */
    private final r f12944b;

    /* renamed from: c, reason: collision with root package name */
    private final int f12945c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.media3.common.a f12946d;

    /* renamed from: e, reason: collision with root package name */
    private final SparseArray f12947e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    private boolean f12948f;

    /* renamed from: g, reason: collision with root package name */
    private f.b f12949g;

    /* renamed from: h, reason: collision with root package name */
    private long f12950h;

    /* renamed from: i, reason: collision with root package name */
    private m0 f12951i;

    /* renamed from: j, reason: collision with root package name */
    private androidx.media3.common.a[] f12952j;

    /* loaded from: classes.dex */
    private static final class a implements s0 {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final int f12953b;

        /* renamed from: c, reason: collision with root package name */
        private final androidx.media3.common.a f12954c;

        /* renamed from: d, reason: collision with root package name */
        private final v1.n f12955d = new v1.n();

        /* renamed from: e, reason: collision with root package name */
        public androidx.media3.common.a f12956e;

        /* renamed from: f, reason: collision with root package name */
        private s0 f12957f;

        /* renamed from: g, reason: collision with root package name */
        private long f12958g;

        public a(int i4, int i5, androidx.media3.common.a aVar) {
            this.a = i4;
            this.f12953b = i5;
            this.f12954c = aVar;
        }

        @Override // v1.s0
        public void a(long j2, int i4, int i5, int i6, s0.a aVar) {
            long j4 = this.f12958g;
            if (j4 != -9223372036854775807L && j2 >= j4) {
                this.f12957f = this.f12955d;
            }
            ((s0) n0.h(this.f12957f)).a(j2, i4, i5, i6, aVar);
        }

        @Override // v1.s0
        public void b(androidx.media3.common.a aVar) {
            androidx.media3.common.a aVar2 = this.f12954c;
            if (aVar2 != null) {
                aVar = aVar.h(aVar2);
            }
            this.f12956e = aVar;
            ((s0) n0.h(this.f12957f)).b(this.f12956e);
        }

        @Override // v1.s0
        public void c(b0 b0Var, int i4, int i5) {
            ((s0) n0.h(this.f12957f)).e(b0Var, i4);
        }

        @Override // v1.s0
        public /* synthetic */ int d(v0.i iVar, int i4, boolean z4) {
            return r0.a(this, iVar, i4, z4);
        }

        @Override // v1.s0
        public /* synthetic */ void e(b0 b0Var, int i4) {
            r0.b(this, b0Var, i4);
        }

        @Override // v1.s0
        public int f(v0.i iVar, int i4, boolean z4, int i5) {
            return ((s0) n0.h(this.f12957f)).d(iVar, i4, z4);
        }

        public void g(f.b bVar, long j2) {
            if (bVar == null) {
                this.f12957f = this.f12955d;
                return;
            }
            this.f12958g = j2;
            s0 d3 = bVar.d(this.a, this.f12953b);
            this.f12957f = d3;
            androidx.media3.common.a aVar = this.f12956e;
            if (aVar != null) {
                d3.b(aVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements f.a {
        private s.a a = new p2.h();

        /* renamed from: b, reason: collision with root package name */
        private boolean f12959b;

        @Override // o1.f.a
        public androidx.media3.common.a c(androidx.media3.common.a aVar) {
            String str;
            if (!this.f12959b || !this.a.a(aVar)) {
                return aVar;
            }
            a.b S = aVar.a().o0("application/x-media3-cues").S(this.a.b(aVar));
            StringBuilder sb = new StringBuilder();
            sb.append(aVar.f5726n);
            if (aVar.f5722j != null) {
                str = " " + aVar.f5722j;
            } else {
                str = "";
            }
            sb.append(str);
            return S.O(sb.toString()).s0(Long.MAX_VALUE).K();
        }

        @Override // o1.f.a
        public f d(int i4, androidx.media3.common.a aVar, boolean z4, List list, s0 s0Var, s3 s3Var) {
            p2.n hVar;
            String str = aVar.f5725m;
            if (!u.p(str)) {
                if (u.o(str)) {
                    hVar = new k2.e(this.a, this.f12959b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    hVar = new d2.a(1);
                } else if (Objects.equals(str, "image/png")) {
                    hVar = new o2.a();
                } else {
                    int i5 = z4 ? 4 : 0;
                    if (!this.f12959b) {
                        i5 |= 32;
                    }
                    hVar = new m2.h(this.a, i5, (g0) null, (m2.s) null, list, s0Var);
                }
            } else {
                if (!this.f12959b) {
                    return null;
                }
                hVar = new p2.n(this.a.c(aVar), aVar);
            }
            if (this.f12959b && !u.p(str) && !(hVar.f() instanceof m2.h) && !(hVar.f() instanceof k2.e)) {
                hVar = new p2.t(hVar, this.a);
            }
            return new d(hVar, i4, aVar);
        }

        @Override // o1.f.a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public b b(boolean z4) {
            this.f12959b = z4;
            return this;
        }

        @Override // o1.f.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public b a(s.a aVar) {
            this.a = (s.a) y0.a.e(aVar);
            return this;
        }
    }

    public d(r rVar, int i4, androidx.media3.common.a aVar) {
        this.f12944b = rVar;
        this.f12945c = i4;
        this.f12946d = aVar;
    }

    @Override // o1.f
    public boolean a(v1.s sVar) {
        int e4 = this.f12944b.e(sVar, f12943l);
        y0.a.g(e4 != 1);
        return e4 == 0;
    }

    @Override // o1.f
    public v1.h b() {
        m0 m0Var = this.f12951i;
        if (m0Var instanceof v1.h) {
            return (v1.h) m0Var;
        }
        return null;
    }

    @Override // o1.f
    public androidx.media3.common.a[] c() {
        return this.f12952j;
    }

    @Override // v1.t
    public s0 d(int i4, int i5) {
        a aVar = (a) this.f12947e.get(i4);
        if (aVar == null) {
            y0.a.g(this.f12952j == null);
            aVar = new a(i4, i5, i5 == this.f12945c ? this.f12946d : null);
            aVar.g(this.f12949g, this.f12950h);
            this.f12947e.put(i4, aVar);
        }
        return aVar;
    }

    @Override // v1.t
    public void e(m0 m0Var) {
        this.f12951i = m0Var;
    }

    @Override // o1.f
    public void f(f.b bVar, long j2, long j4) {
        this.f12949g = bVar;
        this.f12950h = j4;
        if (!this.f12948f) {
            this.f12944b.b(this);
            if (j2 != -9223372036854775807L) {
                this.f12944b.seek(0L, j2);
            }
            this.f12948f = true;
            return;
        }
        r rVar = this.f12944b;
        if (j2 == -9223372036854775807L) {
            j2 = 0;
        }
        rVar.seek(0L, j2);
        for (int i4 = 0; i4 < this.f12947e.size(); i4++) {
            ((a) this.f12947e.valueAt(i4)).g(bVar, j4);
        }
    }

    @Override // v1.t
    public void i() {
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[this.f12947e.size()];
        for (int i4 = 0; i4 < this.f12947e.size(); i4++) {
            aVarArr[i4] = (androidx.media3.common.a) y0.a.i(((a) this.f12947e.valueAt(i4)).f12956e);
        }
        this.f12952j = aVarArr;
    }

    @Override // o1.f
    public void release() {
        this.f12944b.release();
    }
}
