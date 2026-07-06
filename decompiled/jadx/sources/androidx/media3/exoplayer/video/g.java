package androidx.media3.exoplayer.video;

import android.content.Context;
import android.view.Surface;
import t1.k;
import y0.n0;

/* loaded from: classes.dex */
public final class g {
    private final b a;

    /* renamed from: b, reason: collision with root package name */
    private final k f7268b;

    /* renamed from: c, reason: collision with root package name */
    private final long f7269c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7270d;

    /* renamed from: g, reason: collision with root package name */
    private long f7273g;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7276j;

    /* renamed from: e, reason: collision with root package name */
    private int f7271e = 0;

    /* renamed from: f, reason: collision with root package name */
    private long f7272f = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    private long f7274h = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    private long f7275i = -9223372036854775807L;

    /* renamed from: k, reason: collision with root package name */
    private float f7277k = 1.0f;

    /* renamed from: l, reason: collision with root package name */
    private y0.d f7278l = y0.d.a;

    /* loaded from: classes.dex */
    public static class a {
        private long a = -9223372036854775807L;

        /* renamed from: b, reason: collision with root package name */
        private long f7279b = -9223372036854775807L;

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            this.a = -9223372036854775807L;
            this.f7279b = -9223372036854775807L;
        }

        public long f() {
            return this.a;
        }

        public long g() {
            return this.f7279b;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        boolean m(long j2, long j4);

        boolean o(long j2, long j4, long j5, boolean z4, boolean z5);

        boolean w(long j2, long j4, boolean z4);
    }

    public g(Context context, b bVar, long j2) {
        this.a = bVar;
        this.f7269c = j2;
        this.f7268b = new k(context);
    }

    private long b(long j2, long j4, long j5) {
        long j6 = (long) ((j5 - j2) / this.f7277k);
        return this.f7270d ? j6 - (n0.G0(this.f7278l.elapsedRealtime()) - j4) : j6;
    }

    private void f(int i4) {
        this.f7271e = Math.min(this.f7271e, i4);
    }

    private boolean s(long j2, long j4, long j5) {
        if (this.f7275i != -9223372036854775807L && !this.f7276j) {
            return false;
        }
        int i4 = this.f7271e;
        if (i4 == 0) {
            return this.f7270d;
        }
        if (i4 == 1) {
            return true;
        }
        if (i4 == 2) {
            return j2 >= j5;
        }
        if (i4 == 3) {
            return this.f7270d && this.a.m(j4, n0.G0(this.f7278l.elapsedRealtime()) - this.f7273g);
        }
        throw new IllegalStateException();
    }

    public void a() {
        if (this.f7271e == 0) {
            this.f7271e = 1;
        }
    }

    public int c(long j2, long j4, long j5, long j6, boolean z4, a aVar) {
        aVar.h();
        if (this.f7272f == -9223372036854775807L) {
            this.f7272f = j4;
        }
        if (this.f7274h != j2) {
            this.f7268b.h(j2);
            this.f7274h = j2;
        }
        aVar.a = b(j4, j5, j2);
        boolean z5 = false;
        if (s(j4, aVar.a, j6)) {
            return 0;
        }
        if (!this.f7270d || j4 == this.f7272f) {
            return 5;
        }
        long nanoTime = this.f7278l.nanoTime();
        aVar.f7279b = this.f7268b.b((aVar.a * 1000) + nanoTime);
        aVar.a = (aVar.f7279b - nanoTime) / 1000;
        if (this.f7275i != -9223372036854775807L && !this.f7276j) {
            z5 = true;
        }
        if (this.a.o(aVar.a, j4, j5, z4, z5)) {
            return 4;
        }
        return this.a.w(aVar.a, j5, z4) ? z5 ? 3 : 2 : aVar.a > 50000 ? 5 : 1;
    }

    public boolean d(boolean z4) {
        if (z4 && this.f7271e == 3) {
            this.f7275i = -9223372036854775807L;
            return true;
        }
        if (this.f7275i == -9223372036854775807L) {
            return false;
        }
        if (this.f7278l.elapsedRealtime() < this.f7275i) {
            return true;
        }
        this.f7275i = -9223372036854775807L;
        return false;
    }

    public void e(boolean z4) {
        this.f7276j = z4;
        this.f7275i = this.f7269c > 0 ? this.f7278l.elapsedRealtime() + this.f7269c : -9223372036854775807L;
    }

    public void g() {
        f(0);
    }

    public void h(boolean z4) {
        this.f7271e = z4 ? 1 : 0;
    }

    public boolean i() {
        boolean z4 = this.f7271e != 3;
        this.f7271e = 3;
        this.f7273g = n0.G0(this.f7278l.elapsedRealtime());
        return z4;
    }

    public void j() {
        f(2);
    }

    public void k() {
        this.f7270d = true;
        this.f7273g = n0.G0(this.f7278l.elapsedRealtime());
        this.f7268b.k();
    }

    public void l() {
        this.f7270d = false;
        this.f7275i = -9223372036854775807L;
        this.f7268b.l();
    }

    public void m() {
        this.f7268b.j();
        this.f7274h = -9223372036854775807L;
        this.f7272f = -9223372036854775807L;
        f(1);
        this.f7275i = -9223372036854775807L;
    }

    public void n(int i4) {
        this.f7268b.o(i4);
    }

    public void o(y0.d dVar) {
        this.f7278l = dVar;
    }

    public void p(float f4) {
        this.f7268b.g(f4);
    }

    public void q(Surface surface) {
        this.f7268b.m(surface);
        f(1);
    }

    public void r(float f4) {
        if (f4 == this.f7277k) {
            return;
        }
        this.f7277k = f4;
        this.f7268b.i(f4);
    }
}
