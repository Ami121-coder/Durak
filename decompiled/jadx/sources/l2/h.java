package l2;

import v1.i0;
import v1.m0;
import y0.b0;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
final class h implements g {
    private final long[] a;

    /* renamed from: b, reason: collision with root package name */
    private final long[] f12671b;

    /* renamed from: c, reason: collision with root package name */
    private final long f12672c;

    /* renamed from: d, reason: collision with root package name */
    private final long f12673d;

    /* renamed from: e, reason: collision with root package name */
    private final int f12674e;

    private h(long[] jArr, long[] jArr2, long j2, long j4, int i4) {
        this.a = jArr;
        this.f12671b = jArr2;
        this.f12672c = j2;
        this.f12673d = j4;
        this.f12674e = i4;
    }

    public static h b(long j2, long j4, i0.a aVar, b0 b0Var) {
        int H;
        b0Var.V(10);
        int q4 = b0Var.q();
        if (q4 <= 0) {
            return null;
        }
        int i4 = aVar.f14229d;
        long S0 = n0.S0(q4, (i4 >= 32000 ? 1152 : 576) * 1000000, i4);
        int N = b0Var.N();
        int N2 = b0Var.N();
        int N3 = b0Var.N();
        b0Var.V(2);
        long j5 = j4 + aVar.f14228c;
        long[] jArr = new long[N];
        long[] jArr2 = new long[N];
        int i5 = 0;
        long j6 = j4;
        while (i5 < N) {
            int i6 = N2;
            long j7 = j5;
            jArr[i5] = (i5 * S0) / N;
            jArr2[i5] = Math.max(j6, j7);
            if (N3 == 1) {
                H = b0Var.H();
            } else if (N3 == 2) {
                H = b0Var.N();
            } else if (N3 == 3) {
                H = b0Var.K();
            } else {
                if (N3 != 4) {
                    return null;
                }
                H = b0Var.L();
            }
            j6 += H * i6;
            i5++;
            N = N;
            N2 = i6;
            j5 = j7;
        }
        if (j2 != -1 && j2 != j6) {
            n.h("VbriSeeker", "VBRI data size mismatch: " + j2 + ", " + j6);
        }
        return new h(jArr, jArr2, S0, j6, aVar.f14231f);
    }

    @Override // l2.g
    public long a(long j2) {
        return this.a[n0.g(this.f12671b, j2, true, true)];
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        int g4 = n0.g(this.a, j2, true, true);
        v1.n0 n0Var = new v1.n0(this.a[g4], this.f12671b[g4]);
        if (n0Var.a >= j2 || g4 == this.a.length - 1) {
            return new m0.a(n0Var);
        }
        int i4 = g4 + 1;
        return new m0.a(n0Var, new v1.n0(this.a[i4], this.f12671b[i4]));
    }

    @Override // l2.g
    public long g() {
        return this.f12673d;
    }

    @Override // v1.m0
    public boolean h() {
        return true;
    }

    @Override // l2.g
    public int j() {
        return this.f12674e;
    }

    @Override // v1.m0
    public long k() {
        return this.f12672c;
    }
}
