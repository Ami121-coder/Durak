package l2;

import v1.i0;
import v1.m0;
import y0.n0;

/* loaded from: classes.dex */
final class j implements g {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12680b;

    /* renamed from: c, reason: collision with root package name */
    private final long f12681c;

    /* renamed from: d, reason: collision with root package name */
    private final int f12682d;

    /* renamed from: e, reason: collision with root package name */
    private final long f12683e;

    /* renamed from: f, reason: collision with root package name */
    private final long f12684f;

    /* renamed from: g, reason: collision with root package name */
    private final long[] f12685g;

    private j(long j2, int i4, long j4, int i5) {
        this(j2, i4, j4, i5, -1L, null);
    }

    private j(long j2, int i4, long j4, int i5, long j5, long[] jArr) {
        this.a = j2;
        this.f12680b = i4;
        this.f12681c = j4;
        this.f12682d = i5;
        this.f12683e = j5;
        this.f12685g = jArr;
        this.f12684f = j5 != -1 ? j2 + j5 : -1L;
    }

    public static j b(i iVar, long j2) {
        long[] jArr;
        long a = iVar.a();
        if (a == -9223372036854775807L) {
            return null;
        }
        long j4 = iVar.f12676c;
        if (j4 == -1 || (jArr = iVar.f12679f) == null) {
            i0.a aVar = iVar.a;
            return new j(j2, aVar.f14228c, a, aVar.f14231f);
        }
        i0.a aVar2 = iVar.a;
        return new j(j2, aVar2.f14228c, a, aVar2.f14231f, j4, jArr);
    }

    private long c(int i4) {
        return (this.f12681c * i4) / 100;
    }

    @Override // l2.g
    public long a(long j2) {
        long j4 = j2 - this.a;
        if (!h() || j4 <= this.f12680b) {
            return 0L;
        }
        long[] jArr = (long[]) y0.a.i(this.f12685g);
        double d3 = (j4 * 256.0d) / this.f12683e;
        int g4 = n0.g(jArr, (long) d3, true, true);
        long c2 = c(g4);
        long j5 = jArr[g4];
        int i4 = g4 + 1;
        long c4 = c(i4);
        return c2 + Math.round((j5 == (g4 == 99 ? 256L : jArr[i4]) ? 0.0d : (d3 - j5) / (r0 - j5)) * (c4 - c2));
    }

    @Override // v1.m0
    public m0.a d(long j2) {
        if (!h()) {
            return new m0.a(new v1.n0(0L, this.a + this.f12680b));
        }
        long p4 = n0.p(j2, 0L, this.f12681c);
        double d3 = (p4 * 100.0d) / this.f12681c;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i4 = (int) d3;
                double d5 = ((long[]) y0.a.i(this.f12685g))[i4];
                d4 = d5 + ((d3 - i4) * ((i4 == 99 ? 256.0d : r3[i4 + 1]) - d5));
            }
        }
        return new m0.a(new v1.n0(p4, this.a + n0.p(Math.round((d4 / 256.0d) * this.f12683e), this.f12680b, this.f12683e - 1)));
    }

    @Override // l2.g
    public long g() {
        return this.f12684f;
    }

    @Override // v1.m0
    public boolean h() {
        return this.f12685g != null;
    }

    @Override // l2.g
    public int j() {
        return this.f12682d;
    }

    @Override // v1.m0
    public long k() {
        return this.f12681c;
    }
}
