package androidx.media3.exoplayer;

import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.s2;
import androidx.media3.exoplayer.source.r;
import e1.s3;

/* loaded from: classes.dex */
public abstract class n implements q2, s2 {

    /* renamed from: c, reason: collision with root package name */
    private final int f6676c;

    /* renamed from: e, reason: collision with root package name */
    private t2 f6678e;

    /* renamed from: f, reason: collision with root package name */
    private int f6679f;

    /* renamed from: g, reason: collision with root package name */
    private s3 f6680g;

    /* renamed from: h, reason: collision with root package name */
    private y0.d f6681h;

    /* renamed from: i, reason: collision with root package name */
    private int f6682i;

    /* renamed from: j, reason: collision with root package name */
    private n1.t f6683j;

    /* renamed from: k, reason: collision with root package name */
    private androidx.media3.common.a[] f6684k;

    /* renamed from: l, reason: collision with root package name */
    private long f6685l;

    /* renamed from: m, reason: collision with root package name */
    private long f6686m;

    /* renamed from: o, reason: collision with root package name */
    private boolean f6688o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f6689p;

    /* renamed from: r, reason: collision with root package name */
    private s2.a f6691r;

    /* renamed from: b, reason: collision with root package name */
    private final Object f6675b = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final n1 f6677d = new n1();

    /* renamed from: n, reason: collision with root package name */
    private long f6687n = Long.MIN_VALUE;

    /* renamed from: q, reason: collision with root package name */
    private v0.b0 f6690q = v0.b0.a;

    public n(int i4) {
        this.f6676c = i4;
    }

    private void Y(long j2, boolean z4) {
        this.f6688o = false;
        this.f6686m = j2;
        this.f6687n = j2;
        P(j2, z4);
    }

    @Override // androidx.media3.exoplayer.q2
    public final void A(long j2) {
        Y(j2, false);
    }

    @Override // androidx.media3.exoplayer.q2
    public s1 B() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ExoPlaybackException C(Throwable th, androidx.media3.common.a aVar, int i4) {
        return D(th, aVar, false, i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ExoPlaybackException D(Throwable th, androidx.media3.common.a aVar, boolean z4, int i4) {
        int i5;
        if (aVar != null && !this.f6689p) {
            this.f6689p = true;
            try {
                i5 = r2.h(a(aVar));
            } catch (ExoPlaybackException unused) {
            } finally {
                this.f6689p = false;
            }
            return ExoPlaybackException.c(th, getName(), H(), aVar, i5, z4, i4);
        }
        i5 = 4;
        return ExoPlaybackException.c(th, getName(), H(), aVar, i5, z4, i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final y0.d E() {
        return (y0.d) y0.a.e(this.f6681h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final t2 F() {
        return (t2) y0.a.e(this.f6678e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final n1 G() {
        this.f6677d.a();
        return this.f6677d;
    }

    protected final int H() {
        return this.f6679f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long I() {
        return this.f6686m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final s3 J() {
        return (s3) y0.a.e(this.f6680g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final androidx.media3.common.a[] K() {
        return (androidx.media3.common.a[]) y0.a.e(this.f6684k);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean L() {
        return h() ? this.f6688o : ((n1.t) y0.a.e(this.f6683j)).isReady();
    }

    protected abstract void M();

    protected void N(boolean z4, boolean z5) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void O() {
    }

    protected abstract void P(long j2, boolean z4);

    /* JADX INFO: Access modifiers changed from: protected */
    public void Q() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void R() {
        s2.a aVar;
        synchronized (this.f6675b) {
            aVar = this.f6691r;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    protected void S() {
    }

    protected void T() {
    }

    protected void U() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void V(androidx.media3.common.a[] aVarArr, long j2, long j4, r.b bVar) {
    }

    protected void W(v0.b0 b0Var) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int X(n1 n1Var, DecoderInputBuffer decoderInputBuffer, int i4) {
        int e4 = ((n1.t) y0.a.e(this.f6683j)).e(n1Var, decoderInputBuffer, i4);
        if (e4 == -4) {
            if (decoderInputBuffer.j()) {
                this.f6687n = Long.MIN_VALUE;
                return this.f6688o ? -4 : -3;
            }
            long j2 = decoderInputBuffer.f6055g + this.f6685l;
            decoderInputBuffer.f6055g = j2;
            this.f6687n = Math.max(this.f6687n, j2);
        } else if (e4 == -5) {
            androidx.media3.common.a aVar = (androidx.media3.common.a) y0.a.e(n1Var.f6694b);
            if (aVar.f5731s != Long.MAX_VALUE) {
                n1Var.f6694b = aVar.a().s0(aVar.f5731s + this.f6685l).K();
            }
        }
        return e4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int Z(long j2) {
        return ((n1.t) y0.a.e(this.f6683j)).d(j2 - this.f6685l);
    }

    @Override // androidx.media3.exoplayer.q2
    public /* synthetic */ void b() {
        p2.a(this);
    }

    @Override // androidx.media3.exoplayer.q2, androidx.media3.exoplayer.s2
    public final int c() {
        return this.f6676c;
    }

    @Override // androidx.media3.exoplayer.q2
    public final void disable() {
        y0.a.g(this.f6682i == 1);
        this.f6677d.a();
        this.f6682i = 0;
        this.f6683j = null;
        this.f6684k = null;
        this.f6688o = false;
        M();
    }

    @Override // androidx.media3.exoplayer.q2
    public final void f(androidx.media3.common.a[] aVarArr, n1.t tVar, long j2, long j4, r.b bVar) {
        y0.a.g(!this.f6688o);
        this.f6683j = tVar;
        if (this.f6687n == Long.MIN_VALUE) {
            this.f6687n = j2;
        }
        this.f6684k = aVarArr;
        this.f6685l = j4;
        V(aVarArr, j2, j4, bVar);
    }

    @Override // androidx.media3.exoplayer.s2
    public final void g() {
        synchronized (this.f6675b) {
            this.f6691r = null;
        }
    }

    @Override // androidx.media3.exoplayer.q2
    public final int getState() {
        return this.f6682i;
    }

    @Override // androidx.media3.exoplayer.q2
    public final boolean h() {
        return this.f6687n == Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.n2.b
    public void handleMessage(int i4, Object obj) {
    }

    @Override // androidx.media3.exoplayer.q2
    public final void i(t2 t2Var, androidx.media3.common.a[] aVarArr, n1.t tVar, long j2, boolean z4, boolean z5, long j4, long j5, r.b bVar) {
        y0.a.g(this.f6682i == 0);
        this.f6678e = t2Var;
        this.f6682i = 1;
        N(z4, z5);
        f(aVarArr, tVar, j4, j5, bVar);
        Y(j4, z4);
    }

    @Override // androidx.media3.exoplayer.q2
    public final void j() {
        this.f6688o = true;
    }

    @Override // androidx.media3.exoplayer.q2
    public final void l() {
        ((n1.t) y0.a.e(this.f6683j)).a();
    }

    @Override // androidx.media3.exoplayer.q2
    public final boolean n() {
        return this.f6688o;
    }

    @Override // androidx.media3.exoplayer.q2
    public /* synthetic */ long p(long j2, long j4) {
        return p2.b(this, j2, j4);
    }

    @Override // androidx.media3.exoplayer.q2
    public final void q(v0.b0 b0Var) {
        if (y0.n0.c(this.f6690q, b0Var)) {
            return;
        }
        this.f6690q = b0Var;
        W(b0Var);
    }

    @Override // androidx.media3.exoplayer.q2
    public final void r(int i4, s3 s3Var, y0.d dVar) {
        this.f6679f = i4;
        this.f6680g = s3Var;
        this.f6681h = dVar;
        O();
    }

    @Override // androidx.media3.exoplayer.q2
    public final void release() {
        y0.a.g(this.f6682i == 0);
        Q();
    }

    @Override // androidx.media3.exoplayer.q2
    public final void reset() {
        y0.a.g(this.f6682i == 0);
        this.f6677d.a();
        S();
    }

    @Override // androidx.media3.exoplayer.q2
    public final s2 s() {
        return this;
    }

    @Override // androidx.media3.exoplayer.q2
    public final void start() {
        y0.a.g(this.f6682i == 1);
        this.f6682i = 2;
        T();
    }

    @Override // androidx.media3.exoplayer.q2
    public final void stop() {
        y0.a.g(this.f6682i == 2);
        this.f6682i = 1;
        U();
    }

    @Override // androidx.media3.exoplayer.s2
    public final void t(s2.a aVar) {
        synchronized (this.f6675b) {
            this.f6691r = aVar;
        }
    }

    @Override // androidx.media3.exoplayer.q2
    public /* synthetic */ void v(float f4, float f5) {
        p2.c(this, f4, f5);
    }

    public int x() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.q2
    public final n1.t y() {
        return this.f6683j;
    }

    @Override // androidx.media3.exoplayer.q2
    public final long z() {
        return this.f6687n;
    }
}
