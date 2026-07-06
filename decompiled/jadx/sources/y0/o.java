package y0;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class o {
    private int a;

    /* renamed from: b, reason: collision with root package name */
    private long[] f14609b;

    public o() {
        this(32);
    }

    public o(int i4) {
        this.f14609b = new long[i4];
    }

    public void a(long j2) {
        int i4 = this.a;
        long[] jArr = this.f14609b;
        if (i4 == jArr.length) {
            this.f14609b = Arrays.copyOf(jArr, i4 * 2);
        }
        long[] jArr2 = this.f14609b;
        int i5 = this.a;
        this.a = i5 + 1;
        jArr2[i5] = j2;
    }

    public long b(int i4) {
        if (i4 >= 0 && i4 < this.a) {
            return this.f14609b[i4];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i4 + ", size is " + this.a);
    }

    public int c() {
        return this.a;
    }
}
