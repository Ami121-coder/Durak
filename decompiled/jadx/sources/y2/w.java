package y2;

import java.util.Arrays;
import y0.a;

/* loaded from: classes.dex */
final class w {
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f14911b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f14912c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f14913d;

    /* renamed from: e, reason: collision with root package name */
    public int f14914e;

    public w(int i4, int i5) {
        this.a = i4;
        byte[] bArr = new byte[i5 + 3];
        this.f14913d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i4, int i5) {
        if (this.f14911b) {
            int i6 = i5 - i4;
            byte[] bArr2 = this.f14913d;
            int length = bArr2.length;
            int i7 = this.f14914e;
            if (length < i7 + i6) {
                this.f14913d = Arrays.copyOf(bArr2, (i7 + i6) * 2);
            }
            System.arraycopy(bArr, i4, this.f14913d, this.f14914e, i6);
            this.f14914e += i6;
        }
    }

    public boolean b(int i4) {
        if (!this.f14911b) {
            return false;
        }
        this.f14914e -= i4;
        this.f14911b = false;
        this.f14912c = true;
        return true;
    }

    public boolean c() {
        return this.f14912c;
    }

    public void d() {
        this.f14911b = false;
        this.f14912c = false;
    }

    public void e(int i4) {
        a.g(!this.f14911b);
        boolean z4 = i4 == this.a;
        this.f14911b = z4;
        if (z4) {
            this.f14914e = 3;
            this.f14912c = false;
        }
    }
}
