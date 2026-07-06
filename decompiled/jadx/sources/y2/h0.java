package y2;

import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
final class h0 {
    private final int a;

    /* renamed from: d, reason: collision with root package name */
    private boolean f14668d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14669e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f14670f;

    /* renamed from: b, reason: collision with root package name */
    private final y0.g0 f14666b = new y0.g0(0);

    /* renamed from: g, reason: collision with root package name */
    private long f14671g = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    private long f14672h = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    private long f14673i = -9223372036854775807L;

    /* renamed from: c, reason: collision with root package name */
    private final b0 f14667c = new b0();

    h0(int i4) {
        this.a = i4;
    }

    private int a(v1.s sVar) {
        this.f14667c.R(n0.f);
        this.f14668d = true;
        sVar.c();
        return 0;
    }

    private int f(v1.s sVar, v1.l0 l0Var, int i4) {
        int min = (int) Math.min(this.a, sVar.getLength());
        long j2 = 0;
        if (sVar.getPosition() != j2) {
            l0Var.a = j2;
            return 1;
        }
        this.f14667c.Q(min);
        sVar.c();
        sVar.j(this.f14667c.e(), 0, min);
        this.f14671g = g(this.f14667c, i4);
        this.f14669e = true;
        return 0;
    }

    private long g(b0 b0Var, int i4) {
        int g4 = b0Var.g();
        for (int f4 = b0Var.f(); f4 < g4; f4++) {
            if (b0Var.e()[f4] == 71) {
                long c2 = l0.c(b0Var, f4, i4);
                if (c2 != -9223372036854775807L) {
                    return c2;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(v1.s sVar, v1.l0 l0Var, int i4) {
        long length = sVar.getLength();
        int min = (int) Math.min(this.a, length);
        long j2 = length - min;
        if (sVar.getPosition() != j2) {
            l0Var.a = j2;
            return 1;
        }
        this.f14667c.Q(min);
        sVar.c();
        sVar.j(this.f14667c.e(), 0, min);
        this.f14672h = i(this.f14667c, i4);
        this.f14670f = true;
        return 0;
    }

    private long i(b0 b0Var, int i4) {
        int f4 = b0Var.f();
        int g4 = b0Var.g();
        for (int i5 = g4 - 188; i5 >= f4; i5--) {
            if (l0.b(b0Var.e(), f4, g4, i5)) {
                long c2 = l0.c(b0Var, i5, i4);
                if (c2 != -9223372036854775807L) {
                    return c2;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.f14673i;
    }

    public y0.g0 c() {
        return this.f14666b;
    }

    public boolean d() {
        return this.f14668d;
    }

    public int e(v1.s sVar, v1.l0 l0Var, int i4) {
        if (i4 <= 0) {
            return a(sVar);
        }
        if (!this.f14670f) {
            return h(sVar, l0Var, i4);
        }
        if (this.f14672h == -9223372036854775807L) {
            return a(sVar);
        }
        if (!this.f14669e) {
            return f(sVar, l0Var, i4);
        }
        long j2 = this.f14671g;
        if (j2 == -9223372036854775807L) {
            return a(sVar);
        }
        this.f14673i = this.f14666b.c(this.f14672h) - this.f14666b.b(j2);
        return a(sVar);
    }
}
