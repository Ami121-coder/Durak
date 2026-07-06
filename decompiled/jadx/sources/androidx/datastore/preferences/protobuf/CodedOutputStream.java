package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Utf8;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class CodedOutputStream extends f {

    /* renamed from: c, reason: collision with root package name */
    private static final Logger f4888c = Logger.getLogger(CodedOutputStream.class.getName());

    /* renamed from: d, reason: collision with root package name */
    private static final boolean f4889d = f1.B();
    i a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f4890b;

    /* loaded from: classes.dex */
    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class b extends CodedOutputStream {

        /* renamed from: e, reason: collision with root package name */
        final byte[] f4891e;

        /* renamed from: f, reason: collision with root package name */
        final int f4892f;

        /* renamed from: g, reason: collision with root package name */
        int f4893g;

        /* renamed from: h, reason: collision with root package name */
        int f4894h;

        b(int i4) {
            super();
            if (i4 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i4, 20)];
            this.f4891e = bArr;
            this.f4892f = bArr.length;
        }

        final void R0(byte b2) {
            byte[] bArr = this.f4891e;
            int i4 = this.f4893g;
            this.f4893g = i4 + 1;
            bArr[i4] = b2;
            this.f4894h++;
        }

        final void S0(int i4) {
            byte[] bArr = this.f4891e;
            int i5 = this.f4893g;
            int i6 = i5 + 1;
            this.f4893g = i6;
            bArr[i5] = (byte) (i4 & 255);
            int i7 = i5 + 2;
            this.f4893g = i7;
            bArr[i6] = (byte) ((i4 >> 8) & 255);
            int i8 = i5 + 3;
            this.f4893g = i8;
            bArr[i7] = (byte) ((i4 >> 16) & 255);
            this.f4893g = i5 + 4;
            bArr[i8] = (byte) ((i4 >> 24) & 255);
            this.f4894h += 4;
        }

        final void T0(long j2) {
            byte[] bArr = this.f4891e;
            int i4 = this.f4893g;
            int i5 = i4 + 1;
            this.f4893g = i5;
            bArr[i4] = (byte) (j2 & 255);
            int i6 = i4 + 2;
            this.f4893g = i6;
            bArr[i5] = (byte) ((j2 >> 8) & 255);
            int i7 = i4 + 3;
            this.f4893g = i7;
            bArr[i6] = (byte) ((j2 >> 16) & 255);
            int i8 = i4 + 4;
            this.f4893g = i8;
            bArr[i7] = (byte) (255 & (j2 >> 24));
            int i9 = i4 + 5;
            this.f4893g = i9;
            bArr[i8] = (byte) (((int) (j2 >> 32)) & 255);
            int i10 = i4 + 6;
            this.f4893g = i10;
            bArr[i9] = (byte) (((int) (j2 >> 40)) & 255);
            int i11 = i4 + 7;
            this.f4893g = i11;
            bArr[i10] = (byte) (((int) (j2 >> 48)) & 255);
            this.f4893g = i4 + 8;
            bArr[i11] = (byte) (((int) (j2 >> 56)) & 255);
            this.f4894h += 8;
        }

        final void U0(int i4) {
            if (i4 >= 0) {
                W0(i4);
            } else {
                X0(i4);
            }
        }

        final void V0(int i4, int i5) {
            W0(WireFormat.c(i4, i5));
        }

        final void W0(int i4) {
            if (!CodedOutputStream.f4889d) {
                while ((i4 & (-128)) != 0) {
                    byte[] bArr = this.f4891e;
                    int i5 = this.f4893g;
                    this.f4893g = i5 + 1;
                    bArr[i5] = (byte) ((i4 | 128) & 255);
                    this.f4894h++;
                    i4 >>>= 7;
                }
                byte[] bArr2 = this.f4891e;
                int i6 = this.f4893g;
                this.f4893g = i6 + 1;
                bArr2[i6] = (byte) i4;
                this.f4894h++;
                return;
            }
            long j2 = this.f4893g;
            while ((i4 & (-128)) != 0) {
                byte[] bArr3 = this.f4891e;
                int i7 = this.f4893g;
                this.f4893g = i7 + 1;
                f1.H(bArr3, i7, (byte) ((i4 | 128) & 255));
                i4 >>>= 7;
            }
            byte[] bArr4 = this.f4891e;
            int i8 = this.f4893g;
            this.f4893g = i8 + 1;
            f1.H(bArr4, i8, (byte) i4);
            this.f4894h += (int) (this.f4893g - j2);
        }

        final void X0(long j2) {
            if (!CodedOutputStream.f4889d) {
                while ((j2 & (-128)) != 0) {
                    byte[] bArr = this.f4891e;
                    int i4 = this.f4893g;
                    this.f4893g = i4 + 1;
                    bArr[i4] = (byte) ((((int) j2) | 128) & 255);
                    this.f4894h++;
                    j2 >>>= 7;
                }
                byte[] bArr2 = this.f4891e;
                int i5 = this.f4893g;
                this.f4893g = i5 + 1;
                bArr2[i5] = (byte) j2;
                this.f4894h++;
                return;
            }
            long j4 = this.f4893g;
            while ((j2 & (-128)) != 0) {
                byte[] bArr3 = this.f4891e;
                int i6 = this.f4893g;
                this.f4893g = i6 + 1;
                f1.H(bArr3, i6, (byte) ((((int) j2) | 128) & 255));
                j2 >>>= 7;
            }
            byte[] bArr4 = this.f4891e;
            int i7 = this.f4893g;
            this.f4893g = i7 + 1;
            f1.H(bArr4, i7, (byte) j2);
            this.f4894h += (int) (this.f4893g - j4);
        }
    }

    /* loaded from: classes.dex */
    private static final class c extends b {

        /* renamed from: i, reason: collision with root package name */
        private final OutputStream f4895i;

        c(OutputStream outputStream, int i4) {
            super(i4);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f4895i = outputStream;
        }

        private void Y0() {
            this.f4895i.write(this.f4891e, 0, this.f4893g);
            this.f4893g = 0;
        }

        private void Z0(int i4) {
            if (this.f4892f - this.f4893g < i4) {
                Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void A0(int i4, i0 i0Var) {
            M0(1, 3);
            N0(2, i4);
            b1(3, i0Var);
            M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void B0(int i4, ByteString byteString) {
            M0(1, 3);
            N0(2, i4);
            e0(3, byteString);
            M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void K0(int i4, String str) {
            M0(i4, 2);
            L0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void L0(String str) {
            int c2;
            try {
                int length = str.length() * 3;
                int Q = CodedOutputStream.Q(length);
                int i4 = Q + length;
                int i5 = this.f4892f;
                if (i4 > i5) {
                    byte[] bArr = new byte[length];
                    int b2 = Utf8.b(str, bArr, 0, length);
                    O0(b2);
                    a(bArr, 0, b2);
                    return;
                }
                if (i4 > i5 - this.f4893g) {
                    Y0();
                }
                int Q2 = CodedOutputStream.Q(str.length());
                int i6 = this.f4893g;
                try {
                    if (Q2 == Q) {
                        int i7 = i6 + Q2;
                        this.f4893g = i7;
                        int b5 = Utf8.b(str, this.f4891e, i7, this.f4892f - i7);
                        this.f4893g = i6;
                        c2 = (b5 - i6) - Q2;
                        W0(c2);
                        this.f4893g = b5;
                    } else {
                        c2 = Utf8.c(str);
                        W0(c2);
                        this.f4893g = Utf8.b(str, this.f4891e, this.f4893g, c2);
                    }
                    this.f4894h += c2;
                } catch (Utf8.UnpairedSurrogateException e4) {
                    this.f4894h -= this.f4893g - i6;
                    this.f4893g = i6;
                    throw e4;
                } catch (ArrayIndexOutOfBoundsException e5) {
                    throw new OutOfSpaceException(e5);
                }
            } catch (Utf8.UnpairedSurrogateException e6) {
                W(str, e6);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void M0(int i4, int i5) {
            O0(WireFormat.c(i4, i5));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N0(int i4, int i5) {
            Z0(20);
            V0(i4, 0);
            W0(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void O0(int i4) {
            Z0(5);
            W0(i4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void P0(int i4, long j2) {
            Z0(20);
            V0(i4, 0);
            X0(j2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Q0(long j2) {
            Z0(10);
            X0(j2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void V() {
            if (this.f4893g > 0) {
                Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Z(byte b2) {
            if (this.f4893g == this.f4892f) {
                Y0();
            }
            R0(b2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.f
        public void a(byte[] bArr, int i4, int i5) {
            a1(bArr, i4, i5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void a0(int i4, boolean z4) {
            Z0(11);
            V0(i4, 0);
            R0(z4 ? (byte) 1 : (byte) 0);
        }

        public void a1(byte[] bArr, int i4, int i5) {
            int i6 = this.f4892f;
            int i7 = this.f4893g;
            if (i6 - i7 >= i5) {
                System.arraycopy(bArr, i4, this.f4891e, i7, i5);
                this.f4893g += i5;
                this.f4894h += i5;
                return;
            }
            int i8 = i6 - i7;
            System.arraycopy(bArr, i4, this.f4891e, i7, i8);
            int i9 = i4 + i8;
            int i10 = i5 - i8;
            this.f4893g = this.f4892f;
            this.f4894h += i8;
            Y0();
            if (i10 <= this.f4892f) {
                System.arraycopy(bArr, i9, this.f4891e, 0, i10);
                this.f4893g = i10;
            } else {
                this.f4895i.write(bArr, i9, i10);
            }
            this.f4894h += i10;
        }

        public void b1(int i4, i0 i0Var) {
            M0(i4, 2);
            z0(i0Var);
        }

        void c1(i0 i0Var, w0 w0Var) {
            O0(((androidx.datastore.preferences.protobuf.a) i0Var).c(w0Var));
            w0Var.b(i0Var, this.a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void d0(byte[] bArr, int i4, int i5) {
            O0(i5);
            a1(bArr, i4, i5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e0(int i4, ByteString byteString) {
            M0(i4, 2);
            f0(byteString);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f0(ByteString byteString) {
            O0(byteString.size());
            byteString.t(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void k0(int i4, int i5) {
            Z0(14);
            V0(i4, 5);
            S0(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void l0(int i4) {
            Z0(4);
            S0(i4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void m0(int i4, long j2) {
            Z0(18);
            V0(i4, 1);
            T0(j2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n0(long j2) {
            Z0(8);
            T0(j2);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void u0(int i4, int i5) {
            Z0(20);
            V0(i4, 0);
            U0(i5);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void v0(int i4) {
            if (i4 >= 0) {
                O0(i4);
            } else {
                Q0(i4);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void y0(int i4, i0 i0Var, w0 w0Var) {
            M0(i4, 2);
            c1(i0Var, w0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void z0(i0 i0Var) {
            O0(i0Var.getSerializedSize());
            i0Var.b(this);
        }
    }

    private CodedOutputStream() {
    }

    public static int A(i0 i0Var) {
        return y(i0Var.getSerializedSize());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int B(i0 i0Var, w0 w0Var) {
        return y(((androidx.datastore.preferences.protobuf.a) i0Var).c(w0Var));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int C(int i4) {
        if (i4 > 4096) {
            return 4096;
        }
        return i4;
    }

    public static int D(int i4, ByteString byteString) {
        return (O(1) * 2) + P(2, i4) + f(3, byteString);
    }

    public static int E(int i4, int i5) {
        return O(i4) + F(i5);
    }

    public static int F(int i4) {
        return 4;
    }

    public static int G(int i4, long j2) {
        return O(i4) + H(j2);
    }

    public static int H(long j2) {
        return 8;
    }

    public static int I(int i4, int i5) {
        return O(i4) + J(i5);
    }

    public static int J(int i4) {
        return Q(T(i4));
    }

    public static int K(int i4, long j2) {
        return O(i4) + L(j2);
    }

    public static int L(long j2) {
        return S(U(j2));
    }

    public static int M(int i4, String str) {
        return O(i4) + N(str);
    }

    public static int N(String str) {
        int length;
        try {
            length = Utf8.c(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(u.f5090b).length;
        }
        return y(length);
    }

    public static int O(int i4) {
        return Q(WireFormat.c(i4, 0));
    }

    public static int P(int i4, int i5) {
        return O(i4) + Q(i5);
    }

    public static int Q(int i4) {
        return (352 - (Integer.numberOfLeadingZeros(i4) * 9)) >>> 6;
    }

    public static int R(int i4, long j2) {
        return O(i4) + S(j2);
    }

    public static int S(long j2) {
        return (640 - (Long.numberOfLeadingZeros(j2) * 9)) >>> 6;
    }

    public static int T(int i4) {
        return (i4 >> 31) ^ (i4 << 1);
    }

    public static long U(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    public static CodedOutputStream Y(OutputStream outputStream, int i4) {
        return new c(outputStream, i4);
    }

    public static int c(int i4, boolean z4) {
        return O(i4) + d(z4);
    }

    public static int d(boolean z4) {
        return 1;
    }

    public static int e(byte[] bArr) {
        return y(bArr.length);
    }

    public static int f(int i4, ByteString byteString) {
        return O(i4) + g(byteString);
    }

    public static int g(ByteString byteString) {
        return y(byteString.size());
    }

    public static int h(int i4, double d3) {
        return O(i4) + i(d3);
    }

    public static int i(double d3) {
        return 8;
    }

    public static int j(int i4, int i5) {
        return O(i4) + k(i5);
    }

    public static int k(int i4) {
        return v(i4);
    }

    public static int l(int i4, int i5) {
        return O(i4) + m(i5);
    }

    public static int m(int i4) {
        return 4;
    }

    public static int n(int i4, long j2) {
        return O(i4) + o(j2);
    }

    public static int o(long j2) {
        return 8;
    }

    public static int p(int i4, float f4) {
        return O(i4) + q(f4);
    }

    public static int q(float f4) {
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int r(int i4, i0 i0Var, w0 w0Var) {
        return (O(i4) * 2) + t(i0Var, w0Var);
    }

    public static int s(i0 i0Var) {
        return i0Var.getSerializedSize();
    }

    static int t(i0 i0Var, w0 w0Var) {
        return ((androidx.datastore.preferences.protobuf.a) i0Var).c(w0Var);
    }

    public static int u(int i4, int i5) {
        return O(i4) + v(i5);
    }

    public static int v(int i4) {
        return S(i4);
    }

    public static int w(int i4, long j2) {
        return O(i4) + x(j2);
    }

    public static int x(long j2) {
        return S(j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int y(int i4) {
        return Q(i4) + i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int z(int i4, i0 i0Var, w0 w0Var) {
        return O(i4) + B(i0Var, w0Var);
    }

    public abstract void A0(int i4, i0 i0Var);

    public abstract void B0(int i4, ByteString byteString);

    public final void C0(int i4, int i5) {
        k0(i4, i5);
    }

    public final void D0(int i4) {
        l0(i4);
    }

    public final void E0(int i4, long j2) {
        m0(i4, j2);
    }

    public final void F0(long j2) {
        n0(j2);
    }

    public final void G0(int i4, int i5) {
        N0(i4, T(i5));
    }

    public final void H0(int i4) {
        O0(T(i4));
    }

    public final void I0(int i4, long j2) {
        P0(i4, U(j2));
    }

    public final void J0(long j2) {
        Q0(U(j2));
    }

    public abstract void K0(int i4, String str);

    public abstract void L0(String str);

    public abstract void M0(int i4, int i5);

    public abstract void N0(int i4, int i5);

    public abstract void O0(int i4);

    public abstract void P0(int i4, long j2);

    public abstract void Q0(long j2);

    public abstract void V();

    final void W(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) {
        f4888c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(u.f5090b);
        try {
            O0(bytes.length);
            a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e4) {
            throw new OutOfSpaceException(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean X() {
        return this.f4890b;
    }

    public abstract void Z(byte b2);

    @Override // androidx.datastore.preferences.protobuf.f
    public abstract void a(byte[] bArr, int i4, int i5);

    public abstract void a0(int i4, boolean z4);

    public final void b0(boolean z4) {
        Z(z4 ? (byte) 1 : (byte) 0);
    }

    public final void c0(byte[] bArr) {
        d0(bArr, 0, bArr.length);
    }

    abstract void d0(byte[] bArr, int i4, int i5);

    public abstract void e0(int i4, ByteString byteString);

    public abstract void f0(ByteString byteString);

    public final void g0(int i4, double d3) {
        m0(i4, Double.doubleToRawLongBits(d3));
    }

    public final void h0(double d3) {
        n0(Double.doubleToRawLongBits(d3));
    }

    public final void i0(int i4, int i5) {
        u0(i4, i5);
    }

    public final void j0(int i4) {
        v0(i4);
    }

    public abstract void k0(int i4, int i5);

    public abstract void l0(int i4);

    public abstract void m0(int i4, long j2);

    public abstract void n0(long j2);

    public final void o0(int i4, float f4) {
        k0(i4, Float.floatToRawIntBits(f4));
    }

    public final void p0(float f4) {
        l0(Float.floatToRawIntBits(f4));
    }

    public final void q0(int i4, i0 i0Var) {
        M0(i4, 3);
        s0(i0Var);
        M0(i4, 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r0(int i4, i0 i0Var, w0 w0Var) {
        M0(i4, 3);
        t0(i0Var, w0Var);
        M0(i4, 4);
    }

    public final void s0(i0 i0Var) {
        i0Var.b(this);
    }

    final void t0(i0 i0Var, w0 w0Var) {
        w0Var.b(i0Var, this.a);
    }

    public abstract void u0(int i4, int i5);

    public abstract void v0(int i4);

    public final void w0(int i4, long j2) {
        P0(i4, j2);
    }

    public final void x0(long j2) {
        Q0(j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void y0(int i4, i0 i0Var, w0 w0Var);

    public abstract void z0(i0 i0Var);
}
