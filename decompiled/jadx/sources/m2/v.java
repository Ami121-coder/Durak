package m2;

import y0.n0;

/* loaded from: classes.dex */
final class v {
    public final s a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12785b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f12786c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f12787d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12788e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f12789f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f12790g;

    /* renamed from: h, reason: collision with root package name */
    public final long f12791h;

    public v(s sVar, long[] jArr, int[] iArr, int i4, long[] jArr2, int[] iArr2, long j2) {
        y0.a.a(iArr.length == jArr2.length);
        y0.a.a(jArr.length == jArr2.length);
        y0.a.a(iArr2.length == jArr2.length);
        this.a = sVar;
        this.f12786c = jArr;
        this.f12787d = iArr;
        this.f12788e = i4;
        this.f12789f = jArr2;
        this.f12790g = iArr2;
        this.f12791h = j2;
        this.f12785b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j2) {
        for (int g4 = n0.g(this.f12789f, j2, true, false); g4 >= 0; g4--) {
            if ((this.f12790g[g4] & 1) != 0) {
                return g4;
            }
        }
        return -1;
    }

    public int b(long j2) {
        for (int d3 = n0.d(this.f12789f, j2, true, false); d3 < this.f12789f.length; d3++) {
            if ((this.f12790g[d3] & 1) != 0) {
                return d3;
            }
        }
        return -1;
    }
}
