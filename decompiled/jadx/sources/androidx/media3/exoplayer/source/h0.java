package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.a;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.source.r;
import b1.h;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import v0.r;

/* loaded from: classes.dex */
public final class h0 extends androidx.media3.exoplayer.source.a {

    /* renamed from: h, reason: collision with root package name */
    private final b1.h f6983h;

    /* renamed from: i, reason: collision with root package name */
    private final a.InterfaceC0050a f6984i;

    /* renamed from: j, reason: collision with root package name */
    private final androidx.media3.common.a f6985j;

    /* renamed from: k, reason: collision with root package name */
    private final long f6986k;

    /* renamed from: l, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f6987l;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f6988m;

    /* renamed from: n, reason: collision with root package name */
    private final v0.b0 f6989n;

    /* renamed from: o, reason: collision with root package name */
    private final v0.r f6990o;

    /* renamed from: p, reason: collision with root package name */
    private b1.n f6991p;

    /* loaded from: classes.dex */
    public static final class b {
        private final a.InterfaceC0050a a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.b f6992b = new androidx.media3.exoplayer.upstream.a();

        /* renamed from: c, reason: collision with root package name */
        private boolean f6993c = true;

        /* renamed from: d, reason: collision with root package name */
        private Object f6994d;

        /* renamed from: e, reason: collision with root package name */
        private String f6995e;

        public b(a.InterfaceC0050a interfaceC0050a) {
            this.a = (a.InterfaceC0050a) y0.a.e(interfaceC0050a);
        }

        public h0 a(r.k kVar, long j2) {
            return new h0(this.f6995e, kVar, this.a, j2, this.f6992b, this.f6993c, this.f6994d);
        }

        public b b(androidx.media3.exoplayer.upstream.b bVar) {
            if (bVar == null) {
                bVar = new androidx.media3.exoplayer.upstream.a();
            }
            this.f6992b = bVar;
            return this;
        }
    }

    private h0(String str, r.k kVar, a.InterfaceC0050a interfaceC0050a, long j2, androidx.media3.exoplayer.upstream.b bVar, boolean z4, Object obj) {
        this.f6984i = interfaceC0050a;
        this.f6986k = j2;
        this.f6987l = bVar;
        this.f6988m = z4;
        v0.r a3 = new r.c().f(Uri.EMPTY).c(kVar.a.toString()).d(ImmutableList.of(kVar)).e(obj).a();
        this.f6990o = a3;
        a.b c02 = new a.b().o0((String) MoreObjects.firstNonNull(kVar.f14094b, "text/x-unknown")).e0(kVar.f14095c).q0(kVar.f14096d).m0(kVar.f14097e).c0(kVar.f14098f);
        String str2 = kVar.f14099g;
        this.f6985j = c02.a0(str2 == null ? str : str2).K();
        this.f6983h = new h.b().i(kVar.a).b(1).a();
        this.f6989n = new n1.v(j2, true, false, false, null, a3);
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void A() {
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, r1.b bVar2, long j2) {
        return new g0(this.f6983h, this.f6984i, this.f6991p, this.f6985j, this.f6986k, this.f6987l, t(bVar), this.f6988m);
    }

    @Override // androidx.media3.exoplayer.source.r
    public v0.r e() {
        return this.f6990o;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        ((g0) qVar).i();
    }

    @Override // androidx.media3.exoplayer.source.r
    public void m() {
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void y(b1.n nVar) {
        this.f6991p = nVar;
        z(this.f6989n);
    }
}
