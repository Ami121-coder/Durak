package z2;

import android.util.Pair;
import androidx.media3.common.ParserException;
import v1.s;
import y0.b0;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
abstract class d {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final long f14998b;

        private a(int i4, long j2) {
            this.a = i4;
            this.f14998b = j2;
        }

        public static a a(s sVar, b0 b0Var) {
            sVar.j(b0Var.e(), 0, 8);
            b0Var.U(0);
            return new a(b0Var.q(), b0Var.x());
        }
    }

    public static boolean a(s sVar) {
        b0 b0Var = new b0(8);
        int i4 = a.a(sVar, b0Var).a;
        if (i4 != 1380533830 && i4 != 1380333108) {
            return false;
        }
        sVar.j(b0Var.e(), 0, 4);
        b0Var.U(0);
        int q4 = b0Var.q();
        if (q4 == 1463899717) {
            return true;
        }
        n.c("WavHeaderReader", "Unsupported form type: " + q4);
        return false;
    }

    public static c b(s sVar) {
        byte[] bArr;
        b0 b0Var = new b0(16);
        a d3 = d(1718449184, sVar, b0Var);
        y0.a.g(d3.f14998b >= 16);
        sVar.j(b0Var.e(), 0, 16);
        b0Var.U(0);
        int z4 = b0Var.z();
        int z5 = b0Var.z();
        int y4 = b0Var.y();
        int y5 = b0Var.y();
        int z6 = b0Var.z();
        int z7 = b0Var.z();
        int i4 = ((int) d3.f14998b) - 16;
        if (i4 > 0) {
            byte[] bArr2 = new byte[i4];
            sVar.j(bArr2, 0, i4);
            bArr = bArr2;
        } else {
            bArr = n0.f;
        }
        sVar.h((int) (sVar.e() - sVar.getPosition()));
        return new c(z4, z5, y4, y5, z6, z7, bArr);
    }

    public static long c(s sVar) {
        b0 b0Var = new b0(8);
        a a3 = a.a(sVar, b0Var);
        if (a3.a != 1685272116) {
            sVar.c();
            return -1L;
        }
        sVar.f(8);
        b0Var.U(0);
        sVar.j(b0Var.e(), 0, 8);
        long v4 = b0Var.v();
        sVar.h(((int) a3.f14998b) + 8);
        return v4;
    }

    private static a d(int i4, s sVar, b0 b0Var) {
        a a3 = a.a(sVar, b0Var);
        while (a3.a != i4) {
            n.h("WavHeaderReader", "Ignoring unknown WAV chunk: " + a3.a);
            long j2 = a3.f14998b;
            long j4 = 8 + j2;
            if (j2 % 2 != 0) {
                j4 = 9 + j2;
            }
            if (j4 > 2147483647L) {
                throw ParserException.d("Chunk is too large (~2GB+) to skip; id: " + a3.a);
            }
            sVar.h((int) j4);
            a3 = a.a(sVar, b0Var);
        }
        return a3;
    }

    public static Pair e(s sVar) {
        sVar.c();
        a d3 = d(1684108385, sVar, new b0(8));
        sVar.h(8);
        return Pair.create(Long.valueOf(sVar.getPosition()), Long.valueOf(d3.f14998b));
    }
}
