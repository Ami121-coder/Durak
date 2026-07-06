package y2;

import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
final class a0 {

    /* renamed from: c, reason: collision with root package name */
    private boolean f14619c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f14620d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14621e;
    private final y0.g0 a = new y0.g0(0);

    /* renamed from: f, reason: collision with root package name */
    private long f14622f = -9223372036854775807L;

    /* renamed from: g, reason: collision with root package name */
    private long f14623g = -9223372036854775807L;

    /* renamed from: h, reason: collision with root package name */
    private long f14624h = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    private final b0 f14618b = new b0();

    a0() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(v1.s sVar) {
        this.f14618b.R(n0.f);
        this.f14619c = true;
        sVar.c();
        return 0;
    }

    private int f(byte[] bArr, int i4) {
        return (bArr[i4 + 3] & 255) | ((bArr[i4] & 255) << 24) | ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4 + 2] & 255) << 8);
    }

    private int h(v1.s sVar, v1.l0 l0Var) {
        int min = (int) Math.min(20000L, sVar.getLength());
        long j2 = 0;
        if (sVar.getPosition() != j2) {
            l0Var.a = j2;
            return 1;
        }
        this.f14618b.Q(min);
        sVar.c();
        sVar.j(this.f14618b.e(), 0, min);
        this.f14622f = i(this.f14618b);
        this.f14620d = true;
        return 0;
    }

    private long i(b0 b0Var) {
        int g4 = b0Var.g();
        for (int f4 = b0Var.f(); f4 < g4 - 3; f4++) {
            if (f(b0Var.e(), f4) == 442) {
                b0Var.U(f4 + 4);
                long l4 = l(b0Var);
                if (l4 != -9223372036854775807L) {
                    return l4;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(v1.s sVar, v1.l0 l0Var) {
        long length = sVar.getLength();
        int min = (int) Math.min(20000L, length);
        long j2 = length - min;
        if (sVar.getPosition() != j2) {
            l0Var.a = j2;
            return 1;
        }
        this.f14618b.Q(min);
        sVar.c();
        sVar.j(this.f14618b.e(), 0, min);
        this.f14623g = k(this.f14618b);
        this.f14621e = true;
        return 0;
    }

    private long k(b0 b0Var) {
        int f4 = b0Var.f();
        for (int g4 = b0Var.g() - 4; g4 >= f4; g4--) {
            if (f(b0Var.e(), g4) == 442) {
                b0Var.U(g4 + 4);
                long l4 = l(b0Var);
                if (l4 != -9223372036854775807L) {
                    return l4;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(b0 b0Var) {
        int f4 = b0Var.f();
        if (b0Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        b0Var.l(bArr, 0, 9);
        b0Var.U(f4);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        byte b2 = bArr[0];
        long j2 = (((b2 & 56) >> 3) << 30) | ((b2 & 3) << 28) | ((bArr[1] & 255) << 20);
        byte b5 = bArr[2];
        return j2 | (((b5 & 248) >> 3) << 15) | ((b5 & 3) << 13) | ((bArr[3] & 255) << 5) | ((bArr[4] & 248) >> 3);
    }

    public long c() {
        return this.f14624h;
    }

    public y0.g0 d() {
        return this.a;
    }

    public boolean e() {
        return this.f14619c;
    }

    public int g(v1.s sVar, v1.l0 l0Var) {
        if (!this.f14621e) {
            return j(sVar, l0Var);
        }
        if (this.f14623g == -9223372036854775807L) {
            return b(sVar);
        }
        if (!this.f14620d) {
            return h(sVar, l0Var);
        }
        long j2 = this.f14622f;
        if (j2 == -9223372036854775807L) {
            return b(sVar);
        }
        this.f14624h = this.a.c(this.f14623g) - this.a.b(j2);
        return b(sVar);
    }
}
