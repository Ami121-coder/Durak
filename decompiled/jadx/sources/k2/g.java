package k2;

import v1.s;

/* loaded from: classes.dex */
final class g {

    /* renamed from: d, reason: collision with root package name */
    private static final long[] f12604d = {128, 64, 32, 16, 8, 4, 2, 1};
    private final byte[] a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    private int f12605b;

    /* renamed from: c, reason: collision with root package name */
    private int f12606c;

    public static long a(byte[] bArr, int i4, boolean z4) {
        long j2 = bArr[0] & 255;
        if (z4) {
            j2 &= ~f12604d[i4 - 1];
        }
        for (int i5 = 1; i5 < i4; i5++) {
            j2 = (j2 << 8) | (bArr[i5] & 255);
        }
        return j2;
    }

    public static int c(int i4) {
        int i5 = 0;
        while (true) {
            long[] jArr = f12604d;
            if (i5 >= jArr.length) {
                return -1;
            }
            if ((jArr[i5] & i4) != 0) {
                return i5 + 1;
            }
            i5++;
        }
    }

    public int b() {
        return this.f12606c;
    }

    public long d(s sVar, boolean z4, boolean z5, int i4) {
        if (this.f12605b == 0) {
            if (!sVar.d(this.a, 0, 1, z4)) {
                return -1L;
            }
            int c2 = c(this.a[0] & 255);
            this.f12606c = c2;
            if (c2 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f12605b = 1;
        }
        int i5 = this.f12606c;
        if (i5 > i4) {
            this.f12605b = 0;
            return -2L;
        }
        if (i5 != 1) {
            sVar.readFully(this.a, 1, i5 - 1);
        }
        this.f12605b = 0;
        return a(this.a, this.f12606c, z5);
    }

    public void e() {
        this.f12605b = 0;
        this.f12606c = 0;
    }
}
