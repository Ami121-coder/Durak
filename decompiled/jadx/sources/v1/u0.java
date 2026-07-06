package v1;

/* loaded from: classes.dex */
public final class u0 {
    private final byte[] a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14270b;

    /* renamed from: c, reason: collision with root package name */
    private int f14271c;

    /* renamed from: d, reason: collision with root package name */
    private int f14272d;

    public u0(byte[] bArr) {
        this.a = bArr;
        this.f14270b = bArr.length;
    }

    private void a() {
        int i4;
        int i5 = this.f14271c;
        y0.a.g(i5 >= 0 && (i5 < (i4 = this.f14270b) || (i5 == i4 && this.f14272d == 0)));
    }

    public int b() {
        return (this.f14271c * 8) + this.f14272d;
    }

    public boolean c() {
        boolean z4 = (((this.a[this.f14271c] & 255) >> this.f14272d) & 1) == 1;
        e(1);
        return z4;
    }

    public int d(int i4) {
        int i5 = this.f14271c;
        int min = Math.min(i4, 8 - this.f14272d);
        int i6 = i5 + 1;
        int i7 = ((this.a[i5] & 255) >> this.f14272d) & (255 >> (8 - min));
        while (min < i4) {
            i7 |= (this.a[i6] & 255) << min;
            min += 8;
            i6++;
        }
        int i8 = i7 & ((-1) >>> (32 - i4));
        e(i4);
        return i8;
    }

    public void e(int i4) {
        int i5 = i4 / 8;
        int i6 = this.f14271c + i5;
        this.f14271c = i6;
        int i7 = this.f14272d + (i4 - (i5 * 8));
        this.f14272d = i7;
        if (i7 > 7) {
            this.f14271c = i6 + 1;
            this.f14272d = i7 - 8;
        }
        a();
    }
}
