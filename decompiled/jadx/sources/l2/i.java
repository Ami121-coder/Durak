package l2;

import v1.i0;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
final class i {
    public final i0.a a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12675b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12676c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12677d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12678e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f12679f;

    private i(i0.a aVar, long j2, long j4, long[] jArr, int i4, int i5) {
        this.a = new i0.a(aVar);
        this.f12675b = j2;
        this.f12676c = j4;
        this.f12679f = jArr;
        this.f12677d = i4;
        this.f12678e = i5;
    }

    public static i b(i0.a aVar, b0 b0Var) {
        long[] jArr;
        int i4;
        int i5;
        int q4 = b0Var.q();
        int L = (q4 & 1) != 0 ? b0Var.L() : -1;
        long J = (q4 & 2) != 0 ? b0Var.J() : -1L;
        if ((q4 & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i6 = 0; i6 < 100; i6++) {
                jArr2[i6] = b0Var.H();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((q4 & 8) != 0) {
            b0Var.V(4);
        }
        if (b0Var.a() >= 24) {
            b0Var.V(21);
            int K = b0Var.K();
            i5 = K & 4095;
            i4 = (16773120 & K) >> 12;
        } else {
            i4 = -1;
            i5 = -1;
        }
        return new i(aVar, L, J, jArr, i4, i5);
    }

    public long a() {
        long j2 = this.f12675b;
        if (j2 == -1 || j2 == 0) {
            return -9223372036854775807L;
        }
        return n0.R0((j2 * r2.f14232g) - 1, this.a.f14229d);
    }
}
