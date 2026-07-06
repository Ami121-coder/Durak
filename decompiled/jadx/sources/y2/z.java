package y2;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import v1.e;
import y0.b0;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class z extends e {

    /* loaded from: classes.dex */
    private static final class b implements e.f {
        private final y0.g0 a;

        /* renamed from: b, reason: collision with root package name */
        private final b0 f14928b;

        private b(y0.g0 g0Var) {
            this.a = g0Var;
            this.f14928b = new b0();
        }

        private e.C0138e c(b0 b0Var, long j2, long j4) {
            int i4 = -1;
            int i5 = -1;
            long j5 = -9223372036854775807L;
            while (b0Var.a() >= 4) {
                if (z.k(b0Var.e(), b0Var.f()) != 442) {
                    b0Var.V(1);
                } else {
                    b0Var.V(4);
                    long l4 = a0.l(b0Var);
                    if (l4 != -9223372036854775807L) {
                        long b2 = this.a.b(l4);
                        if (b2 > j2) {
                            return j5 == -9223372036854775807L ? e.C0138e.d(b2, j4) : e.C0138e.e(j4 + i5);
                        }
                        if (100000 + b2 > j2) {
                            return e.C0138e.e(j4 + b0Var.f());
                        }
                        i5 = b0Var.f();
                        j5 = b2;
                    }
                    d(b0Var);
                    i4 = b0Var.f();
                }
            }
            return j5 != -9223372036854775807L ? e.C0138e.f(j5, j4 + i4) : e.C0138e.f14191d;
        }

        private static void d(b0 b0Var) {
            int k4;
            int g4 = b0Var.g();
            if (b0Var.a() < 10) {
                b0Var.U(g4);
                return;
            }
            b0Var.V(9);
            int H = b0Var.H() & 7;
            if (b0Var.a() < H) {
                b0Var.U(g4);
                return;
            }
            b0Var.V(H);
            if (b0Var.a() < 4) {
                b0Var.U(g4);
                return;
            }
            if (z.k(b0Var.e(), b0Var.f()) == 443) {
                b0Var.V(4);
                int N = b0Var.N();
                if (b0Var.a() < N) {
                    b0Var.U(g4);
                    return;
                }
                b0Var.V(N);
            }
            while (b0Var.a() >= 4 && (k4 = z.k(b0Var.e(), b0Var.f())) != 442 && k4 != 441 && (k4 >>> 8) == 1) {
                b0Var.V(4);
                if (b0Var.a() < 2) {
                    b0Var.U(g4);
                    return;
                }
                b0Var.U(Math.min(b0Var.g(), b0Var.f() + b0Var.N()));
            }
        }

        @Override // v1.e.f
        public e.C0138e a(v1.s sVar, long j2) {
            long position = sVar.getPosition();
            int min = (int) Math.min(20000L, sVar.getLength() - position);
            this.f14928b.Q(min);
            sVar.j(this.f14928b.e(), 0, min);
            return c(this.f14928b, j2, position);
        }

        @Override // v1.e.f
        public void b() {
            this.f14928b.R(n0.f);
        }
    }

    public z(y0.g0 g0Var, long j2, long j4) {
        super(new e.b(), new b(g0Var), j2, 0L, j2 + 1, 0L, j4, 188L, AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i4) {
        return (bArr[i4 + 3] & 255) | ((bArr[i4] & 255) << 24) | ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4 + 2] & 255) << 8);
    }
}
