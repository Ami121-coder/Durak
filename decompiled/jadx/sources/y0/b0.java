package y0;

import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Chars;
import com.google.common.primitives.UnsignedBytes;
import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: d, reason: collision with root package name */
    private static final char[] f14570d = {'\r', '\n'};

    /* renamed from: e, reason: collision with root package name */
    private static final char[] f14571e = {'\n'};

    /* renamed from: f, reason: collision with root package name */
    private static final ImmutableSet f14572f = ImmutableSet.of(Charsets.US_ASCII, Charsets.UTF_8, Charsets.UTF_16, Charsets.UTF_16BE, Charsets.UTF_16LE);
    private byte[] a;

    /* renamed from: b, reason: collision with root package name */
    private int f14573b;

    /* renamed from: c, reason: collision with root package name */
    private int f14574c;

    public b0() {
        this.a = n0.f;
    }

    public b0(int i4) {
        this.a = new byte[i4];
        this.f14574c = i4;
    }

    public b0(byte[] bArr) {
        this.a = bArr;
        this.f14574c = bArr.length;
    }

    public b0(byte[] bArr, int i4) {
        this.a = bArr;
        this.f14574c = i4;
    }

    private void W(Charset charset) {
        if (m(charset, f14570d) == '\r') {
            m(charset, f14571e);
        }
    }

    private int d(Charset charset) {
        int i4;
        if (charset.equals(Charsets.UTF_8) || charset.equals(Charsets.US_ASCII)) {
            i4 = 1;
        } else {
            if (!charset.equals(Charsets.UTF_16) && !charset.equals(Charsets.UTF_16LE) && !charset.equals(Charsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i4 = 2;
        }
        int i5 = this.f14573b;
        while (true) {
            int i6 = this.f14574c;
            if (i5 >= i6 - (i4 - 1)) {
                return i6;
            }
            if ((charset.equals(Charsets.UTF_8) || charset.equals(Charsets.US_ASCII)) && n0.z0(this.a[i5])) {
                return i5;
            }
            if (charset.equals(Charsets.UTF_16) || charset.equals(Charsets.UTF_16BE)) {
                byte[] bArr = this.a;
                if (bArr[i5] == 0 && n0.z0(bArr[i5 + 1])) {
                    return i5;
                }
            }
            if (charset.equals(Charsets.UTF_16LE)) {
                byte[] bArr2 = this.a;
                if (bArr2[i5 + 1] == 0 && n0.z0(bArr2[i5])) {
                    return i5;
                }
            }
            i5 += i4;
        }
    }

    private int i(Charset charset) {
        byte checkedCast;
        char fromBytes;
        int i4 = 1;
        if ((charset.equals(Charsets.UTF_8) || charset.equals(Charsets.US_ASCII)) && a() >= 1) {
            checkedCast = (byte) Chars.checkedCast(UnsignedBytes.toInt(this.a[this.f14573b]));
        } else {
            if ((charset.equals(Charsets.UTF_16) || charset.equals(Charsets.UTF_16BE)) && a() >= 2) {
                byte[] bArr = this.a;
                int i5 = this.f14573b;
                fromBytes = Chars.fromBytes(bArr[i5], bArr[i5 + 1]);
            } else {
                if (!charset.equals(Charsets.UTF_16LE) || a() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.a;
                int i6 = this.f14573b;
                fromBytes = Chars.fromBytes(bArr2[i6 + 1], bArr2[i6]);
            }
            checkedCast = (byte) fromBytes;
            i4 = 2;
        }
        return (Chars.checkedCast(checkedCast) << 16) + i4;
    }

    private char m(Charset charset, char[] cArr) {
        int i4 = i(charset);
        if (i4 == 0) {
            return (char) 0;
        }
        char c2 = (char) (i4 >> 16);
        if (!Chars.contains(cArr, c2)) {
            return (char) 0;
        }
        this.f14573b += i4 & MeshBuilder.MAX_INDEX;
        return c2;
    }

    public long A() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        this.f14573b = i4 + 1;
        this.f14573b = i4 + 2;
        this.f14573b = i4 + 3;
        long j2 = ((bArr[i4] & 255) << 56) | ((bArr[r2] & 255) << 48) | ((bArr[r7] & 255) << 40);
        this.f14573b = i4 + 4;
        long j4 = j2 | ((bArr[r4] & 255) << 32);
        this.f14573b = i4 + 5;
        long j5 = j4 | ((bArr[r7] & 255) << 24);
        this.f14573b = i4 + 6;
        long j6 = j5 | ((bArr[r4] & 255) << 16);
        this.f14573b = i4 + 7;
        long j7 = j6 | ((bArr[r7] & 255) << 8);
        this.f14573b = i4 + 8;
        return (bArr[r4] & 255) | j7;
    }

    public String B() {
        return n((char) 0);
    }

    public String C(int i4) {
        if (i4 == 0) {
            return "";
        }
        int i5 = this.f14573b;
        int i6 = (i5 + i4) - 1;
        String H = n0.H(this.a, i5, (i6 >= this.f14574c || this.a[i6] != 0) ? i4 : i4 - 1);
        this.f14573b += i4;
        return H;
    }

    public short D() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        int i5 = i4 + 1;
        this.f14573b = i5;
        int i6 = (bArr[i4] & 255) << 8;
        this.f14573b = i4 + 2;
        return (short) ((bArr[i5] & 255) | i6);
    }

    public String E(int i4) {
        return F(i4, Charsets.UTF_8);
    }

    public String F(int i4, Charset charset) {
        String str = new String(this.a, this.f14573b, i4, charset);
        this.f14573b += i4;
        return str;
    }

    public int G() {
        return (H() << 21) | (H() << 14) | (H() << 7) | H();
    }

    public int H() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        this.f14573b = i4 + 1;
        return bArr[i4] & 255;
    }

    public int I() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        int i5 = i4 + 1;
        this.f14573b = i5;
        int i6 = (bArr[i4] & 255) << 8;
        this.f14573b = i4 + 2;
        int i7 = (bArr[i5] & 255) | i6;
        this.f14573b = i4 + 4;
        return i7;
    }

    public long J() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        this.f14573b = i4 + 1;
        this.f14573b = i4 + 2;
        this.f14573b = i4 + 3;
        long j2 = ((bArr[i4] & 255) << 24) | ((bArr[r2] & 255) << 16) | ((bArr[r7] & 255) << 8);
        this.f14573b = i4 + 4;
        return (bArr[r4] & 255) | j2;
    }

    public int K() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        int i5 = i4 + 1;
        this.f14573b = i5;
        int i6 = (bArr[i4] & 255) << 16;
        int i7 = i4 + 2;
        this.f14573b = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        this.f14573b = i4 + 3;
        return (bArr[i7] & 255) | i8;
    }

    public int L() {
        int q4 = q();
        if (q4 >= 0) {
            return q4;
        }
        throw new IllegalStateException("Top bit not zero: " + q4);
    }

    public long M() {
        long A = A();
        if (A >= 0) {
            return A;
        }
        throw new IllegalStateException("Top bit not zero: " + A);
    }

    public int N() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        int i5 = i4 + 1;
        this.f14573b = i5;
        int i6 = (bArr[i4] & 255) << 8;
        this.f14573b = i4 + 2;
        return (bArr[i5] & 255) | i6;
    }

    public long O() {
        int i4;
        int i5;
        long j2 = this.a[this.f14573b];
        int i6 = 7;
        while (true) {
            if (i6 < 0) {
                break;
            }
            if (((1 << i6) & j2) != 0) {
                i6--;
            } else if (i6 < 6) {
                j2 &= r6 - 1;
                i5 = 7 - i6;
            } else if (i6 == 7) {
                i5 = 1;
            }
        }
        i5 = 0;
        if (i5 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j2);
        }
        for (i4 = 1; i4 < i5; i4++) {
            if ((this.a[this.f14573b + i4] & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j2);
            }
            j2 = (j2 << 6) | (r3 & 63);
        }
        this.f14573b += i5;
        return j2;
    }

    public Charset P() {
        if (a() >= 3) {
            byte[] bArr = this.a;
            int i4 = this.f14573b;
            if (bArr[i4] == -17 && bArr[i4 + 1] == -69 && bArr[i4 + 2] == -65) {
                this.f14573b = i4 + 3;
                return Charsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.a;
        int i5 = this.f14573b;
        byte b2 = bArr2[i5];
        if (b2 == -2 && bArr2[i5 + 1] == -1) {
            this.f14573b = i5 + 2;
            return Charsets.UTF_16BE;
        }
        if (b2 != -1 || bArr2[i5 + 1] != -2) {
            return null;
        }
        this.f14573b = i5 + 2;
        return Charsets.UTF_16LE;
    }

    public void Q(int i4) {
        S(b() < i4 ? new byte[i4] : this.a, i4);
    }

    public void R(byte[] bArr) {
        S(bArr, bArr.length);
    }

    public void S(byte[] bArr, int i4) {
        this.a = bArr;
        this.f14574c = i4;
        this.f14573b = 0;
    }

    public void T(int i4) {
        a.a(i4 >= 0 && i4 <= this.a.length);
        this.f14574c = i4;
    }

    public void U(int i4) {
        a.a(i4 >= 0 && i4 <= this.f14574c);
        this.f14573b = i4;
    }

    public void V(int i4) {
        U(this.f14573b + i4);
    }

    public int a() {
        return this.f14574c - this.f14573b;
    }

    public int b() {
        return this.a.length;
    }

    public void c(int i4) {
        if (i4 > b()) {
            this.a = Arrays.copyOf(this.a, i4);
        }
    }

    public byte[] e() {
        return this.a;
    }

    public int f() {
        return this.f14573b;
    }

    public int g() {
        return this.f14574c;
    }

    public char h(Charset charset) {
        a.b(f14572f.contains(charset), "Unsupported charset: " + charset);
        return (char) (i(charset) >> 16);
    }

    public int j() {
        return this.a[this.f14573b] & 255;
    }

    public void k(a0 a0Var, int i4) {
        l(a0Var.a, 0, i4);
        a0Var.p(0);
    }

    public void l(byte[] bArr, int i4, int i5) {
        System.arraycopy(this.a, this.f14573b, bArr, i4, i5);
        this.f14573b += i5;
    }

    public String n(char c2) {
        if (a() == 0) {
            return null;
        }
        int i4 = this.f14573b;
        while (i4 < this.f14574c && this.a[i4] != c2) {
            i4++;
        }
        byte[] bArr = this.a;
        int i5 = this.f14573b;
        String H = n0.H(bArr, i5, i4 - i5);
        this.f14573b = i4;
        if (i4 < this.f14574c) {
            this.f14573b = i4 + 1;
        }
        return H;
    }

    public double o() {
        return Double.longBitsToDouble(A());
    }

    public float p() {
        return Float.intBitsToFloat(q());
    }

    public int q() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        int i5 = i4 + 1;
        this.f14573b = i5;
        int i6 = (bArr[i4] & 255) << 24;
        int i7 = i4 + 2;
        this.f14573b = i7;
        int i8 = ((bArr[i5] & 255) << 16) | i6;
        int i9 = i4 + 3;
        this.f14573b = i9;
        int i10 = i8 | ((bArr[i7] & 255) << 8);
        this.f14573b = i4 + 4;
        return (bArr[i9] & 255) | i10;
    }

    public int r() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        int i5 = i4 + 1;
        this.f14573b = i5;
        int i6 = ((bArr[i4] & 255) << 24) >> 8;
        int i7 = i4 + 2;
        this.f14573b = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        this.f14573b = i4 + 3;
        return (bArr[i7] & 255) | i8;
    }

    public String s() {
        return t(Charsets.UTF_8);
    }

    public String t(Charset charset) {
        a.b(f14572f.contains(charset), "Unsupported charset: " + charset);
        if (a() == 0) {
            return null;
        }
        if (!charset.equals(Charsets.US_ASCII)) {
            P();
        }
        String F = F(d(charset) - this.f14573b, charset);
        if (this.f14573b == this.f14574c) {
            return F;
        }
        W(charset);
        return F;
    }

    public int u() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        int i5 = i4 + 1;
        this.f14573b = i5;
        int i6 = bArr[i4] & 255;
        int i7 = i4 + 2;
        this.f14573b = i7;
        int i8 = ((bArr[i5] & 255) << 8) | i6;
        int i9 = i4 + 3;
        this.f14573b = i9;
        int i10 = i8 | ((bArr[i7] & 255) << 16);
        this.f14573b = i4 + 4;
        return ((bArr[i9] & 255) << 24) | i10;
    }

    public long v() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        this.f14573b = i4 + 1;
        this.f14573b = i4 + 2;
        this.f14573b = i4 + 3;
        long j2 = (bArr[i4] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f14573b = i4 + 4;
        long j4 = j2 | ((bArr[r8] & 255) << 24);
        this.f14573b = i4 + 5;
        long j5 = j4 | ((bArr[r7] & 255) << 32);
        this.f14573b = i4 + 6;
        long j6 = j5 | ((bArr[r8] & 255) << 40);
        this.f14573b = i4 + 7;
        long j7 = j6 | ((bArr[r7] & 255) << 48);
        this.f14573b = i4 + 8;
        return ((bArr[r8] & 255) << 56) | j7;
    }

    public short w() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        int i5 = i4 + 1;
        this.f14573b = i5;
        int i6 = bArr[i4] & 255;
        this.f14573b = i4 + 2;
        return (short) (((bArr[i5] & 255) << 8) | i6);
    }

    public long x() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        this.f14573b = i4 + 1;
        this.f14573b = i4 + 2;
        this.f14573b = i4 + 3;
        long j2 = (bArr[i4] & 255) | ((bArr[r2] & 255) << 8) | ((bArr[r7] & 255) << 16);
        this.f14573b = i4 + 4;
        return ((bArr[r4] & 255) << 24) | j2;
    }

    public int y() {
        int u2 = u();
        if (u2 >= 0) {
            return u2;
        }
        throw new IllegalStateException("Top bit not zero: " + u2);
    }

    public int z() {
        byte[] bArr = this.a;
        int i4 = this.f14573b;
        int i5 = i4 + 1;
        this.f14573b = i5;
        int i6 = bArr[i4] & 255;
        this.f14573b = i4 + 2;
        return ((bArr[i5] & 255) << 8) | i6;
    }
}
