package androidx.media3.exoplayer.source;

import android.content.Context;
import androidx.media3.common.a;
import androidx.media3.datasource.a;
import androidx.media3.datasource.b;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.source.b0;
import androidx.media3.exoplayer.source.h0;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.l;
import androidx.media3.exoplayer.source.r;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p2.s;
import v0.r;
import v1.l0;
import v1.m0;
import v1.s0;
import y0.n0;

/* loaded from: classes.dex */
public final class i implements r.a {
    private final a a;

    /* renamed from: b, reason: collision with root package name */
    private a.InterfaceC0050a f6996b;

    /* renamed from: c, reason: collision with root package name */
    private s.a f6997c;

    /* renamed from: d, reason: collision with root package name */
    private r.a f6998d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.media3.exoplayer.upstream.b f6999e;

    /* renamed from: f, reason: collision with root package name */
    private long f7000f;

    /* renamed from: g, reason: collision with root package name */
    private long f7001g;

    /* renamed from: h, reason: collision with root package name */
    private long f7002h;

    /* renamed from: i, reason: collision with root package name */
    private float f7003i;

    /* renamed from: j, reason: collision with root package name */
    private float f7004j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7005k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        private final v1.x a;

        /* renamed from: d, reason: collision with root package name */
        private a.InterfaceC0050a f7008d;

        /* renamed from: f, reason: collision with root package name */
        private s.a f7010f;

        /* renamed from: g, reason: collision with root package name */
        private i1.o f7011g;

        /* renamed from: h, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f7012h;

        /* renamed from: b, reason: collision with root package name */
        private final Map f7006b = new HashMap();

        /* renamed from: c, reason: collision with root package name */
        private final Map f7007c = new HashMap();

        /* renamed from: e, reason: collision with root package name */
        private boolean f7009e = true;

        public a(v1.x xVar, s.a aVar) {
            this.a = xVar;
            this.f7010f = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ r.a k(a.InterfaceC0050a interfaceC0050a) {
            return new b0.b(interfaceC0050a, this.a);
        }

        private Supplier l(int i4) {
            Supplier supplier;
            Supplier supplier2;
            Supplier supplier3 = (Supplier) this.f7006b.get(Integer.valueOf(i4));
            if (supplier3 != null) {
                return supplier3;
            }
            final a.InterfaceC0050a interfaceC0050a = (a.InterfaceC0050a) y0.a.e(this.f7008d);
            if (i4 == 0) {
                final Class asSubclass = DashMediaSource.Factory.class.asSubclass(r.a.class);
                supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.d
                    public final Object get() {
                        r.a h4;
                        h4 = i.h(asSubclass, interfaceC0050a);
                        return h4;
                    }
                };
            } else if (i4 == 1) {
                final Class<? extends U> asSubclass2 = Class.forName("androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(r.a.class);
                supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.e
                    public final Object get() {
                        r.a h4;
                        h4 = i.h(asSubclass2, interfaceC0050a);
                        return h4;
                    }
                };
            } else {
                if (i4 != 2) {
                    if (i4 == 3) {
                        final Class<? extends U> asSubclass3 = Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(r.a.class);
                        supplier2 = new Supplier() { // from class: androidx.media3.exoplayer.source.g
                            public final Object get() {
                                r.a g4;
                                g4 = i.g(asSubclass3);
                                return g4;
                            }
                        };
                    } else {
                        if (i4 != 4) {
                            throw new IllegalArgumentException("Unrecognized contentType: " + i4);
                        }
                        supplier2 = new Supplier() { // from class: androidx.media3.exoplayer.source.h
                            public final Object get() {
                                r.a k4;
                                k4 = i.a.this.k(interfaceC0050a);
                                return k4;
                            }
                        };
                    }
                    this.f7006b.put(Integer.valueOf(i4), supplier2);
                    return supplier2;
                }
                final Class<? extends U> asSubclass4 = Class.forName("androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(r.a.class);
                supplier = new Supplier() { // from class: androidx.media3.exoplayer.source.f
                    public final Object get() {
                        r.a h4;
                        h4 = i.h(asSubclass4, interfaceC0050a);
                        return h4;
                    }
                };
            }
            supplier2 = supplier;
            this.f7006b.put(Integer.valueOf(i4), supplier2);
            return supplier2;
        }

        public r.a f(int i4) {
            r.a aVar = (r.a) this.f7007c.get(Integer.valueOf(i4));
            if (aVar != null) {
                return aVar;
            }
            r.a aVar2 = (r.a) l(i4).get();
            i1.o oVar = this.f7011g;
            if (oVar != null) {
                aVar2.e(oVar);
            }
            androidx.media3.exoplayer.upstream.b bVar = this.f7012h;
            if (bVar != null) {
                aVar2.c(bVar);
            }
            aVar2.a(this.f7010f);
            aVar2.b(this.f7009e);
            this.f7007c.put(Integer.valueOf(i4), aVar2);
            return aVar2;
        }

        public void m(a.InterfaceC0050a interfaceC0050a) {
            if (interfaceC0050a != this.f7008d) {
                this.f7008d = interfaceC0050a;
                this.f7006b.clear();
                this.f7007c.clear();
            }
        }

        public void n(i1.o oVar) {
            this.f7011g = oVar;
            Iterator it = this.f7007c.values().iterator();
            while (it.hasNext()) {
                ((r.a) it.next()).e(oVar);
            }
        }

        public void o(int i4) {
            v1.m mVar = this.a;
            if (mVar instanceof v1.m) {
                mVar.i(i4);
            }
        }

        public void p(androidx.media3.exoplayer.upstream.b bVar) {
            this.f7012h = bVar;
            Iterator it = this.f7007c.values().iterator();
            while (it.hasNext()) {
                ((r.a) it.next()).c(bVar);
            }
        }

        public void q(boolean z4) {
            this.f7009e = z4;
            this.a.b(z4);
            Iterator it = this.f7007c.values().iterator();
            while (it.hasNext()) {
                ((r.a) it.next()).b(z4);
            }
        }

        public void r(s.a aVar) {
            this.f7010f = aVar;
            this.a.a(aVar);
            Iterator it = this.f7007c.values().iterator();
            while (it.hasNext()) {
                ((r.a) it.next()).a(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b implements v1.r {
        private final androidx.media3.common.a a;

        public b(androidx.media3.common.a aVar) {
            this.a = aVar;
        }

        @Override // v1.r
        public void b(v1.t tVar) {
            s0 d3 = tVar.d(0, 3);
            tVar.e(new m0.b(-9223372036854775807L));
            tVar.i();
            d3.b(this.a.a().o0("text/x-unknown").O(this.a.f5726n).K());
        }

        @Override // v1.r
        public boolean c(v1.s sVar) {
            return true;
        }

        @Override // v1.r
        public int e(v1.s sVar, l0 l0Var) {
            return sVar.a(Integer.MAX_VALUE) == -1 ? -1 : 0;
        }

        @Override // v1.r
        public /* synthetic */ v1.r f() {
            return v1.q.b(this);
        }

        @Override // v1.r
        public /* synthetic */ List i() {
            return v1.q.a(this);
        }

        @Override // v1.r
        public void release() {
        }

        @Override // v1.r
        public void seek(long j2, long j4) {
        }
    }

    public i(Context context, v1.x xVar) {
        this(new b.a(context), xVar);
    }

    public i(a.InterfaceC0050a interfaceC0050a) {
        this(interfaceC0050a, (v1.x) new v1.m());
    }

    public i(a.InterfaceC0050a interfaceC0050a, v1.x xVar) {
        this.f6996b = interfaceC0050a;
        p2.h hVar = new p2.h();
        this.f6997c = hVar;
        a aVar = new a(xVar, hVar);
        this.a = aVar;
        aVar.m(interfaceC0050a);
        this.f7000f = -9223372036854775807L;
        this.f7001g = -9223372036854775807L;
        this.f7002h = -9223372036854775807L;
        this.f7003i = -3.4028235E38f;
        this.f7004j = -3.4028235E38f;
        this.f7005k = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ r.a g(Class cls) {
        return m(cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ r.a h(Class cls, a.InterfaceC0050a interfaceC0050a) {
        return n(cls, interfaceC0050a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ v1.r[] j(androidx.media3.common.a aVar) {
        return new v1.r[]{this.f6997c.a(aVar) ? new p2.n(this.f6997c.c(aVar), aVar) : new b(aVar)};
    }

    private static r k(v0.r rVar, r rVar2) {
        r.d dVar = rVar.f13990f;
        if (dVar.f14013b == 0 && dVar.f14015d == Long.MIN_VALUE && !dVar.f14017f) {
            return rVar2;
        }
        r.d dVar2 = rVar.f13990f;
        return new ClippingMediaSource(rVar2, dVar2.f14013b, dVar2.f14015d, !dVar2.f14018g, dVar2.f14016e, dVar2.f14017f);
    }

    private r l(v0.r rVar, r rVar2) {
        y0.a.e(rVar.f13986b);
        rVar.f13986b.getClass();
        return rVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r.a m(Class cls) {
        try {
            return (r.a) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e4) {
            throw new IllegalStateException(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r.a n(Class cls, a.InterfaceC0050a interfaceC0050a) {
        try {
            return (r.a) cls.getConstructor(a.InterfaceC0050a.class).newInstance(interfaceC0050a);
        } catch (Exception e4) {
            throw new IllegalStateException(e4);
        }
    }

    @Override // androidx.media3.exoplayer.source.r.a
    public r d(v0.r rVar) {
        y0.a.e(rVar.f13986b);
        String scheme = rVar.f13986b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            return ((r.a) y0.a.e(this.f6998d)).d(rVar);
        }
        if (Objects.equals(rVar.f13986b.f14071b, "application/x-image-uri")) {
            long G0 = n0.G0(rVar.f13986b.f14078i);
            androidx.appcompat.app.b0.a(y0.a.e(null));
            return new l.b(G0, null).d(rVar);
        }
        r.h hVar = rVar.f13986b;
        int r0 = n0.r0(hVar.a, hVar.f14071b);
        if (rVar.f13986b.f14078i != -9223372036854775807L) {
            this.a.o(1);
        }
        try {
            r.a f4 = this.a.f(r0);
            r.g.a a3 = rVar.f13988d.a();
            if (rVar.f13988d.a == -9223372036854775807L) {
                a3.k(this.f7000f);
            }
            if (rVar.f13988d.f14057d == -3.4028235E38f) {
                a3.j(this.f7003i);
            }
            if (rVar.f13988d.f14058e == -3.4028235E38f) {
                a3.h(this.f7004j);
            }
            if (rVar.f13988d.f14055b == -9223372036854775807L) {
                a3.i(this.f7001g);
            }
            if (rVar.f13988d.f14056c == -9223372036854775807L) {
                a3.g(this.f7002h);
            }
            r.g f5 = a3.f();
            if (!f5.equals(rVar.f13988d)) {
                rVar = rVar.a().b(f5).a();
            }
            r d3 = f4.d(rVar);
            ImmutableList immutableList = ((r.h) n0.h(rVar.f13986b)).f14075f;
            if (!immutableList.isEmpty()) {
                r[] rVarArr = new r[immutableList.size() + 1];
                rVarArr[0] = d3;
                for (int i4 = 0; i4 < immutableList.size(); i4++) {
                    if (this.f7005k) {
                        b0.b bVar = new b0.b(this.f6996b, (v1.x) new n1.g(this, new a.b().o0(((r.k) immutableList.get(i4)).f14094b).e0(((r.k) immutableList.get(i4)).f14095c).q0(((r.k) immutableList.get(i4)).f14096d).m0(((r.k) immutableList.get(i4)).f14097e).c0(((r.k) immutableList.get(i4)).f14098f).a0(((r.k) immutableList.get(i4)).f14099g).K()));
                        androidx.media3.exoplayer.upstream.b bVar2 = this.f6999e;
                        if (bVar2 != null) {
                            bVar.c(bVar2);
                        }
                        rVarArr[i4 + 1] = bVar.d(v0.r.b(((r.k) immutableList.get(i4)).a.toString()));
                    } else {
                        h0.b bVar3 = new h0.b(this.f6996b);
                        androidx.media3.exoplayer.upstream.b bVar4 = this.f6999e;
                        if (bVar4 != null) {
                            bVar3.b(bVar4);
                        }
                        rVarArr[i4 + 1] = bVar3.a((r.k) immutableList.get(i4), -9223372036854775807L);
                    }
                }
                d3 = new MergingMediaSource(rVarArr);
            }
            return l(rVar, k(rVar, d3));
        } catch (ClassNotFoundException e4) {
            throw new IllegalStateException(e4);
        }
    }

    @Override // androidx.media3.exoplayer.source.r.a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public i b(boolean z4) {
        this.f7005k = z4;
        this.a.q(z4);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.r.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public i e(i1.o oVar) {
        this.a.n((i1.o) y0.a.f(oVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    @Override // androidx.media3.exoplayer.source.r.a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public i c(androidx.media3.exoplayer.upstream.b bVar) {
        this.f6999e = (androidx.media3.exoplayer.upstream.b) y0.a.f(bVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.a.p(bVar);
        return this;
    }

    @Override // androidx.media3.exoplayer.source.r.a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public i a(s.a aVar) {
        this.f6997c = (s.a) y0.a.e(aVar);
        this.a.r(aVar);
        return this;
    }
}
