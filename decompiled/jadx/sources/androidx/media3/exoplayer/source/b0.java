package androidx.media3.exoplayer.source;

import android.os.Looper;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.source.a0;
import androidx.media3.exoplayer.source.b0;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.source.v;
import e1.s3;
import p2.s;
import v0.b0;
import v0.r;
import v1.x;
import y0.n0;

/* loaded from: classes.dex */
public final class b0 extends androidx.media3.exoplayer.source.a implements a0.c {

    /* renamed from: h, reason: collision with root package name */
    private final a.InterfaceC0050a f6893h;

    /* renamed from: i, reason: collision with root package name */
    private final v.a f6894i;

    /* renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.i f6895j;

    /* renamed from: k, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f6896k;

    /* renamed from: l, reason: collision with root package name */
    private final int f6897l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f6898m;

    /* renamed from: n, reason: collision with root package name */
    private long f6899n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f6900o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f6901p;

    /* renamed from: q, reason: collision with root package name */
    private b1.n f6902q;

    /* renamed from: r, reason: collision with root package name */
    private v0.r f6903r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends m {
        a(v0.b0 b0Var) {
            super(b0Var);
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public b0.b g(int i4, b0.b bVar, boolean z4) {
            super.g(i4, bVar, z4);
            bVar.f13814f = true;
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.m, v0.b0
        public b0.c o(int i4, b0.c cVar, long j2) {
            super.o(i4, cVar, j2);
            cVar.f13835k = true;
            return cVar;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements r.a {
        private final a.InterfaceC0050a a;

        /* renamed from: b, reason: collision with root package name */
        private v.a f6905b;

        /* renamed from: c, reason: collision with root package name */
        private i1.o f6906c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f6907d;

        /* renamed from: e, reason: collision with root package name */
        private int f6908e;

        public b(a.InterfaceC0050a interfaceC0050a, v.a aVar) {
            this(interfaceC0050a, aVar, new androidx.media3.exoplayer.drm.g(), new androidx.media3.exoplayer.upstream.a(), 1048576);
        }

        public b(a.InterfaceC0050a interfaceC0050a, v.a aVar, i1.o oVar, androidx.media3.exoplayer.upstream.b bVar, int i4) {
            this.a = interfaceC0050a;
            this.f6905b = aVar;
            this.f6906c = oVar;
            this.f6907d = bVar;
            this.f6908e = i4;
        }

        public b(a.InterfaceC0050a interfaceC0050a, final v1.x xVar) {
            this(interfaceC0050a, new v.a() { // from class: n1.s
                @Override // androidx.media3.exoplayer.source.v.a
                public final androidx.media3.exoplayer.source.v a(s3 s3Var) {
                    androidx.media3.exoplayer.source.v h4;
                    h4 = b0.b.h(x.this, s3Var);
                    return h4;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ v h(v1.x xVar, s3 s3Var) {
            return new n1.b(xVar);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        public /* synthetic */ r.a a(s.a aVar) {
            return n1.l.b(this, aVar);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        public /* synthetic */ r.a b(boolean z4) {
            return n1.l.a(this, z4);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public b0 d(v0.r rVar) {
            y0.a.e(rVar.f13986b);
            return new b0(rVar, this.a, this.f6905b, this.f6906c.a(rVar), this.f6907d, this.f6908e, null);
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public b e(i1.o oVar) {
            this.f6906c = (i1.o) y0.a.f(oVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public b c(androidx.media3.exoplayer.upstream.b bVar) {
            this.f6907d = (androidx.media3.exoplayer.upstream.b) y0.a.f(bVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }
    }

    private b0(v0.r rVar, a.InterfaceC0050a interfaceC0050a, v.a aVar, androidx.media3.exoplayer.drm.i iVar, androidx.media3.exoplayer.upstream.b bVar, int i4) {
        this.f6903r = rVar;
        this.f6893h = interfaceC0050a;
        this.f6894i = aVar;
        this.f6895j = iVar;
        this.f6896k = bVar;
        this.f6897l = i4;
        this.f6898m = true;
        this.f6899n = -9223372036854775807L;
    }

    /* synthetic */ b0(v0.r rVar, a.InterfaceC0050a interfaceC0050a, v.a aVar, androidx.media3.exoplayer.drm.i iVar, androidx.media3.exoplayer.upstream.b bVar, int i4, a aVar2) {
        this(rVar, interfaceC0050a, aVar, iVar, bVar, i4);
    }

    private r.h B() {
        return (r.h) y0.a.e(e().f13986b);
    }

    private void C() {
        v0.b0 vVar = new n1.v(this.f6899n, this.f6900o, false, this.f6901p, null, e());
        if (this.f6898m) {
            vVar = new a(vVar);
        }
        z(vVar);
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void A() {
        this.f6895j.release();
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, r1.b bVar2, long j2) {
        androidx.media3.datasource.a createDataSource = this.f6893h.createDataSource();
        b1.n nVar = this.f6902q;
        if (nVar != null) {
            createDataSource.addTransferListener(nVar);
        }
        r.h B = B();
        return new a0(B.a, createDataSource, this.f6894i.a(w()), this.f6895j, r(bVar), this.f6896k, t(bVar), this, bVar2, B.f14074e, this.f6897l, n0.G0(B.f14078i));
    }

    @Override // androidx.media3.exoplayer.source.r
    public synchronized v0.r e() {
        return this.f6903r;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        ((a0) qVar).X();
    }

    @Override // androidx.media3.exoplayer.source.a0.c
    public void l(long j2, boolean z4, boolean z5) {
        if (j2 == -9223372036854775807L) {
            j2 = this.f6899n;
        }
        if (!this.f6898m && this.f6899n == j2 && this.f6900o == z4 && this.f6901p == z5) {
            return;
        }
        this.f6899n = j2;
        this.f6900o = z4;
        this.f6901p = z5;
        this.f6898m = false;
        C();
    }

    @Override // androidx.media3.exoplayer.source.r
    public void m() {
    }

    @Override // androidx.media3.exoplayer.source.a, androidx.media3.exoplayer.source.r
    public synchronized void p(v0.r rVar) {
        this.f6903r = rVar;
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void y(b1.n nVar) {
        this.f6902q = nVar;
        this.f6895j.a((Looper) y0.a.e(Looper.myLooper()), w());
        this.f6895j.prepare();
        C();
    }
}
