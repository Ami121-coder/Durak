package androidx.media3.exoplayer.video;

import androidx.media3.exoplayer.video.g;
import v0.h0;
import y0.f0;
import y0.p;

/* loaded from: classes.dex */
final class h {
    private final a a;

    /* renamed from: b, reason: collision with root package name */
    private final g f7280b;

    /* renamed from: g, reason: collision with root package name */
    private h0 f7285g;

    /* renamed from: i, reason: collision with root package name */
    private long f7287i;

    /* renamed from: c, reason: collision with root package name */
    private final g.a f7281c = new g.a();

    /* renamed from: d, reason: collision with root package name */
    private final f0 f7282d = new f0();

    /* renamed from: e, reason: collision with root package name */
    private final f0 f7283e = new f0();

    /* renamed from: f, reason: collision with root package name */
    private final p f7284f = new p();

    /* renamed from: h, reason: collision with root package name */
    private h0 f7286h = h0.f13948e;

    /* renamed from: j, reason: collision with root package name */
    private long f7288j = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        void a();

        void b(long j2, long j4, long j5, boolean z4);

        void onVideoSizeChanged(h0 h0Var);
    }

    public h(a aVar, g gVar) {
        this.a = aVar;
        this.f7280b = gVar;
    }

    private void a() {
        y0.a.i(Long.valueOf(this.f7284f.d()));
        this.a.a();
    }

    private static Object c(f0 f0Var) {
        y0.a.a(f0Var.l() > 0);
        while (f0Var.l() > 1) {
            f0Var.i();
        }
        return y0.a.e(f0Var.i());
    }

    private boolean f(long j2) {
        Long l4 = (Long) this.f7283e.j(j2);
        if (l4 == null || l4.longValue() == this.f7287i) {
            return false;
        }
        this.f7287i = l4.longValue();
        return true;
    }

    private boolean g(long j2) {
        h0 h0Var = (h0) this.f7282d.j(j2);
        if (h0Var == null || h0Var.equals(h0.f13948e) || h0Var.equals(this.f7286h)) {
            return false;
        }
        this.f7286h = h0Var;
        return true;
    }

    private void i(boolean z4) {
        long longValue = ((Long) y0.a.i(Long.valueOf(this.f7284f.d()))).longValue();
        if (g(longValue)) {
            this.a.onVideoSizeChanged(this.f7286h);
        }
        this.a.b(z4 ? -1L : this.f7281c.g(), longValue, this.f7287i, this.f7280b.i());
    }

    public void b() {
        this.f7284f.a();
        this.f7288j = -9223372036854775807L;
        if (this.f7283e.l() > 0) {
            Long l4 = (Long) c(this.f7283e);
            l4.longValue();
            this.f7283e.a(0L, l4);
        }
        if (this.f7285g != null) {
            this.f7282d.c();
        } else if (this.f7282d.l() > 0) {
            this.f7285g = (h0) c(this.f7282d);
        }
    }

    public boolean d(long j2) {
        long j4 = this.f7288j;
        return j4 != -9223372036854775807L && j4 >= j2;
    }

    public boolean e() {
        return this.f7280b.d(true);
    }

    public void h(long j2, long j4) {
        while (!this.f7284f.c()) {
            long b2 = this.f7284f.b();
            if (f(b2)) {
                this.f7280b.j();
            }
            int c2 = this.f7280b.c(b2, j2, j4, this.f7287i, false, this.f7281c);
            if (c2 == 0 || c2 == 1) {
                this.f7288j = b2;
                i(c2 == 0);
            } else if (c2 != 2 && c2 != 3 && c2 != 4) {
                if (c2 != 5) {
                    throw new IllegalStateException(String.valueOf(c2));
                }
                return;
            } else {
                this.f7288j = b2;
                a();
            }
        }
    }

    public void j(float f4) {
        y0.a.a(f4 > 0.0f);
        this.f7280b.r(f4);
    }
}
