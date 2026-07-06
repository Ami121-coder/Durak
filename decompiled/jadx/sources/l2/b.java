package l2;

import java.math.RoundingMode;
import v1.m0;
import y0.n0;
import y0.o;

/* loaded from: classes.dex */
final class b implements g {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    private final o f12665b;

    /* renamed from: c, reason: collision with root package name */
    private final o f12666c;

    /* renamed from: d, reason: collision with root package name */
    private final int f12667d;

    /* renamed from: e, reason: collision with root package name */
    private long f12668e;

    public b(long j2, long j4, long j5) {
        this.f12668e = j2;
        this.a = j5;
        o oVar = new o();
        this.f12665b = oVar;
        o oVar2 = new o();
        this.f12666c = oVar2;
        oVar.a(0L);
        oVar2.a(j4);
        int i4 = -2147483647;
        if (j2 == -9223372036854775807L) {
            this.f12667d = -2147483647;
            return;
        }
        long U0 = n0.U0(j4 - j5, 8L, j2, RoundingMode.HALF_UP);
        if (U0 > 0 && U0 <= 2147483647L) {
            i4 = (int) U0;
        }
        this.f12667d = i4;
    }

    @Override // l2.g
    public long a(long j2) {
        return this.f12665b.b(n0.e(this.f12666c, j2, true, true));
    }

    public boolean b(long j2) {
        o oVar = this.f12665b;
        return j2 - oVar.b(oVar.c() - 1) < 100000;
    }

    public void c(long j2, long j4) {
        if (b(j2)) {
            return;
        }
        this.f12665b.a(j2);
        this.f12666c.a(j4);
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        int e4 = n0.e(this.f12665b, j2, true, true);
        v1.n0 n0Var = new v1.n0(this.f12665b.b(e4), this.f12666c.b(e4));
        if (n0Var.a == j2 || e4 == this.f12665b.c() - 1) {
            return new m0.a(n0Var);
        }
        int i4 = e4 + 1;
        return new m0.a(n0Var, new v1.n0(this.f12665b.b(i4), this.f12666c.b(i4)));
    }

    void e(long j2) {
        this.f12668e = j2;
    }

    @Override // l2.g
    public long g() {
        return this.a;
    }

    @Override // v1.m0
    public boolean h() {
        return true;
    }

    @Override // l2.g
    public int j() {
        return this.f12667d;
    }

    @Override // v1.m0
    public long k() {
        return this.f12668e;
    }
}
