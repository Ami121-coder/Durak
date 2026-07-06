package y0;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class p {
    private int a;

    /* renamed from: b, reason: collision with root package name */
    private int f14610b;

    /* renamed from: c, reason: collision with root package name */
    private int f14611c;

    /* renamed from: d, reason: collision with root package name */
    private long[] f14612d;

    /* renamed from: e, reason: collision with root package name */
    private int f14613e;

    public p() {
        this(16);
    }

    public p(int i4) {
        a.a(i4 >= 0 && i4 <= 1073741824);
        i4 = i4 == 0 ? 1 : i4;
        i4 = Integer.bitCount(i4) != 1 ? Integer.highestOneBit(i4 - 1) << 1 : i4;
        this.a = 0;
        this.f14610b = -1;
        this.f14611c = 0;
        long[] jArr = new long[i4];
        this.f14612d = jArr;
        this.f14613e = jArr.length - 1;
    }

    public void a() {
        this.a = 0;
        this.f14610b = -1;
        this.f14611c = 0;
    }

    public long b() {
        if (this.f14611c != 0) {
            return this.f14612d[this.a];
        }
        throw new NoSuchElementException();
    }

    public boolean c() {
        return this.f14611c == 0;
    }

    public long d() {
        int i4 = this.f14611c;
        if (i4 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f14612d;
        int i5 = this.a;
        long j2 = jArr[i5];
        this.a = this.f14613e & (i5 + 1);
        this.f14611c = i4 - 1;
        return j2;
    }
}
