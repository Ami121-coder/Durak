package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.r;
import p2.s;
import v0.r;

/* loaded from: classes.dex */
public final class l extends androidx.media3.exoplayer.source.a {

    /* renamed from: h, reason: collision with root package name */
    private final long f7030h;

    /* renamed from: i, reason: collision with root package name */
    private v0.r f7031i;

    /* loaded from: classes.dex */
    public static final class b implements r.a {
        private final long a;

        public b(long j2, j jVar) {
            this.a = j2;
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
        public r.a c(androidx.media3.exoplayer.upstream.b bVar) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        public r.a e(i1.o oVar) {
            return this;
        }

        @Override // androidx.media3.exoplayer.source.r.a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public l d(v0.r rVar) {
            return new l(rVar, this.a, null);
        }
    }

    private l(v0.r rVar, long j2, j jVar) {
        this.f7031i = rVar;
        this.f7030h = j2;
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void A() {
    }

    @Override // androidx.media3.exoplayer.source.r
    public q d(r.b bVar, r1.b bVar2, long j2) {
        v0.r e4 = e();
        y0.a.e(e4.f13986b);
        y0.a.f(e4.f13986b.f14071b, "Externally loaded mediaItems require a MIME type.");
        r.h hVar = e4.f13986b;
        return new k(hVar.a, hVar.f14071b, null);
    }

    @Override // androidx.media3.exoplayer.source.r
    public synchronized v0.r e() {
        return this.f7031i;
    }

    @Override // androidx.media3.exoplayer.source.r
    public void h(q qVar) {
        ((k) qVar).h();
    }

    @Override // androidx.media3.exoplayer.source.r
    public void m() {
    }

    @Override // androidx.media3.exoplayer.source.a, androidx.media3.exoplayer.source.r
    public synchronized void p(v0.r rVar) {
        this.f7031i = rVar;
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void y(b1.n nVar) {
        z(new n1.v(this.f7030h, true, false, false, null, e()));
    }
}
