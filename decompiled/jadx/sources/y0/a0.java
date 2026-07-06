package y0;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class a0 {
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    private int f14564b;

    /* renamed from: c, reason: collision with root package name */
    private int f14565c;

    /* renamed from: d, reason: collision with root package name */
    private int f14566d;

    public a0() {
        this.a = n0.f;
    }

    public a0(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public a0(byte[] bArr, int i4) {
        this.a = bArr;
        this.f14566d = i4;
    }

    private void a() {
        int i4;
        int i5 = this.f14564b;
        a.g(i5 >= 0 && (i5 < (i4 = this.f14566d) || (i5 == i4 && this.f14565c == 0)));
    }

    public int b() {
        return ((this.f14566d - this.f14564b) * 8) - this.f14565c;
    }

    public void c() {
        if (this.f14565c == 0) {
            return;
        }
        this.f14565c = 0;
        this.f14564b++;
        a();
    }

    public int d() {
        a.g(this.f14565c == 0);
        return this.f14564b;
    }

    public int e() {
        return (this.f14564b * 8) + this.f14565c;
    }

    public void f(int i4, int i5) {
        if (i5 < 32) {
            i4 &= (1 << i5) - 1;
        }
        int min = Math.min(8 - this.f14565c, i5);
        int i6 = this.f14565c;
        int i7 = (8 - i6) - min;
        byte[] bArr = this.a;
        int i8 = this.f14564b;
        byte b2 = (byte) (((65280 >> i6) | ((1 << i7) - 1)) & bArr[i8]);
        bArr[i8] = b2;
        int i9 = i5 - min;
        bArr[i8] = (byte) (b2 | ((i4 >>> i9) << i7));
        int i10 = i8 + 1;
        while (i9 > 8) {
            this.a[i10] = (byte) (i4 >>> (i9 - 8));
            i9 -= 8;
            i10++;
        }
        int i11 = 8 - i9;
        byte[] bArr2 = this.a;
        byte b5 = (byte) (bArr2[i10] & ((1 << i11) - 1));
        bArr2[i10] = b5;
        bArr2[i10] = (byte) (((i4 & ((1 << i9) - 1)) << i11) | b5);
        r(i5);
        a();
    }

    public boolean g() {
        boolean z4 = (this.a[this.f14564b] & (128 >> this.f14565c)) != 0;
        q();
        return z4;
    }

    public int h(int i4) {
        int i5;
        if (i4 == 0) {
            return 0;
        }
        this.f14565c += i4;
        int i6 = 0;
        while (true) {
            i5 = this.f14565c;
            if (i5 <= 8) {
                break;
            }
            int i7 = i5 - 8;
            this.f14565c = i7;
            byte[] bArr = this.a;
            int i8 = this.f14564b;
            this.f14564b = i8 + 1;
            i6 |= (bArr[i8] & 255) << i7;
        }
        byte[] bArr2 = this.a;
        int i9 = this.f14564b;
        int i10 = ((-1) >>> (32 - i4)) & (i6 | ((bArr2[i9] & 255) >> (8 - i5)));
        if (i5 == 8) {
            this.f14565c = 0;
            this.f14564b = i9 + 1;
        }
        a();
        return i10;
    }

    public void i(byte[] bArr, int i4, int i5) {
        int i6 = (i5 >> 3) + i4;
        while (i4 < i6) {
            byte[] bArr2 = this.a;
            int i7 = this.f14564b;
            int i8 = i7 + 1;
            this.f14564b = i8;
            byte b2 = bArr2[i7];
            int i9 = this.f14565c;
            byte b5 = (byte) (b2 << i9);
            bArr[i4] = b5;
            bArr[i4] = (byte) (((255 & bArr2[i8]) >> (8 - i9)) | b5);
            i4++;
        }
        int i10 = i5 & 7;
        if (i10 == 0) {
            return;
        }
        byte b6 = (byte) (bArr[i6] & (255 >> i10));
        bArr[i6] = b6;
        int i11 = this.f14565c;
        if (i11 + i10 > 8) {
            byte[] bArr3 = this.a;
            int i12 = this.f14564b;
            this.f14564b = i12 + 1;
            bArr[i6] = (byte) (b6 | ((bArr3[i12] & 255) << i11));
            this.f14565c = i11 - 8;
        }
        int i13 = this.f14565c + i10;
        this.f14565c = i13;
        byte[] bArr4 = this.a;
        int i14 = this.f14564b;
        bArr[i6] = (byte) (((byte) (((255 & bArr4[i14]) >> (8 - i13)) << (8 - i10))) | bArr[i6]);
        if (i13 == 8) {
            this.f14565c = 0;
            this.f14564b = i14 + 1;
        }
        a();
    }

    public long j(int i4) {
        return i4 <= 32 ? n0.h1(h(i4)) : n0.g1(h(i4 - 32), h(32));
    }

    public void k(byte[] bArr, int i4, int i5) {
        a.g(this.f14565c == 0);
        System.arraycopy(this.a, this.f14564b, bArr, i4, i5);
        this.f14564b += i5;
        a();
    }

    public String l(int i4, Charset charset) {
        byte[] bArr = new byte[i4];
        k(bArr, 0, i4);
        return new String(bArr, charset);
    }

    public void m(b0 b0Var) {
        o(b0Var.e(), b0Var.g());
        p(b0Var.f() * 8);
    }

    public void n(byte[] bArr) {
        o(bArr, bArr.length);
    }

    public void o(byte[] bArr, int i4) {
        this.a = bArr;
        this.f14564b = 0;
        this.f14565c = 0;
        this.f14566d = i4;
    }

    public void p(int i4) {
        int i5 = i4 / 8;
        this.f14564b = i5;
        this.f14565c = i4 - (i5 * 8);
        a();
    }

    public void q() {
        int i4 = this.f14565c + 1;
        this.f14565c = i4;
        if (i4 == 8) {
            this.f14565c = 0;
            this.f14564b++;
        }
        a();
    }

    public void r(int i4) {
        int i5 = i4 / 8;
        int i6 = this.f14564b + i5;
        this.f14564b = i6;
        int i7 = this.f14565c + (i4 - (i5 * 8));
        this.f14565c = i7;
        if (i7 > 7) {
            this.f14564b = i6 + 1;
            this.f14565c = i7 - 8;
        }
        a();
    }

    public void s(int i4) {
        a.g(this.f14565c == 0);
        this.f14564b += i4;
        a();
    }
}
