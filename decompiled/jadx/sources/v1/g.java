package v1;

/* loaded from: classes.dex */
public abstract class g {
    public static void a(long j2, y0.b0 b0Var, s0[] s0VarArr) {
        while (true) {
            if (b0Var.a() <= 1) {
                return;
            }
            int c2 = c(b0Var);
            int c4 = c(b0Var);
            int f4 = b0Var.f() + c4;
            if (c4 == -1 || c4 > b0Var.a()) {
                y0.n.h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                f4 = b0Var.g();
            } else if (c2 == 4 && c4 >= 8) {
                int H = b0Var.H();
                int N = b0Var.N();
                int q4 = N == 49 ? b0Var.q() : 0;
                int H2 = b0Var.H();
                if (N == 47) {
                    b0Var.V(1);
                }
                boolean z4 = H == 181 && (N == 49 || N == 47) && H2 == 3;
                if (N == 49) {
                    z4 &= q4 == 1195456820;
                }
                if (z4) {
                    b(j2, b0Var, s0VarArr);
                }
            }
            b0Var.U(f4);
        }
    }

    public static void b(long j2, y0.b0 b0Var, s0[] s0VarArr) {
        int H = b0Var.H();
        if ((H & 64) != 0) {
            b0Var.V(1);
            int i4 = (H & 31) * 3;
            int f4 = b0Var.f();
            for (s0 s0Var : s0VarArr) {
                b0Var.U(f4);
                s0Var.e(b0Var, i4);
                y0.a.g(j2 != -9223372036854775807L);
                s0Var.a(j2, 1, i4, 0, null);
            }
        }
    }

    private static int c(y0.b0 b0Var) {
        int i4 = 0;
        while (b0Var.a() != 0) {
            int H = b0Var.H();
            i4 += H;
            if (H != 255) {
                return i4;
            }
        }
        return -1;
    }
}
