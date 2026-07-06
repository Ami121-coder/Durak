package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.l2;
import androidx.media3.exoplayer.source.r;
import e1.s3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import n1.u;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l2 {
    private final s3 a;

    /* renamed from: e, reason: collision with root package name */
    private final d f6489e;

    /* renamed from: h, reason: collision with root package name */
    private final e1.a f6492h;

    /* renamed from: i, reason: collision with root package name */
    private final y0.j f6493i;

    /* renamed from: k, reason: collision with root package name */
    private boolean f6495k;

    /* renamed from: l, reason: collision with root package name */
    private b1.n f6496l;

    /* renamed from: j, reason: collision with root package name */
    private n1.u f6494j = new u.a(0);

    /* renamed from: c, reason: collision with root package name */
    private final IdentityHashMap f6487c = new IdentityHashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Map f6488d = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final List f6486b = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f6490f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private final Set f6491g = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class a implements androidx.media3.exoplayer.source.s, androidx.media3.exoplayer.drm.h {
        private final c a;

        public a(c cVar) {
            this.a = cVar;
        }

        private Pair V(int i4, r.b bVar) {
            r.b bVar2 = null;
            if (bVar != null) {
                r.b n4 = l2.n(this.a, bVar);
                if (n4 == null) {
                    return null;
                }
                bVar2 = n4;
            }
            return Pair.create(Integer.valueOf(l2.s(this.a, i4)), bVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void X(Pair pair, n1.j jVar) {
            l2.this.f6492h.L(((Integer) pair.first).intValue(), (r.b) pair.second, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Y(Pair pair) {
            l2.this.f6492h.G(((Integer) pair.first).intValue(), (r.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Z(Pair pair) {
            l2.this.f6492h.N(((Integer) pair.first).intValue(), (r.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a0(Pair pair) {
            l2.this.f6492h.Q(((Integer) pair.first).intValue(), (r.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b0(Pair pair, int i4) {
            l2.this.f6492h.J(((Integer) pair.first).intValue(), (r.b) pair.second, i4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c0(Pair pair, Exception exc) {
            l2.this.f6492h.O(((Integer) pair.first).intValue(), (r.b) pair.second, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d0(Pair pair) {
            l2.this.f6492h.W(((Integer) pair.first).intValue(), (r.b) pair.second);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e0(Pair pair, n1.i iVar, n1.j jVar) {
            l2.this.f6492h.B(((Integer) pair.first).intValue(), (r.b) pair.second, iVar, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f0(Pair pair, n1.i iVar, n1.j jVar) {
            l2.this.f6492h.y(((Integer) pair.first).intValue(), (r.b) pair.second, iVar, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g0(Pair pair, n1.i iVar, n1.j jVar, IOException iOException, boolean z4) {
            l2.this.f6492h.A(((Integer) pair.first).intValue(), (r.b) pair.second, iVar, jVar, iOException, z4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h0(Pair pair, n1.i iVar, n1.j jVar) {
            l2.this.f6492h.M(((Integer) pair.first).intValue(), (r.b) pair.second, iVar, jVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void i0(Pair pair, n1.j jVar) {
            l2.this.f6492h.R(((Integer) pair.first).intValue(), (r.b) y0.a.e((r.b) pair.second), jVar);
        }

        @Override // androidx.media3.exoplayer.source.s
        public void A(int i4, r.b bVar, final n1.i iVar, final n1.j jVar, final IOException iOException, final boolean z4) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.i2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.g0(V, iVar, jVar, iOException, z4);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void B(int i4, r.b bVar, final n1.i iVar, final n1.j jVar) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.z1
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.e0(V, iVar, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void G(int i4, r.b bVar) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.b2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.Y(V);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void J(int i4, r.b bVar, final int i5) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.h2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.b0(V, i5);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public /* synthetic */ void K(int i4, r.b bVar) {
            i1.e.a(this, i4, bVar);
        }

        @Override // androidx.media3.exoplayer.source.s
        public void L(int i4, r.b bVar, final n1.j jVar) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.e2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.X(V, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void M(int i4, r.b bVar, final n1.i iVar, final n1.j jVar) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.d2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.h0(V, iVar, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void N(int i4, r.b bVar) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.k2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.Z(V);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void O(int i4, r.b bVar, final Exception exc) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.c2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.c0(V, exc);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void Q(int i4, r.b bVar) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.a2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.a0(V);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void R(int i4, r.b bVar, final n1.j jVar) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.j2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.i0(V, jVar);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.drm.h
        public void W(int i4, r.b bVar) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.f2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.d0(V);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.source.s
        public void y(int i4, r.b bVar, final n1.i iVar, final n1.j jVar) {
            final Pair V = V(i4, bVar);
            if (V != null) {
                l2.this.f6493i.f(new Runnable() { // from class: androidx.media3.exoplayer.g2
                    @Override // java.lang.Runnable
                    public final void run() {
                        l2.a.this.f0(V, iVar, jVar);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {
        public final androidx.media3.exoplayer.source.r a;

        /* renamed from: b, reason: collision with root package name */
        public final r.c f6498b;

        /* renamed from: c, reason: collision with root package name */
        public final a f6499c;

        public b(androidx.media3.exoplayer.source.r rVar, r.c cVar, a aVar) {
            this.a = rVar;
            this.f6498b = cVar;
            this.f6499c = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c implements x1 {
        public final androidx.media3.exoplayer.source.p a;

        /* renamed from: d, reason: collision with root package name */
        public int f6502d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f6503e;

        /* renamed from: c, reason: collision with root package name */
        public final List f6501c = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public final Object f6500b = new Object();

        public c(androidx.media3.exoplayer.source.r rVar, boolean z4) {
            this.a = new androidx.media3.exoplayer.source.p(rVar, z4);
        }

        @Override // androidx.media3.exoplayer.x1
        public v0.b0 a() {
            return this.a.V();
        }

        public void b(int i4) {
            this.f6502d = i4;
            this.f6503e = false;
            this.f6501c.clear();
        }

        @Override // androidx.media3.exoplayer.x1
        public Object getUid() {
            return this.f6500b;
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void c();
    }

    public l2(d dVar, e1.a aVar, y0.j jVar, s3 s3Var) {
        this.a = s3Var;
        this.f6489e = dVar;
        this.f6492h = aVar;
        this.f6493i = jVar;
    }

    private void B(int i4, int i5) {
        for (int i6 = i5 - 1; i6 >= i4; i6--) {
            c cVar = (c) this.f6486b.remove(i6);
            this.f6488d.remove(cVar.f6500b);
            g(i6, -cVar.a.V().p());
            cVar.f6503e = true;
            if (this.f6495k) {
                v(cVar);
            }
        }
    }

    private void g(int i4, int i5) {
        while (i4 < this.f6486b.size()) {
            ((c) this.f6486b.get(i4)).f6502d += i5;
            i4++;
        }
    }

    private void j(c cVar) {
        b bVar = (b) this.f6490f.get(cVar);
        if (bVar != null) {
            bVar.a.k(bVar.f6498b);
        }
    }

    private void k() {
        Iterator it = this.f6491g.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f6501c.isEmpty()) {
                j(cVar);
                it.remove();
            }
        }
    }

    private void l(c cVar) {
        this.f6491g.add(cVar);
        b bVar = (b) this.f6490f.get(cVar);
        if (bVar != null) {
            bVar.a.i(bVar.f6498b);
        }
    }

    private static Object m(Object obj) {
        return androidx.media3.exoplayer.a.v(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r.b n(c cVar, r.b bVar) {
        for (int i4 = 0; i4 < cVar.f6501c.size(); i4++) {
            if (((r.b) cVar.f6501c.get(i4)).f7060d == bVar.f7060d) {
                return bVar.a(p(cVar, bVar.a));
            }
        }
        return null;
    }

    private static Object o(Object obj) {
        return androidx.media3.exoplayer.a.w(obj);
    }

    private static Object p(c cVar, Object obj) {
        return androidx.media3.exoplayer.a.y(cVar.f6500b, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int s(c cVar, int i4) {
        return i4 + cVar.f6502d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(androidx.media3.exoplayer.source.r rVar, v0.b0 b0Var) {
        this.f6489e.c();
    }

    private void v(c cVar) {
        if (cVar.f6503e && cVar.f6501c.isEmpty()) {
            b bVar = (b) y0.a.e((b) this.f6490f.remove(cVar));
            bVar.a.j(bVar.f6498b);
            bVar.a.c(bVar.f6499c);
            bVar.a.g(bVar.f6499c);
            this.f6491g.remove(cVar);
        }
    }

    private void x(c cVar) {
        androidx.media3.exoplayer.source.p pVar = cVar.a;
        r.c cVar2 = new r.c() { // from class: androidx.media3.exoplayer.y1
            @Override // androidx.media3.exoplayer.source.r.c
            public final void a(androidx.media3.exoplayer.source.r rVar, v0.b0 b0Var) {
                l2.this.u(rVar, b0Var);
            }
        };
        a aVar = new a(cVar);
        this.f6490f.put(cVar, new b(pVar, cVar2, aVar));
        pVar.b(y0.n0.B(), aVar);
        pVar.f(y0.n0.B(), aVar);
        pVar.a(cVar2, this.f6496l, this.a);
    }

    public v0.b0 A(int i4, int i5, n1.u uVar) {
        y0.a.a(i4 >= 0 && i4 <= i5 && i5 <= r());
        this.f6494j = uVar;
        B(i4, i5);
        return i();
    }

    public v0.b0 C(List list, n1.u uVar) {
        B(0, this.f6486b.size());
        return f(this.f6486b.size(), list, uVar);
    }

    public v0.b0 D(n1.u uVar) {
        int r4 = r();
        if (uVar.getLength() != r4) {
            uVar = uVar.e().g(0, r4);
        }
        this.f6494j = uVar;
        return i();
    }

    public v0.b0 E(int i4, int i5, List list) {
        y0.a.a(i4 >= 0 && i4 <= i5 && i5 <= r());
        y0.a.a(list.size() == i5 - i4);
        for (int i6 = i4; i6 < i5; i6++) {
            ((c) this.f6486b.get(i6)).a.p((v0.r) list.get(i6 - i4));
        }
        return i();
    }

    public v0.b0 f(int i4, List list, n1.u uVar) {
        if (!list.isEmpty()) {
            this.f6494j = uVar;
            for (int i5 = i4; i5 < list.size() + i4; i5++) {
                c cVar = (c) list.get(i5 - i4);
                if (i5 > 0) {
                    c cVar2 = (c) this.f6486b.get(i5 - 1);
                    cVar.b(cVar2.f6502d + cVar2.a.V().p());
                } else {
                    cVar.b(0);
                }
                g(i5, cVar.a.V().p());
                this.f6486b.add(i5, cVar);
                this.f6488d.put(cVar.f6500b, cVar);
                if (this.f6495k) {
                    x(cVar);
                    if (this.f6487c.isEmpty()) {
                        this.f6491g.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public androidx.media3.exoplayer.source.q h(r.b bVar, r1.b bVar2, long j2) {
        Object o2 = o(bVar.a);
        r.b a3 = bVar.a(m(bVar.a));
        c cVar = (c) y0.a.e((c) this.f6488d.get(o2));
        l(cVar);
        cVar.f6501c.add(a3);
        androidx.media3.exoplayer.source.o d3 = cVar.a.d(a3, bVar2, j2);
        this.f6487c.put(d3, cVar);
        k();
        return d3;
    }

    public v0.b0 i() {
        if (this.f6486b.isEmpty()) {
            return v0.b0.a;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < this.f6486b.size(); i5++) {
            c cVar = (c) this.f6486b.get(i5);
            cVar.f6502d = i4;
            i4 += cVar.a.V().p();
        }
        return new o2(this.f6486b, this.f6494j);
    }

    public n1.u q() {
        return this.f6494j;
    }

    public int r() {
        return this.f6486b.size();
    }

    public boolean t() {
        return this.f6495k;
    }

    public void w(b1.n nVar) {
        y0.a.g(!this.f6495k);
        this.f6496l = nVar;
        for (int i4 = 0; i4 < this.f6486b.size(); i4++) {
            c cVar = (c) this.f6486b.get(i4);
            x(cVar);
            this.f6491g.add(cVar);
        }
        this.f6495k = true;
    }

    public void y() {
        for (b bVar : this.f6490f.values()) {
            try {
                bVar.a.j(bVar.f6498b);
            } catch (RuntimeException e4) {
                y0.n.d("MediaSourceList", "Failed to release child source.", e4);
            }
            bVar.a.c(bVar.f6499c);
            bVar.a.g(bVar.f6499c);
        }
        this.f6490f.clear();
        this.f6491g.clear();
        this.f6495k = false;
    }

    public void z(androidx.media3.exoplayer.source.q qVar) {
        c cVar = (c) y0.a.e((c) this.f6487c.remove(qVar));
        cVar.a.h(qVar);
        cVar.f6501c.remove(((androidx.media3.exoplayer.source.o) qVar).f7037b);
        if (!this.f6487c.isEmpty()) {
            k();
        }
        v(cVar);
    }
}
