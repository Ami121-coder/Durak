package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.exoplayer.drm.h;
import androidx.media3.exoplayer.source.r;
import androidx.media3.exoplayer.source.s;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import y0.n0;

/* loaded from: classes.dex */
public abstract class c extends androidx.media3.exoplayer.source.a {

    /* renamed from: h, reason: collision with root package name */
    private final HashMap f6909h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    private Handler f6910i;

    /* renamed from: j, reason: collision with root package name */
    private b1.n f6911j;

    /* loaded from: classes.dex */
    private final class a implements s, androidx.media3.exoplayer.drm.h {
        private final Object a;

        /* renamed from: b, reason: collision with root package name */
        private s.a f6912b;

        /* renamed from: c, reason: collision with root package name */
        private h.a f6913c;

        public a(Object obj) {
            this.f6912b = c.this.t(null);
            this.f6913c = c.this.r(null);
            this.a = obj;
        }

        private boolean j(int i4, r.b bVar) {
            r.b bVar2;
            if (bVar != null) {
                bVar2 = c.this.C(this.a, bVar);
                if (bVar2 == null) {
                    return false;
                }
            } else {
                bVar2 = null;
            }
            int E = c.this.E(this.a, i4);
            s.a aVar = this.f6912b;
            if (aVar.a != E || !n0.c(aVar.f7062b, bVar2)) {
                this.f6912b = c.this.s(E, bVar2);
            }
            h.a aVar2 = this.f6913c;
            if (aVar2.a == E && n0.c(aVar2.f6444b, bVar2)) {
                return true;
            }
            this.f6913c = c.this.q(E, bVar2);
            return true;
        }

        private n1.j q(n1.j jVar, r.b bVar) {
            long D = c.this.D(this.a, jVar.f12829f, bVar);
            long D2 = c.this.D(this.a, jVar.f12830g, bVar);
            return (D == jVar.f12829f && D2 == jVar.f12830g) ? jVar : new n1.j(jVar.a, jVar.f12825b, jVar.f12826c, jVar.f12827d, jVar.f12828e, D, D2);
        }

        @Override // androidx.media3.exoplayer.source.s
        public void A(int i4, r.b bVar, n1.i iVar, n1.j jVar, IOException iOException, boolean z4) {
            if (j(i4, bVar)) {
                this.f6912b.x(iVar, q(jVar, bVar), iOException, z4);
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void B(int i4, r.b bVar, n1.i iVar, n1.j jVar) {
            if (j(i4, bVar)) {
                this.f6912b.r(iVar, q(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void G(int i4, r.b bVar) {
            if (j(i4, bVar)) {
                this.f6913c.h();
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void J(int i4, r.b bVar, int i5) {
            if (j(i4, bVar)) {
                this.f6913c.k(i5);
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public /* synthetic */ void K(int i4, r.b bVar) {
            i1.e.a(this, i4, bVar);
        }

        @Override // androidx.media3.exoplayer.source.s
        public void L(int i4, r.b bVar, n1.j jVar) {
            if (j(i4, bVar)) {
                this.f6912b.i(q(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void M(int i4, r.b bVar, n1.i iVar, n1.j jVar) {
            if (j(i4, bVar)) {
                this.f6912b.A(iVar, q(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void N(int i4, r.b bVar) {
            if (j(i4, bVar)) {
                this.f6913c.i();
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void O(int i4, r.b bVar, Exception exc) {
            if (j(i4, bVar)) {
                this.f6913c.l(exc);
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void Q(int i4, r.b bVar) {
            if (j(i4, bVar)) {
                this.f6913c.j();
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void R(int i4, r.b bVar, n1.j jVar) {
            if (j(i4, bVar)) {
                this.f6912b.D(q(jVar, bVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void W(int i4, r.b bVar) {
            if (j(i4, bVar)) {
                this.f6913c.m();
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void y(int i4, r.b bVar, n1.i iVar, n1.j jVar) {
            if (j(i4, bVar)) {
                this.f6912b.u(iVar, q(jVar, bVar));
            }
        }
    }

    /* loaded from: classes.dex */
    private static final class b {
        public final r a;

        /* renamed from: b, reason: collision with root package name */
        public final r.c f6915b;

        /* renamed from: c, reason: collision with root package name */
        public final a f6916c;

        public b(r rVar, r.c cVar, a aVar) {
            this.a = rVar;
            this.f6915b = cVar;
            this.f6916c = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.a
    public void A() {
        for (b bVar : this.f6909h.values()) {
            bVar.a.j(bVar.f6915b);
            bVar.a.c(bVar.f6916c);
            bVar.a.g(bVar.f6916c);
        }
        this.f6909h.clear();
    }

    protected abstract r.b C(Object obj, r.b bVar);

    protected long D(Object obj, long j2, r.b bVar) {
        return j2;
    }

    protected int E(Object obj, int i4) {
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public abstract void F(Object obj, r rVar, v0.b0 b0Var);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void H(Object obj, r rVar) {
        y0.a.a(!this.f6909h.containsKey(obj));
        r.c cVar = new n1.c(this, obj);
        a aVar = new a(obj);
        this.f6909h.put(obj, new b(rVar, cVar, aVar));
        rVar.b((Handler) y0.a.e(this.f6910i), aVar);
        rVar.f((Handler) y0.a.e(this.f6910i), aVar);
        rVar.a(cVar, this.f6911j, w());
        if (x()) {
            return;
        }
        rVar.k(cVar);
    }

    @Override // androidx.media3.exoplayer.source.r
    public void m() {
        Iterator it = this.f6909h.values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).a.m();
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void u() {
        for (b bVar : this.f6909h.values()) {
            bVar.a.k(bVar.f6915b);
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void v() {
        for (b bVar : this.f6909h.values()) {
            bVar.a.i(bVar.f6915b);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.a
    public void y(b1.n nVar) {
        this.f6911j = nVar;
        this.f6910i = n0.z();
    }
}
