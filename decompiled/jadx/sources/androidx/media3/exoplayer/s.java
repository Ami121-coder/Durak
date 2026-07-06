package androidx.media3.exoplayer;

import io.appmetrica.analytics.AppMetricaDefaultValues;

/* loaded from: classes.dex */
final class s implements s1 {

    /* renamed from: b, reason: collision with root package name */
    private final w2 f6796b;

    /* renamed from: c, reason: collision with root package name */
    private final a f6797c;

    /* renamed from: d, reason: collision with root package name */
    private q2 f6798d;

    /* renamed from: e, reason: collision with root package name */
    private s1 f6799e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6800f = true;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6801g;

    /* loaded from: classes.dex */
    public interface a {
        void j(v0.v vVar);
    }

    public s(a aVar, y0.d dVar) {
        this.f6797c = aVar;
        this.f6796b = new w2(dVar);
    }

    private boolean e(boolean z4) {
        q2 q2Var = this.f6798d;
        return q2Var == null || q2Var.isEnded() || (z4 && this.f6798d.getState() != 2) || (!this.f6798d.isReady() && (z4 || this.f6798d.h()));
    }

    private void i(boolean z4) {
        if (e(z4)) {
            this.f6800f = true;
            if (this.f6801g) {
                this.f6796b.b();
                return;
            }
            return;
        }
        s1 s1Var = (s1) y0.a.e(this.f6799e);
        long u2 = s1Var.u();
        if (this.f6800f) {
            if (u2 < this.f6796b.u()) {
                this.f6796b.c();
                return;
            } else {
                this.f6800f = false;
                if (this.f6801g) {
                    this.f6796b.b();
                }
            }
        }
        this.f6796b.a(u2);
        v0.v playbackParameters = s1Var.getPlaybackParameters();
        if (playbackParameters.equals(this.f6796b.getPlaybackParameters())) {
            return;
        }
        this.f6796b.d(playbackParameters);
        this.f6797c.j(playbackParameters);
    }

    public void a(q2 q2Var) {
        if (q2Var == this.f6798d) {
            this.f6799e = null;
            this.f6798d = null;
            this.f6800f = true;
        }
    }

    public void b(q2 q2Var) {
        s1 s1Var;
        s1 B = q2Var.B();
        if (B == null || B == (s1Var = this.f6799e)) {
            return;
        }
        if (s1Var != null) {
            throw ExoPlaybackException.e(new IllegalStateException("Multiple renderer media clocks enabled."), AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT);
        }
        this.f6799e = B;
        this.f6798d = q2Var;
        B.d(this.f6796b.getPlaybackParameters());
    }

    public void c(long j2) {
        this.f6796b.a(j2);
    }

    @Override // androidx.media3.exoplayer.s1
    public void d(v0.v vVar) {
        s1 s1Var = this.f6799e;
        if (s1Var != null) {
            s1Var.d(vVar);
            vVar = this.f6799e.getPlaybackParameters();
        }
        this.f6796b.d(vVar);
    }

    public void f() {
        this.f6801g = true;
        this.f6796b.b();
    }

    public void g() {
        this.f6801g = false;
        this.f6796b.c();
    }

    @Override // androidx.media3.exoplayer.s1
    public v0.v getPlaybackParameters() {
        s1 s1Var = this.f6799e;
        return s1Var != null ? s1Var.getPlaybackParameters() : this.f6796b.getPlaybackParameters();
    }

    public long h(boolean z4) {
        i(z4);
        return u();
    }

    @Override // androidx.media3.exoplayer.s1
    public boolean k() {
        return this.f6800f ? this.f6796b.k() : ((s1) y0.a.e(this.f6799e)).k();
    }

    @Override // androidx.media3.exoplayer.s1
    public long u() {
        return this.f6800f ? this.f6796b.u() : ((s1) y0.a.e(this.f6799e)).u();
    }
}
