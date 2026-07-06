package v1;

import java.util.Arrays;
import v1.m0;

/* loaded from: classes.dex */
public final class h implements m0 {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f14207b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f14208c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f14209d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f14210e;

    /* renamed from: f, reason: collision with root package name */
    private final long f14211f;

    public h(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f14207b = iArr;
        this.f14208c = jArr;
        this.f14209d = jArr2;
        this.f14210e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length > 0) {
            this.f14211f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f14211f = 0L;
        }
    }

    public int b(long j2) {
        return y0.n0.g(this.f14210e, j2, true, true);
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        int b2 = b(j2);
        n0 n0Var = new n0(this.f14210e[b2], this.f14208c[b2]);
        if (n0Var.a >= j2 || b2 == this.a - 1) {
            return new m0.a(n0Var);
        }
        int i4 = b2 + 1;
        return new m0.a(n0Var, new n0(this.f14210e[i4], this.f14208c[i4]));
    }

    @Override // v1.m0
    public boolean h() {
        return true;
    }

    @Override // v1.m0
    public long k() {
        return this.f14211f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.f14207b) + ", offsets=" + Arrays.toString(this.f14208c) + ", timeUs=" + Arrays.toString(this.f14210e) + ", durationsUs=" + Arrays.toString(this.f14209d) + ")";
    }
}
