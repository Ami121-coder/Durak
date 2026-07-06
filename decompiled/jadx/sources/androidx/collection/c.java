package androidx.collection;

/* loaded from: classes.dex */
public final class c {
    private int[] a;

    /* renamed from: b, reason: collision with root package name */
    private int f3142b;

    /* renamed from: c, reason: collision with root package name */
    private int f3143c;

    /* renamed from: d, reason: collision with root package name */
    private int f3144d;

    public c() {
        this(8);
    }

    public c(int i4) {
        if (i4 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        if (i4 > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
        i4 = Integer.bitCount(i4) != 1 ? Integer.highestOneBit(i4 - 1) << 1 : i4;
        this.f3144d = i4 - 1;
        this.a = new int[i4];
    }

    private void c() {
        int[] iArr = this.a;
        int length = iArr.length;
        int i4 = this.f3142b;
        int i5 = length - i4;
        int i6 = length << 1;
        if (i6 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i6];
        System.arraycopy(iArr, i4, iArr2, 0, i5);
        System.arraycopy(this.a, 0, iArr2, i5, this.f3142b);
        this.a = iArr2;
        this.f3142b = 0;
        this.f3143c = length;
        this.f3144d = i6 - 1;
    }

    public void a(int i4) {
        int[] iArr = this.a;
        int i5 = this.f3143c;
        iArr[i5] = i4;
        int i6 = this.f3144d & (i5 + 1);
        this.f3143c = i6;
        if (i6 == this.f3142b) {
            c();
        }
    }

    public void b() {
        this.f3143c = this.f3142b;
    }

    public boolean d() {
        return this.f3142b == this.f3143c;
    }

    public int e() {
        int i4 = this.f3142b;
        if (i4 == this.f3143c) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i5 = this.a[i4];
        this.f3142b = (i4 + 1) & this.f3144d;
        return i5;
    }
}
