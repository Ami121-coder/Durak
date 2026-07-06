package y2;

import com.badlogic.gdx.Input;
import v1.e;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
final class g0 extends e {

    /* loaded from: classes.dex */
    private static final class a implements e.f {
        private final y0.g0 a;

        /* renamed from: b, reason: collision with root package name */
        private final b0 f14663b = new b0();

        /* renamed from: c, reason: collision with root package name */
        private final int f14664c;

        /* renamed from: d, reason: collision with root package name */
        private final int f14665d;

        public a(int i4, y0.g0 g0Var, int i5) {
            this.f14664c = i4;
            this.a = g0Var;
            this.f14665d = i5;
        }

        private e.C0138e c(b0 b0Var, long j2, long j4) {
            int a;
            int a3;
            int g4 = b0Var.g();
            long j5 = -1;
            long j6 = -1;
            long j7 = -9223372036854775807L;
            while (b0Var.a() >= 188 && (a3 = (a = l0.a(b0Var.e(), b0Var.f(), g4)) + Input.Keys.F18) <= g4) {
                long c2 = l0.c(b0Var, a, this.f14664c);
                if (c2 != -9223372036854775807L) {
                    long b2 = this.a.b(c2);
                    if (b2 > j2) {
                        return j7 == -9223372036854775807L ? e.C0138e.d(b2, j4) : e.C0138e.e(j4 + j6);
                    }
                    if (100000 + b2 > j2) {
                        return e.C0138e.e(j4 + a);
                    }
                    j6 = a;
                    j7 = b2;
                }
                b0Var.U(a3);
                j5 = a3;
            }
            return j7 != -9223372036854775807L ? e.C0138e.f(j7, j4 + j5) : e.C0138e.f14191d;
        }

        @Override // v1.e.f
        public e.C0138e a(v1.s sVar, long j2) {
            long position = sVar.getPosition();
            int min = (int) Math.min(this.f14665d, sVar.getLength() - position);
            this.f14663b.Q(min);
            sVar.j(this.f14663b.e(), 0, min);
            return c(this.f14663b, j2, position);
        }

        @Override // v1.e.f
        public void b() {
            this.f14663b.R(n0.f);
        }
    }

    public g0(y0.g0 g0Var, long j2, long j4, int i4, int i5) {
        super(new e.b(), new a(i4, g0Var, i5), j2, 0L, j2 + 1, 0L, j4, 188L, 940);
    }
}
