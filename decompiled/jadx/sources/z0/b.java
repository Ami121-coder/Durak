package z0;

/* loaded from: classes.dex */
public final class b {
    private byte[] a;

    /* renamed from: b, reason: collision with root package name */
    private int f14969b;

    /* renamed from: c, reason: collision with root package name */
    private int f14970c;

    /* renamed from: d, reason: collision with root package name */
    private int f14971d;

    public b(byte[] bArr, int i4, int i5) {
        i(bArr, i4, i5);
    }

    private void a() {
        int i4;
        int i5 = this.f14970c;
        y0.a.g(i5 >= 0 && (i5 < (i4 = this.f14969b) || (i5 == i4 && this.f14971d == 0)));
    }

    private int f() {
        int i4 = 0;
        while (!d()) {
            i4++;
        }
        return ((1 << i4) - 1) + (i4 > 0 ? e(i4) : 0);
    }

    private boolean j(int i4) {
        if (2 <= i4 && i4 < this.f14969b) {
            byte[] bArr = this.a;
            if (bArr[i4] == 3 && bArr[i4 - 2] == 0 && bArr[i4 - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public boolean b(int i4) {
        int i5 = this.f14970c;
        int i6 = i4 / 8;
        int i7 = i5 + i6;
        int i8 = (this.f14971d + i4) - (i6 * 8);
        if (i8 > 7) {
            i7++;
            i8 -= 8;
        }
        while (true) {
            i5++;
            if (i5 > i7 || i7 >= this.f14969b) {
                break;
            }
            if (j(i5)) {
                i7++;
                i5 += 2;
            }
        }
        int i9 = this.f14969b;
        if (i7 >= i9) {
            return i7 == i9 && i8 == 0;
        }
        return true;
    }

    public boolean c() {
        int i4 = this.f14970c;
        int i5 = this.f14971d;
        int i6 = 0;
        while (this.f14970c < this.f14969b && !d()) {
            i6++;
        }
        boolean z4 = this.f14970c == this.f14969b;
        this.f14970c = i4;
        this.f14971d = i5;
        return !z4 && b((i6 * 2) + 1);
    }

    public boolean d() {
        boolean z4 = (this.a[this.f14970c] & (128 >> this.f14971d)) != 0;
        k();
        return z4;
    }

    public int e(int i4) {
        int i5;
        this.f14971d += i4;
        int i6 = 0;
        while (true) {
            i5 = this.f14971d;
            if (i5 <= 8) {
                break;
            }
            int i7 = i5 - 8;
            this.f14971d = i7;
            byte[] bArr = this.a;
            int i8 = this.f14970c;
            i6 |= (bArr[i8] & 255) << i7;
            if (!j(i8 + 1)) {
                r3 = 1;
            }
            this.f14970c = i8 + r3;
        }
        byte[] bArr2 = this.a;
        int i9 = this.f14970c;
        int i10 = ((-1) >>> (32 - i4)) & (i6 | ((bArr2[i9] & 255) >> (8 - i5)));
        if (i5 == 8) {
            this.f14971d = 0;
            this.f14970c = i9 + (j(i9 + 1) ? 2 : 1);
        }
        a();
        return i10;
    }

    public int g() {
        int f4 = f();
        return (f4 % 2 == 0 ? -1 : 1) * ((f4 + 1) / 2);
    }

    public int h() {
        return f();
    }

    public void i(byte[] bArr, int i4, int i5) {
        this.a = bArr;
        this.f14970c = i4;
        this.f14969b = i5;
        this.f14971d = 0;
        a();
    }

    public void k() {
        int i4 = this.f14971d + 1;
        this.f14971d = i4;
        if (i4 == 8) {
            this.f14971d = 0;
            int i5 = this.f14970c;
            this.f14970c = i5 + (j(i5 + 1) ? 2 : 1);
        }
        a();
    }

    public void l(int i4) {
        int i5 = this.f14970c;
        int i6 = i4 / 8;
        int i7 = i5 + i6;
        this.f14970c = i7;
        int i8 = this.f14971d + (i4 - (i6 * 8));
        this.f14971d = i8;
        if (i8 > 7) {
            this.f14970c = i7 + 1;
            this.f14971d = i8 - 8;
        }
        while (true) {
            i5++;
            if (i5 > this.f14970c) {
                a();
                return;
            } else if (j(i5)) {
                this.f14970c++;
                i5 += 2;
            }
        }
    }
}
