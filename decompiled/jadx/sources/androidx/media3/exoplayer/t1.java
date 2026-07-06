package androidx.media3.exoplayer;

import androidx.media3.exoplayer.q1;
import androidx.media3.exoplayer.source.r;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class t1 {
    public final androidx.media3.exoplayer.source.q a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7089b;

    /* renamed from: c, reason: collision with root package name */
    public final n1.t[] f7090c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7091d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7092e;

    /* renamed from: f, reason: collision with root package name */
    public u1 f7093f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7094g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean[] f7095h;

    /* renamed from: i, reason: collision with root package name */
    private final s2[] f7096i;

    /* renamed from: j, reason: collision with root package name */
    private final q1.d0 f7097j;

    /* renamed from: k, reason: collision with root package name */
    private final l2 f7098k;

    /* renamed from: l, reason: collision with root package name */
    private t1 f7099l;

    /* renamed from: m, reason: collision with root package name */
    private n1.y f7100m;

    /* renamed from: n, reason: collision with root package name */
    private q1.e0 f7101n;

    /* renamed from: o, reason: collision with root package name */
    private long f7102o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        t1 a(u1 u1Var, long j2);
    }

    public t1(s2[] s2VarArr, long j2, q1.d0 d0Var, r1.b bVar, l2 l2Var, u1 u1Var, q1.e0 e0Var) {
        this.f7096i = s2VarArr;
        this.f7102o = j2;
        this.f7097j = d0Var;
        this.f7098k = l2Var;
        r.b bVar2 = u1Var.a;
        this.f7089b = bVar2.a;
        this.f7093f = u1Var;
        this.f7100m = n1.y.f12849d;
        this.f7101n = e0Var;
        this.f7090c = new n1.t[s2VarArr.length];
        this.f7095h = new boolean[s2VarArr.length];
        this.a = f(bVar2, l2Var, bVar, u1Var.f7106b, u1Var.f7108d);
    }

    private void c(n1.t[] tVarArr) {
        int i4 = 0;
        while (true) {
            s2[] s2VarArr = this.f7096i;
            if (i4 >= s2VarArr.length) {
                return;
            }
            if (s2VarArr[i4].c() == -2 && this.f7101n.c(i4)) {
                tVarArr[i4] = new n1.h();
            }
            i4++;
        }
    }

    private static androidx.media3.exoplayer.source.q f(r.b bVar, l2 l2Var, r1.b bVar2, long j2, long j4) {
        androidx.media3.exoplayer.source.q h4 = l2Var.h(bVar, bVar2, j2);
        return j4 != -9223372036854775807L ? new androidx.media3.exoplayer.source.b(h4, true, 0L, j4) : h4;
    }

    private void g() {
        if (!t()) {
            return;
        }
        int i4 = 0;
        while (true) {
            q1.e0 e0Var = this.f7101n;
            if (i4 >= e0Var.a) {
                return;
            }
            boolean c2 = e0Var.c(i4);
            q1.y yVar = this.f7101n.f13162c[i4];
            if (c2 && yVar != null) {
                yVar.disable();
            }
            i4++;
        }
    }

    private void h(n1.t[] tVarArr) {
        int i4 = 0;
        while (true) {
            s2[] s2VarArr = this.f7096i;
            if (i4 >= s2VarArr.length) {
                return;
            }
            if (s2VarArr[i4].c() == -2) {
                tVarArr[i4] = null;
            }
            i4++;
        }
    }

    private void i() {
        if (!t()) {
            return;
        }
        int i4 = 0;
        while (true) {
            q1.e0 e0Var = this.f7101n;
            if (i4 >= e0Var.a) {
                return;
            }
            boolean c2 = e0Var.c(i4);
            q1.y yVar = this.f7101n.f13162c[i4];
            if (c2 && yVar != null) {
                yVar.n();
            }
            i4++;
        }
    }

    private boolean t() {
        return this.f7099l == null;
    }

    private static void w(l2 l2Var, androidx.media3.exoplayer.source.q qVar) {
        try {
            if (qVar instanceof androidx.media3.exoplayer.source.b) {
                l2Var.z(((androidx.media3.exoplayer.source.b) qVar).f6883b);
            } else {
                l2Var.z(qVar);
            }
        } catch (RuntimeException e4) {
            y0.n.d("MediaPeriodHolder", "Period release failed.", e4);
        }
    }

    public long A(long j2) {
        return j2 - m();
    }

    public long B(long j2) {
        return j2 + m();
    }

    public void C() {
        androidx.media3.exoplayer.source.q qVar = this.a;
        if (qVar instanceof androidx.media3.exoplayer.source.b) {
            long j2 = this.f7093f.f7108d;
            if (j2 == -9223372036854775807L) {
                j2 = Long.MIN_VALUE;
            }
            ((androidx.media3.exoplayer.source.b) qVar).l(0L, j2);
        }
    }

    public long a(q1.e0 e0Var, long j2, boolean z4) {
        return b(e0Var, j2, z4, new boolean[this.f7096i.length]);
    }

    public long b(q1.e0 e0Var, long j2, boolean z4, boolean[] zArr) {
        int i4 = 0;
        while (true) {
            boolean z5 = true;
            if (i4 >= e0Var.a) {
                break;
            }
            boolean[] zArr2 = this.f7095h;
            if (z4 || !e0Var.b(this.f7101n, i4)) {
                z5 = false;
            }
            zArr2[i4] = z5;
            i4++;
        }
        h(this.f7090c);
        g();
        this.f7101n = e0Var;
        i();
        long g4 = this.a.g(e0Var.f13162c, this.f7095h, this.f7090c, zArr, j2);
        c(this.f7090c);
        this.f7092e = false;
        int i5 = 0;
        while (true) {
            n1.t[] tVarArr = this.f7090c;
            if (i5 >= tVarArr.length) {
                return g4;
            }
            if (tVarArr[i5] != null) {
                y0.a.g(e0Var.c(i5));
                if (this.f7096i[i5].c() != -2) {
                    this.f7092e = true;
                }
            } else {
                y0.a.g(e0Var.f13162c[i5] == null);
            }
            i5++;
        }
    }

    public boolean d(u1 u1Var) {
        if (w1.d(this.f7093f.f7109e, u1Var.f7109e)) {
            u1 u1Var2 = this.f7093f;
            if (u1Var2.f7106b == u1Var.f7106b && u1Var2.a.equals(u1Var.a)) {
                return true;
            }
        }
        return false;
    }

    public void e(long j2, float f4, long j4) {
        y0.a.g(t());
        this.a.b(new q1.b().f(A(j2)).g(f4).e(j4).d());
    }

    public long j() {
        if (!this.f7091d) {
            return this.f7093f.f7106b;
        }
        long bufferedPositionUs = this.f7092e ? this.a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.f7093f.f7109e : bufferedPositionUs;
    }

    public t1 k() {
        return this.f7099l;
    }

    public long l() {
        if (this.f7091d) {
            return this.a.getNextLoadPositionUs();
        }
        return 0L;
    }

    public long m() {
        return this.f7102o;
    }

    public long n() {
        return this.f7093f.f7106b + this.f7102o;
    }

    public n1.y o() {
        return this.f7100m;
    }

    public q1.e0 p() {
        return this.f7101n;
    }

    public void q(float f4, v0.b0 b0Var) {
        this.f7091d = true;
        this.f7100m = this.a.getTrackGroups();
        q1.e0 x4 = x(f4, b0Var);
        u1 u1Var = this.f7093f;
        long j2 = u1Var.f7106b;
        long j4 = u1Var.f7109e;
        if (j4 != -9223372036854775807L && j2 >= j4) {
            j2 = Math.max(0L, j4 - 1);
        }
        long a3 = a(x4, j2, false);
        long j5 = this.f7102o;
        u1 u1Var2 = this.f7093f;
        this.f7102o = j5 + (u1Var2.f7106b - a3);
        this.f7093f = u1Var2.b(a3);
    }

    public boolean r() {
        try {
            if (this.f7091d) {
                for (n1.t tVar : this.f7090c) {
                    if (tVar != null) {
                        tVar.a();
                    }
                }
            } else {
                this.a.maybeThrowPrepareError();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean s() {
        return this.f7091d && (!this.f7092e || this.a.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    public void u(long j2) {
        y0.a.g(t());
        if (this.f7091d) {
            this.a.reevaluateBuffer(A(j2));
        }
    }

    public void v() {
        g();
        w(this.f7098k, this.a);
    }

    public q1.e0 x(float f4, v0.b0 b0Var) {
        q1.e0 j2 = this.f7097j.j(this.f7096i, o(), this.f7093f.a, b0Var);
        for (int i4 = 0; i4 < j2.a; i4++) {
            if (j2.c(i4)) {
                if (j2.f13162c[i4] == null && this.f7096i[i4].c() != -2) {
                    r3 = false;
                }
                y0.a.g(r3);
            } else {
                y0.a.g(j2.f13162c[i4] == null);
            }
        }
        for (q1.y yVar : j2.f13162c) {
            if (yVar != null) {
                yVar.h(f4);
            }
        }
        return j2;
    }

    public void y(t1 t1Var) {
        if (t1Var == this.f7099l) {
            return;
        }
        g();
        this.f7099l = t1Var;
        i();
    }

    public void z(long j2) {
        this.f7102o = j2;
    }
}
