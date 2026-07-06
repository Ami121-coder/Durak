package androidx.media3.extractor.flv;

import java.util.List;
import v1.l0;
import v1.m0;
import v1.q;
import v1.r;
import v1.s;
import v1.t;
import v1.x;
import y0.b0;

/* loaded from: classes.dex */
public final class b implements r {

    /* renamed from: q, reason: collision with root package name */
    public static final x f7460q = new b2.a();

    /* renamed from: f, reason: collision with root package name */
    private t f7465f;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7467h;

    /* renamed from: i, reason: collision with root package name */
    private long f7468i;

    /* renamed from: j, reason: collision with root package name */
    private int f7469j;

    /* renamed from: k, reason: collision with root package name */
    private int f7470k;

    /* renamed from: l, reason: collision with root package name */
    private int f7471l;

    /* renamed from: m, reason: collision with root package name */
    private long f7472m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f7473n;

    /* renamed from: o, reason: collision with root package name */
    private a f7474o;

    /* renamed from: p, reason: collision with root package name */
    private d f7475p;
    private final b0 a = new b0(4);

    /* renamed from: b, reason: collision with root package name */
    private final b0 f7461b = new b0(9);

    /* renamed from: c, reason: collision with root package name */
    private final b0 f7462c = new b0(11);

    /* renamed from: d, reason: collision with root package name */
    private final b0 f7463d = new b0();

    /* renamed from: e, reason: collision with root package name */
    private final c f7464e = new c();

    /* renamed from: g, reason: collision with root package name */
    private int f7466g = 1;

    private void d() {
        if (this.f7473n) {
            return;
        }
        this.f7465f.e(new m0.b(-9223372036854775807L));
        this.f7473n = true;
    }

    private long g() {
        if (this.f7467h) {
            return this.f7468i + this.f7472m;
        }
        if (this.f7464e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f7472m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r[] h() {
        return new r[]{new b()};
    }

    private b0 j(s sVar) {
        if (this.f7471l > this.f7463d.b()) {
            b0 b0Var = this.f7463d;
            b0Var.S(new byte[Math.max(b0Var.b() * 2, this.f7471l)], 0);
        } else {
            this.f7463d.U(0);
        }
        this.f7463d.T(this.f7471l);
        sVar.readFully(this.f7463d.e(), 0, this.f7471l);
        return this.f7463d;
    }

    private boolean k(s sVar) {
        if (!sVar.d(this.f7461b.e(), 0, 9, true)) {
            return false;
        }
        this.f7461b.U(0);
        this.f7461b.V(4);
        int H = this.f7461b.H();
        boolean z4 = (H & 4) != 0;
        boolean z5 = (H & 1) != 0;
        if (z4 && this.f7474o == null) {
            this.f7474o = new a(this.f7465f.d(8, 1));
        }
        if (z5 && this.f7475p == null) {
            this.f7475p = new d(this.f7465f.d(9, 2));
        }
        this.f7465f.i();
        this.f7469j = this.f7461b.q() - 5;
        this.f7466g = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean l(v1.s r10) {
        /*
            r9 = this;
            long r0 = r9.g()
            int r2 = r9.f7470k
            r3 = 8
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 1
            if (r2 != r3) goto L23
            androidx.media3.extractor.flv.a r3 = r9.f7474o
            if (r3 == 0) goto L23
            r9.d()
            androidx.media3.extractor.flv.a r2 = r9.f7474o
            y0.b0 r10 = r9.j(r10)
            boolean r10 = r2.a(r10, r0)
        L21:
            r0 = r6
            goto L75
        L23:
            r3 = 9
            if (r2 != r3) goto L39
            androidx.media3.extractor.flv.d r3 = r9.f7475p
            if (r3 == 0) goto L39
            r9.d()
            androidx.media3.extractor.flv.d r2 = r9.f7475p
            y0.b0 r10 = r9.j(r10)
            boolean r10 = r2.a(r10, r0)
            goto L21
        L39:
            r3 = 18
            if (r2 != r3) goto L6e
            boolean r2 = r9.f7473n
            if (r2 != 0) goto L6e
            androidx.media3.extractor.flv.c r2 = r9.f7464e
            y0.b0 r10 = r9.j(r10)
            boolean r10 = r2.a(r10, r0)
            androidx.media3.extractor.flv.c r0 = r9.f7464e
            long r0 = r0.d()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L21
            v1.t r2 = r9.f7465f
            v1.h0 r3 = new v1.h0
            androidx.media3.extractor.flv.c r7 = r9.f7464e
            long[] r7 = r7.e()
            androidx.media3.extractor.flv.c r8 = r9.f7464e
            long[] r8 = r8.f()
            r3.<init>(r7, r8, r0)
            r2.e(r3)
            r9.f7473n = r6
            goto L21
        L6e:
            int r0 = r9.f7471l
            r10.h(r0)
            r10 = 0
            r0 = r10
        L75:
            boolean r1 = r9.f7467h
            if (r1 != 0) goto L8f
            if (r10 == 0) goto L8f
            r9.f7467h = r6
            androidx.media3.extractor.flv.c r10 = r9.f7464e
            long r1 = r10.d()
            int r10 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r10 != 0) goto L8b
            long r1 = r9.f7472m
            long r1 = -r1
            goto L8d
        L8b:
            r1 = 0
        L8d:
            r9.f7468i = r1
        L8f:
            r10 = 4
            r9.f7469j = r10
            r10 = 2
            r9.f7466g = r10
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.flv.b.l(v1.s):boolean");
    }

    private boolean m(s sVar) {
        if (!sVar.d(this.f7462c.e(), 0, 11, true)) {
            return false;
        }
        this.f7462c.U(0);
        this.f7470k = this.f7462c.H();
        this.f7471l = this.f7462c.K();
        this.f7472m = this.f7462c.K();
        this.f7472m = ((this.f7462c.H() << 24) | this.f7472m) * 1000;
        this.f7462c.V(3);
        this.f7466g = 4;
        return true;
    }

    private void n(s sVar) {
        sVar.h(this.f7469j);
        this.f7469j = 0;
        this.f7466g = 3;
    }

    @Override // v1.r
    public void b(t tVar) {
        this.f7465f = tVar;
    }

    @Override // v1.r
    public boolean c(s sVar) {
        sVar.j(this.a.e(), 0, 3);
        this.a.U(0);
        if (this.a.K() != 4607062) {
            return false;
        }
        sVar.j(this.a.e(), 0, 2);
        this.a.U(0);
        if ((this.a.N() & 250) != 0) {
            return false;
        }
        sVar.j(this.a.e(), 0, 4);
        this.a.U(0);
        int q4 = this.a.q();
        sVar.c();
        sVar.f(q4);
        sVar.j(this.a.e(), 0, 4);
        this.a.U(0);
        return this.a.q() == 0;
    }

    @Override // v1.r
    public int e(s sVar, l0 l0Var) {
        y0.a.i(this.f7465f);
        while (true) {
            int i4 = this.f7466g;
            if (i4 != 1) {
                if (i4 == 2) {
                    n(sVar);
                } else if (i4 != 3) {
                    if (i4 != 4) {
                        throw new IllegalStateException();
                    }
                    if (l(sVar)) {
                        return 0;
                    }
                } else if (!m(sVar)) {
                    return -1;
                }
            } else if (!k(sVar)) {
                return -1;
            }
        }
    }

    @Override // v1.r
    public /* synthetic */ r f() {
        return q.b(this);
    }

    @Override // v1.r
    public /* synthetic */ List i() {
        return q.a(this);
    }

    @Override // v1.r
    public void release() {
    }

    @Override // v1.r
    public void seek(long j2, long j4) {
        if (j2 == 0) {
            this.f7466g = 1;
            this.f7467h = false;
        } else {
            this.f7466g = 3;
        }
        this.f7469j = 0;
    }
}
