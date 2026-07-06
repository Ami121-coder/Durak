package e1;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.p;
import androidx.media3.exoplayer.source.r;
import com.badlogic.gdx.graphics.GL20;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import e1.c;
import i1.e;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.io.IOException;
import java.util.List;
import n1.i;
import v0.b0;
import v0.e0;
import v0.h0;
import v0.l;
import v0.o;
import v0.v;
import v0.w;
import y0.d;
import y0.j;
import y0.m;
import y0.n0;

/* loaded from: classes.dex */
public class m1 implements e1.a {
    private final d a;

    /* renamed from: b, reason: collision with root package name */
    private final b0.b f8954b;

    /* renamed from: c, reason: collision with root package name */
    private final b0.c f8955c;

    /* renamed from: d, reason: collision with root package name */
    private final a f8956d;

    /* renamed from: e, reason: collision with root package name */
    private final SparseArray f8957e;

    /* renamed from: f, reason: collision with root package name */
    private m f8958f;

    /* renamed from: g, reason: collision with root package name */
    private w f8959g;

    /* renamed from: h, reason: collision with root package name */
    private j f8960h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f8961i;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        private final b0.b a;

        /* renamed from: b, reason: collision with root package name */
        private ImmutableList f8962b = ImmutableList.of();

        /* renamed from: c, reason: collision with root package name */
        private ImmutableMap f8963c = ImmutableMap.of();

        /* renamed from: d, reason: collision with root package name */
        private r.b f8964d;

        /* renamed from: e, reason: collision with root package name */
        private r.b f8965e;

        /* renamed from: f, reason: collision with root package name */
        private r.b f8966f;

        public a(b0.b bVar) {
            this.a = bVar;
        }

        private void b(ImmutableMap.Builder builder, r.b bVar, b0 b0Var) {
            if (bVar == null) {
                return;
            }
            if (b0Var.b(bVar.a) != -1) {
                builder.put(bVar, b0Var);
                return;
            }
            b0 b0Var2 = (b0) this.f8963c.get(bVar);
            if (b0Var2 != null) {
                builder.put(bVar, b0Var2);
            }
        }

        private static r.b c(w wVar, ImmutableList immutableList, r.b bVar, b0.b bVar2) {
            b0 j2 = wVar.j();
            int m4 = wVar.m();
            Object m5 = j2.q() ? null : j2.m(m4);
            int d3 = (wVar.isPlayingAd() || j2.q()) ? -1 : j2.f(m4, bVar2).d(n0.G0(wVar.getCurrentPosition()) - bVar2.n());
            for (int i4 = 0; i4 < immutableList.size(); i4++) {
                r.b bVar3 = (r.b) immutableList.get(i4);
                if (i(bVar3, m5, wVar.isPlayingAd(), wVar.g(), wVar.o(), d3)) {
                    return bVar3;
                }
            }
            if (immutableList.isEmpty() && bVar != null) {
                if (i(bVar, m5, wVar.isPlayingAd(), wVar.g(), wVar.o(), d3)) {
                    return bVar;
                }
            }
            return null;
        }

        private static boolean i(r.b bVar, Object obj, boolean z4, int i4, int i5, int i6) {
            if (bVar.a.equals(obj)) {
                return (z4 && bVar.f7058b == i4 && bVar.f7059c == i5) || (!z4 && bVar.f7058b == -1 && bVar.f7061e == i6);
            }
            return false;
        }

        private void m(b0 b0Var) {
            ImmutableMap.Builder builder = ImmutableMap.builder();
            if (this.f8962b.isEmpty()) {
                b(builder, this.f8965e, b0Var);
                if (!Objects.equal(this.f8966f, this.f8965e)) {
                    b(builder, this.f8966f, b0Var);
                }
                if (!Objects.equal(this.f8964d, this.f8965e) && !Objects.equal(this.f8964d, this.f8966f)) {
                    b(builder, this.f8964d, b0Var);
                }
            } else {
                for (int i4 = 0; i4 < this.f8962b.size(); i4++) {
                    b(builder, (r.b) this.f8962b.get(i4), b0Var);
                }
                if (!this.f8962b.contains(this.f8964d)) {
                    b(builder, this.f8964d, b0Var);
                }
            }
            this.f8963c = builder.buildOrThrow();
        }

        public r.b d() {
            return this.f8964d;
        }

        public r.b e() {
            if (this.f8962b.isEmpty()) {
                return null;
            }
            return (r.b) Iterables.getLast(this.f8962b);
        }

        public b0 f(r.b bVar) {
            return (b0) this.f8963c.get(bVar);
        }

        public r.b g() {
            return this.f8965e;
        }

        public r.b h() {
            return this.f8966f;
        }

        public void j(w wVar) {
            this.f8964d = c(wVar, this.f8962b, this.f8965e, this.a);
        }

        public void k(List list, r.b bVar, w wVar) {
            this.f8962b = ImmutableList.copyOf(list);
            if (!list.isEmpty()) {
                this.f8965e = (r.b) list.get(0);
                this.f8966f = (r.b) y0.a.e(bVar);
            }
            if (this.f8964d == null) {
                this.f8964d = c(wVar, this.f8962b, this.f8965e, this.a);
            }
            m(wVar.j());
        }

        public void l(w wVar) {
            this.f8964d = c(wVar, this.f8962b, this.f8965e, this.a);
            m(wVar.j());
        }
    }

    public m1(d dVar) {
        this.a = (d) y0.a.e(dVar);
        this.f8958f = new m(n0.S(), dVar, new v());
        b0.b bVar = new b0.b();
        this.f8954b = bVar;
        this.f8955c = new b0.c();
        this.f8956d = new a(bVar);
        this.f8957e = new SparseArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void N1(c.a aVar, int i4, c cVar) {
        cVar.R(aVar);
        cVar.h(aVar, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void R1(c.a aVar, boolean z4, c cVar) {
        cVar.r(aVar, z4);
        cVar.M(aVar, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h2(c.a aVar, int i4, w.e eVar, w.e eVar2, c cVar) {
        cVar.K(aVar, i4);
        cVar.j(aVar, eVar, eVar2, i4);
    }

    private c.a k1(r.b bVar) {
        y0.a.e(this.f8959g);
        b0 f4 = bVar == null ? null : this.f8956d.f(bVar);
        if (bVar != null && f4 != null) {
            return l1(f4, f4.h(bVar.a, this.f8954b).f13811c, bVar);
        }
        int t4 = this.f8959g.t();
        b0 j2 = this.f8959g.j();
        if (t4 >= j2.p()) {
            j2 = b0.a;
        }
        return l1(j2, t4, null);
    }

    private c.a m1() {
        return k1(this.f8956d.e());
    }

    private c.a n1(int i4, r.b bVar) {
        y0.a.e(this.f8959g);
        if (bVar != null) {
            return this.f8956d.f(bVar) != null ? k1(bVar) : l1(b0.a, i4, bVar);
        }
        b0 j2 = this.f8959g.j();
        if (i4 >= j2.p()) {
            j2 = b0.a;
        }
        return l1(j2, i4, null);
    }

    private c.a o1() {
        return k1(this.f8956d.g());
    }

    private c.a p1() {
        return k1(this.f8956d.h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p2(c.a aVar, String str, long j2, long j4, c cVar) {
        cVar.f0(aVar, str, j2);
        cVar.e(aVar, str, j4, j2);
    }

    private c.a q1(PlaybackException playbackException) {
        r.b bVar;
        return (!(playbackException instanceof ExoPlaybackException) || (bVar = ((ExoPlaybackException) playbackException).mediaPeriodId) == null) ? j1() : k1(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r1(c cVar, o oVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t1(c.a aVar, String str, long j2, long j4, c cVar) {
        cVar.L(aVar, str, j2);
        cVar.d0(aVar, str, j4, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v2(c.a aVar, h0 h0Var, c cVar) {
        cVar.m0(aVar, h0Var);
        cVar.Y(aVar, h0Var.a, h0Var.f13953b, h0Var.f13954c, h0Var.f13955d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2(w wVar, c cVar, o oVar) {
        cVar.e0(wVar, new c.b(oVar, this.f8957e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z2() {
        c.a j12 = j1();
        A2(j12, GL20.GL_FRONT, new n0(j12));
        this.f8958f.j();
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void A(int i4, r.b bVar, i iVar, n1.j jVar, IOException iOException, boolean z4) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1003, new q0(n12, iVar, jVar, iOException, z4));
    }

    protected final void A2(c.a aVar, int i4, m.a aVar2) {
        this.f8957e.put(i4, aVar);
        this.f8958f.l(i4, aVar2);
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void B(int i4, r.b bVar, i iVar, n1.j jVar) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1002, new r0(n12, iVar, jVar));
    }

    @Override // r1.e.a
    public final void C(int i4, long j2, long j4) {
        c.a m12 = m1();
        A2(m12, 1006, new z0(m12, i4, j2, j4));
    }

    @Override // v0.w.d
    public void D(e0 e0Var) {
        c.a j12 = j1();
        A2(j12, 2, new o(j12, e0Var));
    }

    @Override // v0.w.d
    public void E(int i4, boolean z4) {
        c.a j12 = j1();
        A2(j12, 30, new s(j12, i4, z4));
    }

    @Override // v0.w.d
    public void F(androidx.media3.common.b bVar) {
        c.a j12 = j1();
        A2(j12, 14, new v0(j12, bVar));
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void G(int i4, r.b bVar) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1023, new f1(n12));
    }

    @Override // v0.w.d
    public void H(w wVar, w.c cVar) {
    }

    @Override // v0.w.d
    public final void I(b0 b0Var, int i4) {
        this.f8956d.l((w) y0.a.e(this.f8959g));
        c.a j12 = j1();
        A2(j12, 0, new l1(j12, i4));
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void J(int i4, r.b bVar, int i5) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1022, new s0(n12, i5));
    }

    @Override // androidx.media3.exoplayer.drm.h
    public /* synthetic */ void K(int i4, r.b bVar) {
        e.a(this, i4, bVar);
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void L(int i4, r.b bVar, n1.j jVar) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1004, new m0(n12, jVar));
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void M(int i4, r.b bVar, i iVar, n1.j jVar) {
        c.a n12 = n1(i4, bVar);
        A2(n12, AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, new o0(n12, iVar, jVar));
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void N(int i4, r.b bVar) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1026, new b1(n12));
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void O(int i4, r.b bVar, Exception exc) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1024, new t0(n12, exc));
    }

    @Override // v0.w.d
    public void P(int i4) {
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void Q(int i4, r.b bVar) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1025, new d1(n12));
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void R(int i4, r.b bVar, n1.j jVar) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1005, new e1(n12, jVar));
    }

    @Override // e1.a
    public void S(c cVar) {
        y0.a.e(cVar);
        this.f8958f.c(cVar);
    }

    @Override // v0.w.d
    public void T(l lVar) {
        c.a j12 = j1();
        A2(j12, 29, new b0(j12, lVar));
    }

    @Override // e1.a
    public void U(final w wVar, Looper looper) {
        y0.a.g(this.f8959g == null || this.f8956d.f8962b.isEmpty());
        this.f8959g = (w) y0.a.e(wVar);
        this.f8960h = this.a.a(looper, null);
        this.f8958f = this.f8958f.e(looper, new m.b() { // from class: e1.h
            @Override // y0.m.b
            public final void a(Object obj, o oVar) {
                m1.this.y2(wVar, (c) obj, oVar);
            }
        });
    }

    @Override // v0.w.d
    public void V(PlaybackException playbackException) {
        c.a q12 = q1(playbackException);
        A2(q12, 10, new r(q12, playbackException));
    }

    @Override // androidx.media3.exoplayer.drm.h
    public final void W(int i4, r.b bVar) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1027, new y0(n12));
    }

    @Override // v0.w.d
    public final void X(w.e eVar, w.e eVar2, int i4) {
        if (i4 == 1) {
            this.f8961i = false;
        }
        this.f8956d.j((w) y0.a.e(this.f8959g));
        c.a j12 = j1();
        A2(j12, 11, new e0(j12, i4, eVar, eVar2));
    }

    @Override // v0.w.d
    public final void Y(v0.r rVar, int i4) {
        c.a j12 = j1();
        A2(j12, 1, new e(j12, rVar, i4));
    }

    @Override // v0.w.d
    public void Z(w.b bVar) {
        c.a j12 = j1();
        A2(j12, 13, new k1(j12, bVar));
    }

    @Override // e1.a
    public void a(AudioSink.a aVar) {
        c.a p12 = p1();
        A2(p12, 1031, new c1(p12, aVar));
    }

    @Override // e1.a
    public void b(AudioSink.a aVar) {
        c.a p12 = p1();
        A2(p12, GL20.GL_FRONT_AND_BACK, new h1(p12, aVar));
    }

    @Override // e1.a
    public final void c(Exception exc) {
        c.a p12 = p1();
        A2(p12, 1014, new j0(p12, exc));
    }

    @Override // e1.a
    public final void d(String str) {
        c.a p12 = p1();
        A2(p12, 1019, new p(p12, str));
    }

    @Override // e1.a
    public final void e(String str, long j2, long j4) {
        c.a p12 = p1();
        A2(p12, 1016, new i0(p12, str, j4, j2));
    }

    @Override // e1.a
    public final void f(String str) {
        c.a p12 = p1();
        A2(p12, 1012, new j1(p12, str));
    }

    @Override // e1.a
    public final void g(String str, long j2, long j4) {
        c.a p12 = p1();
        A2(p12, 1008, new m(p12, str, j4, j2));
    }

    @Override // e1.a
    public final void h(androidx.media3.exoplayer.o oVar) {
        c.a p12 = p1();
        A2(p12, 1007, new g1(p12, oVar));
    }

    @Override // e1.a
    public final void i(androidx.media3.exoplayer.o oVar) {
        c.a p12 = p1();
        A2(p12, 1015, new f0(p12, oVar));
    }

    @Override // v0.w.d
    public final void j(v vVar) {
        c.a j12 = j1();
        A2(j12, 12, new d(j12, vVar));
    }

    protected final c.a j1() {
        return k1(this.f8956d.d());
    }

    @Override // e1.a
    public final void k(long j2) {
        c.a p12 = p1();
        A2(p12, 1010, new k(p12, j2));
    }

    @Override // e1.a
    public final void l(androidx.media3.common.a aVar, p pVar) {
        c.a p12 = p1();
        A2(p12, 1009, new d0(p12, aVar, pVar));
    }

    protected final c.a l1(b0 b0Var, int i4, r.b bVar) {
        r.b bVar2 = b0Var.q() ? null : bVar;
        long elapsedRealtime = this.a.elapsedRealtime();
        boolean z4 = b0Var.equals(this.f8959g.j()) && i4 == this.f8959g.t();
        long j2 = 0;
        if (bVar2 == null || !bVar2.b()) {
            if (z4) {
                j2 = this.f8959g.p();
            } else if (!b0Var.q()) {
                j2 = b0Var.n(i4, this.f8955c).b();
            }
        } else if (z4 && this.f8959g.g() == bVar2.f7058b && this.f8959g.o() == bVar2.f7059c) {
            j2 = this.f8959g.getCurrentPosition();
        }
        return new c.a(elapsedRealtime, b0Var, i4, bVar2, j2, this.f8959g.j(), this.f8959g.t(), this.f8956d.d(), this.f8959g.getCurrentPosition(), this.f8959g.a());
    }

    @Override // e1.a
    public final void m(Exception exc) {
        c.a p12 = p1();
        A2(p12, 1030, new g(p12, exc));
    }

    @Override // e1.a
    public final void n(androidx.media3.exoplayer.o oVar) {
        c.a o12 = o1();
        A2(o12, 1013, new y(o12, oVar));
    }

    @Override // e1.a
    public final void o(int i4, long j2) {
        c.a o12 = o1();
        A2(o12, 1018, new q(o12, i4, j2));
    }

    @Override // v0.w.d
    public void onCues(List list) {
        c.a j12 = j1();
        A2(j12, 27, new u(j12, list));
    }

    @Override // v0.w.d
    public final void onIsLoadingChanged(boolean z4) {
        c.a j12 = j1();
        A2(j12, 3, new i1(j12, z4));
    }

    @Override // v0.w.d
    public void onIsPlayingChanged(boolean z4) {
        c.a j12 = j1();
        A2(j12, 7, new l(j12, z4));
    }

    @Override // v0.w.d
    public final void onPlayWhenReadyChanged(boolean z4, int i4) {
        c.a j12 = j1();
        A2(j12, 5, new t(j12, z4, i4));
    }

    @Override // v0.w.d
    public final void onPlaybackStateChanged(int i4) {
        c.a j12 = j1();
        A2(j12, 4, new a0(j12, i4));
    }

    @Override // v0.w.d
    public final void onPlaybackSuppressionReasonChanged(int i4) {
        c.a j12 = j1();
        A2(j12, 6, new n(j12, i4));
    }

    @Override // v0.w.d
    public final void onPlayerError(PlaybackException playbackException) {
        c.a q12 = q1(playbackException);
        A2(q12, 10, new x(q12, playbackException));
    }

    @Override // v0.w.d
    public final void onPlayerStateChanged(boolean z4, int i4) {
        c.a j12 = j1();
        A2(j12, -1, new i(j12, z4, i4));
    }

    @Override // v0.w.d
    public void onRenderedFirstFrame() {
    }

    @Override // v0.w.d
    public final void onSkipSilenceEnabledChanged(boolean z4) {
        c.a p12 = p1();
        A2(p12, 23, new a1(p12, z4));
    }

    @Override // v0.w.d
    public final void onSurfaceSizeChanged(int i4, int i5) {
        c.a p12 = p1();
        A2(p12, 24, new l0(p12, i4, i5));
    }

    @Override // v0.w.d
    public final void onVideoSizeChanged(h0 h0Var) {
        c.a p12 = p1();
        A2(p12, 25, new w0(p12, h0Var));
    }

    @Override // v0.w.d
    public final void onVolumeChanged(float f4) {
        c.a p12 = p1();
        A2(p12, 22, new f(p12, f4));
    }

    @Override // e1.a
    public final void p(Object obj, long j2) {
        c.a p12 = p1();
        A2(p12, 26, new x0(p12, obj, j2));
    }

    @Override // v0.w.d
    public final void q(Metadata metadata) {
        c.a j12 = j1();
        A2(j12, 28, new j(j12, metadata));
    }

    @Override // e1.a
    public final void r(androidx.media3.common.a aVar, p pVar) {
        c.a p12 = p1();
        A2(p12, 1017, new c0(p12, aVar, pVar));
    }

    @Override // e1.a
    public void release() {
        ((j) y0.a.i(this.f8960h)).f(new g0(this));
    }

    @Override // e1.a
    public final void s(androidx.media3.exoplayer.o oVar) {
        c.a o12 = o1();
        A2(o12, 1020, new z(o12, oVar));
    }

    @Override // e1.a
    public final void t(Exception exc) {
        c.a p12 = p1();
        A2(p12, GL20.GL_BACK, new h0(p12, exc));
    }

    @Override // v0.w.d
    public void u(x0.b bVar) {
        c.a j12 = j1();
        A2(j12, 27, new k0(j12, bVar));
    }

    @Override // e1.a
    public final void v(int i4, long j2, long j4) {
        c.a p12 = p1();
        A2(p12, 1011, new p0(p12, i4, j2, j4));
    }

    @Override // e1.a
    public final void w(long j2, int i4) {
        c.a o12 = o1();
        A2(o12, 1021, new w(o12, j2, i4));
    }

    @Override // v0.w.d
    public void x(boolean z4) {
    }

    @Override // androidx.media3.exoplayer.source.s
    public final void y(int i4, r.b bVar, i iVar, n1.j jVar) {
        c.a n12 = n1(i4, bVar);
        A2(n12, 1001, new u0(n12, iVar, jVar));
    }

    @Override // e1.a
    public final void z(List list, r.b bVar) {
        this.f8956d.k(list, bVar, (w) y0.a.e(this.f8959g));
    }
}
