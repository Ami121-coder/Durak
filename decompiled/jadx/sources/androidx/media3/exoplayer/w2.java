package androidx.media3.exoplayer;

/* loaded from: classes.dex */
public final class w2 implements s1 {

    /* renamed from: b, reason: collision with root package name */
    private final y0.d f7380b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7381c;

    /* renamed from: d, reason: collision with root package name */
    private long f7382d;

    /* renamed from: e, reason: collision with root package name */
    private long f7383e;

    /* renamed from: f, reason: collision with root package name */
    private v0.v f7384f = v0.v.f14109d;

    public w2(y0.d dVar) {
        this.f7380b = dVar;
    }

    public void a(long j2) {
        this.f7382d = j2;
        if (this.f7381c) {
            this.f7383e = this.f7380b.elapsedRealtime();
        }
    }

    public void b() {
        if (this.f7381c) {
            return;
        }
        this.f7383e = this.f7380b.elapsedRealtime();
        this.f7381c = true;
    }

    public void c() {
        if (this.f7381c) {
            a(u());
            this.f7381c = false;
        }
    }

    @Override // androidx.media3.exoplayer.s1
    public void d(v0.v vVar) {
        if (this.f7381c) {
            a(u());
        }
        this.f7384f = vVar;
    }

    @Override // androidx.media3.exoplayer.s1
    public v0.v getPlaybackParameters() {
        return this.f7384f;
    }

    @Override // androidx.media3.exoplayer.s1
    public /* synthetic */ boolean k() {
        return r1.a(this);
    }

    @Override // androidx.media3.exoplayer.s1
    public long u() {
        long j2 = this.f7382d;
        if (!this.f7381c) {
            return j2;
        }
        long elapsedRealtime = this.f7380b.elapsedRealtime() - this.f7383e;
        v0.v vVar = this.f7384f;
        return j2 + (vVar.a == 1.0f ? y0.n0.G0(elapsedRealtime) : vVar.a(elapsedRealtime));
    }
}
