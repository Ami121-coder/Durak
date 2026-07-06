package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.r;

/* loaded from: classes.dex */
public abstract class k0 extends c {

    /* renamed from: l, reason: collision with root package name */
    private static final Void f7028l = null;

    /* renamed from: k, reason: collision with root package name */
    protected final r f7029k;

    /* JADX INFO: Access modifiers changed from: protected */
    public k0(r rVar) {
        this.f7029k = rVar;
    }

    protected r.b I(r.b bVar) {
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final r.b C(Void r12, r.b bVar) {
        return I(bVar);
    }

    protected long K(long j2, r.b bVar) {
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c
    /* renamed from: L, reason: merged with bridge method [inline-methods] */
    public final long D(Void r12, long j2, r.b bVar) {
        return K(j2, bVar);
    }

    protected int M(int i4) {
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public final int E(Void r12, int i4) {
        return M(i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public final void F(Void r12, r rVar, v0.b0 b0Var) {
        P(b0Var);
    }

    protected abstract void P(v0.b0 b0Var);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void Q() {
        H(f7028l, this.f7029k);
    }

    protected void R() {
        Q();
    }

    @Override // androidx.media3.exoplayer.source.r
    public v0.r e() {
        return this.f7029k.e();
    }

    @Override // androidx.media3.exoplayer.source.a, androidx.media3.exoplayer.source.r
    public boolean n() {
        return this.f7029k.n();
    }

    @Override // androidx.media3.exoplayer.source.a, androidx.media3.exoplayer.source.r
    public v0.b0 o() {
        return this.f7029k.o();
    }

    @Override // androidx.media3.exoplayer.source.a, androidx.media3.exoplayer.source.r
    public void p(v0.r rVar) {
        this.f7029k.p(rVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.a
    public final void y(b1.n nVar) {
        super.y(nVar);
        R();
    }
}
