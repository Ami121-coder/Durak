package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: f, reason: collision with root package name */
    private static volatile int f5029f = 100;
    int a;

    /* renamed from: b, reason: collision with root package name */
    int f5030b;

    /* renamed from: c, reason: collision with root package name */
    int f5031c;

    /* renamed from: d, reason: collision with root package name */
    h f5032d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5033e;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b extends g {

        /* renamed from: g, reason: collision with root package name */
        private final byte[] f5034g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f5035h;

        /* renamed from: i, reason: collision with root package name */
        private int f5036i;

        /* renamed from: j, reason: collision with root package name */
        private int f5037j;

        /* renamed from: k, reason: collision with root package name */
        private int f5038k;

        /* renamed from: l, reason: collision with root package name */
        private int f5039l;

        /* renamed from: m, reason: collision with root package name */
        private int f5040m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f5041n;

        /* renamed from: o, reason: collision with root package name */
        private int f5042o;

        private b(byte[] bArr, int i4, int i5, boolean z4) {
            super();
            this.f5042o = Integer.MAX_VALUE;
            this.f5034g = bArr;
            this.f5036i = i5 + i4;
            this.f5038k = i4;
            this.f5039l = i4;
            this.f5035h = z4;
        }

        private void O() {
            int i4 = this.f5036i + this.f5037j;
            this.f5036i = i4;
            int i5 = i4 - this.f5039l;
            int i6 = this.f5042o;
            if (i5 <= i6) {
                this.f5037j = 0;
                return;
            }
            int i7 = i5 - i6;
            this.f5037j = i7;
            this.f5036i = i4 - i7;
        }

        private void Q() {
            if (this.f5036i - this.f5038k >= 10) {
                R();
            } else {
                S();
            }
        }

        private void R() {
            for (int i4 = 0; i4 < 10; i4++) {
                byte[] bArr = this.f5034g;
                int i5 = this.f5038k;
                this.f5038k = i5 + 1;
                if (bArr[i5] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void S() {
            for (int i4 = 0; i4 < 10; i4++) {
                if (H() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public String A() {
            int L = L();
            if (L > 0) {
                int i4 = this.f5036i;
                int i5 = this.f5038k;
                if (L <= i4 - i5) {
                    String str = new String(this.f5034g, i5, L, u.f5090b);
                    this.f5038k += L;
                    return str;
                }
            }
            if (L == 0) {
                return "";
            }
            if (L < 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public String B() {
            int L = L();
            if (L > 0) {
                int i4 = this.f5036i;
                int i5 = this.f5038k;
                if (L <= i4 - i5) {
                    String a = Utf8.a(this.f5034g, i5, L);
                    this.f5038k += L;
                    return a;
                }
            }
            if (L == 0) {
                return "";
            }
            if (L <= 0) {
                throw InvalidProtocolBufferException.g();
            }
            throw InvalidProtocolBufferException.m();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int C() {
            if (f()) {
                this.f5040m = 0;
                return 0;
            }
            int L = L();
            this.f5040m = L;
            if (WireFormat.a(L) != 0) {
                return this.f5040m;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int D() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long E() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean F(int i4) {
            int b2 = WireFormat.b(i4);
            if (b2 == 0) {
                Q();
                return true;
            }
            if (b2 == 1) {
                P(8);
                return true;
            }
            if (b2 == 2) {
                P(L());
                return true;
            }
            if (b2 == 3) {
                G();
                a(WireFormat.c(WireFormat.a(i4), 4));
                return true;
            }
            if (b2 == 4) {
                return false;
            }
            if (b2 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            P(4);
            return true;
        }

        public byte H() {
            int i4 = this.f5038k;
            if (i4 == this.f5036i) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f5034g;
            this.f5038k = i4 + 1;
            return bArr[i4];
        }

        public byte[] I(int i4) {
            if (i4 > 0) {
                int i5 = this.f5036i;
                int i6 = this.f5038k;
                if (i4 <= i5 - i6) {
                    int i7 = i4 + i6;
                    this.f5038k = i7;
                    return Arrays.copyOfRange(this.f5034g, i6, i7);
                }
            }
            if (i4 > 0) {
                throw InvalidProtocolBufferException.m();
            }
            if (i4 == 0) {
                return u.f5092d;
            }
            throw InvalidProtocolBufferException.g();
        }

        public int J() {
            int i4 = this.f5038k;
            if (this.f5036i - i4 < 4) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f5034g;
            this.f5038k = i4 + 4;
            return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
        }

        public long K() {
            int i4 = this.f5038k;
            if (this.f5036i - i4 < 8) {
                throw InvalidProtocolBufferException.m();
            }
            byte[] bArr = this.f5034g;
            this.f5038k = i4 + 8;
            return ((bArr[i4 + 7] & 255) << 56) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16) | ((bArr[i4 + 3] & 255) << 24) | ((bArr[i4 + 4] & 255) << 32) | ((bArr[i4 + 5] & 255) << 40) | ((bArr[i4 + 6] & 255) << 48);
        }

        public int L() {
            int i4;
            int i5 = this.f5038k;
            int i6 = this.f5036i;
            if (i6 != i5) {
                byte[] bArr = this.f5034g;
                int i7 = i5 + 1;
                byte b2 = bArr[i5];
                if (b2 >= 0) {
                    this.f5038k = i7;
                    return b2;
                }
                if (i6 - i7 >= 9) {
                    int i8 = i5 + 2;
                    int i9 = (bArr[i7] << 7) ^ b2;
                    if (i9 < 0) {
                        i4 = i9 ^ (-128);
                    } else {
                        int i10 = i5 + 3;
                        int i11 = (bArr[i8] << 14) ^ i9;
                        if (i11 >= 0) {
                            i4 = i11 ^ 16256;
                        } else {
                            int i12 = i5 + 4;
                            int i13 = i11 ^ (bArr[i10] << 21);
                            if (i13 < 0) {
                                i4 = (-2080896) ^ i13;
                            } else {
                                i10 = i5 + 5;
                                byte b5 = bArr[i12];
                                int i14 = (i13 ^ (b5 << 28)) ^ 266354560;
                                if (b5 < 0) {
                                    i12 = i5 + 6;
                                    if (bArr[i10] < 0) {
                                        i10 = i5 + 7;
                                        if (bArr[i12] < 0) {
                                            i12 = i5 + 8;
                                            if (bArr[i10] < 0) {
                                                i10 = i5 + 9;
                                                if (bArr[i12] < 0) {
                                                    int i15 = i5 + 10;
                                                    if (bArr[i10] >= 0) {
                                                        i8 = i15;
                                                        i4 = i14;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i4 = i14;
                                }
                                i4 = i14;
                            }
                            i8 = i12;
                        }
                        i8 = i10;
                    }
                    this.f5038k = i8;
                    return i4;
                }
            }
            return (int) N();
        }

        public long M() {
            long j2;
            long j4;
            long j5;
            int i4 = this.f5038k;
            int i5 = this.f5036i;
            if (i5 != i4) {
                byte[] bArr = this.f5034g;
                int i6 = i4 + 1;
                byte b2 = bArr[i4];
                if (b2 >= 0) {
                    this.f5038k = i6;
                    return b2;
                }
                if (i5 - i6 >= 9) {
                    int i7 = i4 + 2;
                    int i8 = (bArr[i6] << 7) ^ b2;
                    if (i8 < 0) {
                        j2 = i8 ^ (-128);
                    } else {
                        int i9 = i4 + 3;
                        int i10 = (bArr[i7] << 14) ^ i8;
                        if (i10 >= 0) {
                            j2 = i10 ^ 16256;
                            i7 = i9;
                        } else {
                            int i11 = i4 + 4;
                            int i12 = i10 ^ (bArr[i9] << 21);
                            if (i12 < 0) {
                                long j6 = (-2080896) ^ i12;
                                i7 = i11;
                                j2 = j6;
                            } else {
                                long j7 = i12;
                                i7 = i4 + 5;
                                long j8 = j7 ^ (bArr[i11] << 28);
                                if (j8 >= 0) {
                                    j5 = 266354560;
                                } else {
                                    int i13 = i4 + 6;
                                    long j9 = j8 ^ (bArr[i7] << 35);
                                    if (j9 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        i7 = i4 + 7;
                                        j8 = j9 ^ (bArr[i13] << 42);
                                        if (j8 >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            i13 = i4 + 8;
                                            j9 = j8 ^ (bArr[i7] << 49);
                                            if (j9 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                i7 = i4 + 9;
                                                long j10 = (j9 ^ (bArr[i13] << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    int i14 = i4 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i7 = i14;
                                                    }
                                                }
                                                j2 = j10;
                                            }
                                        }
                                    }
                                    j2 = j9 ^ j4;
                                    i7 = i13;
                                }
                                j2 = j8 ^ j5;
                            }
                        }
                    }
                    this.f5038k = i7;
                    return j2;
                }
            }
            return N();
        }

        long N() {
            long j2 = 0;
            for (int i4 = 0; i4 < 64; i4 += 7) {
                j2 |= (r3 & Byte.MAX_VALUE) << i4;
                if ((H() & 128) == 0) {
                    return j2;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void P(int i4) {
            if (i4 >= 0) {
                int i5 = this.f5036i;
                int i6 = this.f5038k;
                if (i4 <= i5 - i6) {
                    this.f5038k = i6 + i4;
                    return;
                }
            }
            if (i4 >= 0) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public void a(int i4) {
            if (this.f5040m != i4) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int e() {
            return this.f5038k - this.f5039l;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean f() {
            return this.f5038k == this.f5036i;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public void l(int i4) {
            this.f5042o = i4;
            O();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int m(int i4) {
            if (i4 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int e4 = i4 + e();
            if (e4 < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i5 = this.f5042o;
            if (e4 > i5) {
                throw InvalidProtocolBufferException.m();
            }
            this.f5042o = e4;
            O();
            return i5;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean n() {
            return M() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public ByteString o() {
            int L = L();
            if (L > 0) {
                int i4 = this.f5036i;
                int i5 = this.f5038k;
                if (L <= i4 - i5) {
                    ByteString s4 = (this.f5035h && this.f5041n) ? ByteString.s(this.f5034g, i5, L) : ByteString.g(this.f5034g, i5, L);
                    this.f5038k += L;
                    return s4;
                }
            }
            return L == 0 ? ByteString.f4882b : ByteString.r(I(L));
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public double p() {
            return Double.longBitsToDouble(K());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int q() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int r() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long s() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public float t() {
            return Float.intBitsToFloat(J());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int u() {
            return L();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long v() {
            return M();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int w() {
            return J();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long x() {
            return K();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int y() {
            return g.c(L());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long z() {
            return g.d(M());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c extends g {

        /* renamed from: g, reason: collision with root package name */
        private final InputStream f5043g;

        /* renamed from: h, reason: collision with root package name */
        private final byte[] f5044h;

        /* renamed from: i, reason: collision with root package name */
        private int f5045i;

        /* renamed from: j, reason: collision with root package name */
        private int f5046j;

        /* renamed from: k, reason: collision with root package name */
        private int f5047k;

        /* renamed from: l, reason: collision with root package name */
        private int f5048l;

        /* renamed from: m, reason: collision with root package name */
        private int f5049m;

        /* renamed from: n, reason: collision with root package name */
        private int f5050n;

        private c(InputStream inputStream, int i4) {
            super();
            this.f5050n = Integer.MAX_VALUE;
            u.b(inputStream, "input");
            this.f5043g = inputStream;
            this.f5044h = new byte[i4];
            this.f5045i = 0;
            this.f5047k = 0;
            this.f5049m = 0;
        }

        private static int H(InputStream inputStream) {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e4) {
                e4.j();
                throw e4;
            }
        }

        private static int I(InputStream inputStream, byte[] bArr, int i4, int i5) {
            try {
                return inputStream.read(bArr, i4, i5);
            } catch (InvalidProtocolBufferException e4) {
                e4.j();
                throw e4;
            }
        }

        private ByteString J(int i4) {
            byte[] M = M(i4);
            if (M != null) {
                return ByteString.f(M);
            }
            int i5 = this.f5047k;
            int i6 = this.f5045i;
            int i7 = i6 - i5;
            this.f5049m += i6;
            this.f5047k = 0;
            this.f5045i = 0;
            List<byte[]> N = N(i4 - i7);
            byte[] bArr = new byte[i4];
            System.arraycopy(this.f5044h, i5, bArr, 0, i7);
            for (byte[] bArr2 : N) {
                System.arraycopy(bArr2, 0, bArr, i7, bArr2.length);
                i7 += bArr2.length;
            }
            return ByteString.r(bArr);
        }

        private byte[] L(int i4, boolean z4) {
            byte[] M = M(i4);
            if (M != null) {
                return z4 ? (byte[]) M.clone() : M;
            }
            int i5 = this.f5047k;
            int i6 = this.f5045i;
            int i7 = i6 - i5;
            this.f5049m += i6;
            this.f5047k = 0;
            this.f5045i = 0;
            List<byte[]> N = N(i4 - i7);
            byte[] bArr = new byte[i4];
            System.arraycopy(this.f5044h, i5, bArr, 0, i7);
            for (byte[] bArr2 : N) {
                System.arraycopy(bArr2, 0, bArr, i7, bArr2.length);
                i7 += bArr2.length;
            }
            return bArr;
        }

        private byte[] M(int i4) {
            if (i4 == 0) {
                return u.f5092d;
            }
            if (i4 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i5 = this.f5049m;
            int i6 = this.f5047k;
            int i7 = i5 + i6 + i4;
            if (i7 - this.f5031c > 0) {
                throw InvalidProtocolBufferException.l();
            }
            int i8 = this.f5050n;
            if (i7 > i8) {
                W((i8 - i5) - i6);
                throw InvalidProtocolBufferException.m();
            }
            int i9 = this.f5045i - i6;
            int i10 = i4 - i9;
            if (i10 >= 4096 && i10 > H(this.f5043g)) {
                return null;
            }
            byte[] bArr = new byte[i4];
            System.arraycopy(this.f5044h, this.f5047k, bArr, 0, i9);
            this.f5049m += this.f5045i;
            this.f5047k = 0;
            this.f5045i = 0;
            while (i9 < i4) {
                int I = I(this.f5043g, bArr, i9, i4 - i9);
                if (I == -1) {
                    throw InvalidProtocolBufferException.m();
                }
                this.f5049m += I;
                i9 += I;
            }
            return bArr;
        }

        private List N(int i4) {
            ArrayList arrayList = new ArrayList();
            while (i4 > 0) {
                int min = Math.min(i4, 4096);
                byte[] bArr = new byte[min];
                int i5 = 0;
                while (i5 < min) {
                    int read = this.f5043g.read(bArr, i5, min - i5);
                    if (read == -1) {
                        throw InvalidProtocolBufferException.m();
                    }
                    this.f5049m += read;
                    i5 += read;
                }
                i4 -= min;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void T() {
            int i4 = this.f5045i + this.f5046j;
            this.f5045i = i4;
            int i5 = this.f5049m + i4;
            int i6 = this.f5050n;
            if (i5 <= i6) {
                this.f5046j = 0;
                return;
            }
            int i7 = i5 - i6;
            this.f5046j = i7;
            this.f5045i = i4 - i7;
        }

        private void U(int i4) {
            if (b0(i4)) {
                return;
            }
            if (i4 <= (this.f5031c - this.f5049m) - this.f5047k) {
                throw InvalidProtocolBufferException.m();
            }
            throw InvalidProtocolBufferException.l();
        }

        private static long V(InputStream inputStream, long j2) {
            try {
                return inputStream.skip(j2);
            } catch (InvalidProtocolBufferException e4) {
                e4.j();
                throw e4;
            }
        }

        private void X(int i4) {
            if (i4 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i5 = this.f5049m;
            int i6 = this.f5047k;
            int i7 = i5 + i6 + i4;
            int i8 = this.f5050n;
            if (i7 > i8) {
                W((i8 - i5) - i6);
                throw InvalidProtocolBufferException.m();
            }
            this.f5049m = i5 + i6;
            int i9 = this.f5045i - i6;
            this.f5045i = 0;
            this.f5047k = 0;
            while (i9 < i4) {
                try {
                    long j2 = i4 - i9;
                    long V = V(this.f5043g, j2);
                    if (V < 0 || V > j2) {
                        throw new IllegalStateException(this.f5043g.getClass() + "#skip returned invalid result: " + V + "\nThe InputStream implementation is buggy.");
                    }
                    if (V == 0) {
                        break;
                    } else {
                        i9 += (int) V;
                    }
                } finally {
                    this.f5049m += i9;
                    T();
                }
            }
            if (i9 >= i4) {
                return;
            }
            int i10 = this.f5045i;
            int i11 = i10 - this.f5047k;
            this.f5047k = i10;
            U(1);
            while (true) {
                int i12 = i4 - i11;
                int i13 = this.f5045i;
                if (i12 <= i13) {
                    this.f5047k = i12;
                    return;
                } else {
                    i11 += i13;
                    this.f5047k = i13;
                    U(1);
                }
            }
        }

        private void Y() {
            if (this.f5045i - this.f5047k >= 10) {
                Z();
            } else {
                a0();
            }
        }

        private void Z() {
            for (int i4 = 0; i4 < 10; i4++) {
                byte[] bArr = this.f5044h;
                int i5 = this.f5047k;
                this.f5047k = i5 + 1;
                if (bArr[i5] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void a0() {
            for (int i4 = 0; i4 < 10; i4++) {
                if (K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private boolean b0(int i4) {
            int i5 = this.f5047k;
            int i6 = i5 + i4;
            int i7 = this.f5045i;
            if (i6 <= i7) {
                throw new IllegalStateException("refillBuffer() called when " + i4 + " bytes were already available in buffer");
            }
            int i8 = this.f5031c;
            int i9 = this.f5049m;
            if (i4 > (i8 - i9) - i5 || i9 + i5 + i4 > this.f5050n) {
                return false;
            }
            if (i5 > 0) {
                if (i7 > i5) {
                    byte[] bArr = this.f5044h;
                    System.arraycopy(bArr, i5, bArr, 0, i7 - i5);
                }
                this.f5049m += i5;
                this.f5045i -= i5;
                this.f5047k = 0;
            }
            InputStream inputStream = this.f5043g;
            byte[] bArr2 = this.f5044h;
            int i10 = this.f5045i;
            int I = I(inputStream, bArr2, i10, Math.min(bArr2.length - i10, (this.f5031c - this.f5049m) - i10));
            if (I == 0 || I < -1 || I > this.f5044h.length) {
                throw new IllegalStateException(this.f5043g.getClass() + "#read(byte[]) returned invalid result: " + I + "\nThe InputStream implementation is buggy.");
            }
            if (I <= 0) {
                return false;
            }
            this.f5045i += I;
            T();
            if (this.f5045i >= i4) {
                return true;
            }
            return b0(i4);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public String A() {
            int Q = Q();
            if (Q > 0) {
                int i4 = this.f5045i;
                int i5 = this.f5047k;
                if (Q <= i4 - i5) {
                    String str = new String(this.f5044h, i5, Q, u.f5090b);
                    this.f5047k += Q;
                    return str;
                }
            }
            if (Q == 0) {
                return "";
            }
            if (Q < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (Q > this.f5045i) {
                return new String(L(Q, false), u.f5090b);
            }
            U(Q);
            String str2 = new String(this.f5044h, this.f5047k, Q, u.f5090b);
            this.f5047k += Q;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public String B() {
            byte[] L;
            int Q = Q();
            int i4 = this.f5047k;
            int i5 = this.f5045i;
            if (Q <= i5 - i4 && Q > 0) {
                L = this.f5044h;
                this.f5047k = i4 + Q;
            } else {
                if (Q == 0) {
                    return "";
                }
                if (Q < 0) {
                    throw InvalidProtocolBufferException.g();
                }
                i4 = 0;
                if (Q <= i5) {
                    U(Q);
                    L = this.f5044h;
                    this.f5047k = Q;
                } else {
                    L = L(Q, false);
                }
            }
            return Utf8.a(L, i4, Q);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int C() {
            if (f()) {
                this.f5048l = 0;
                return 0;
            }
            int Q = Q();
            this.f5048l = Q;
            if (WireFormat.a(Q) != 0) {
                return this.f5048l;
            }
            throw InvalidProtocolBufferException.c();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int D() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long E() {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean F(int i4) {
            int b2 = WireFormat.b(i4);
            if (b2 == 0) {
                Y();
                return true;
            }
            if (b2 == 1) {
                W(8);
                return true;
            }
            if (b2 == 2) {
                W(Q());
                return true;
            }
            if (b2 == 3) {
                G();
                a(WireFormat.c(WireFormat.a(i4), 4));
                return true;
            }
            if (b2 == 4) {
                return false;
            }
            if (b2 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            W(4);
            return true;
        }

        public byte K() {
            if (this.f5047k == this.f5045i) {
                U(1);
            }
            byte[] bArr = this.f5044h;
            int i4 = this.f5047k;
            this.f5047k = i4 + 1;
            return bArr[i4];
        }

        public int O() {
            int i4 = this.f5047k;
            if (this.f5045i - i4 < 4) {
                U(4);
                i4 = this.f5047k;
            }
            byte[] bArr = this.f5044h;
            this.f5047k = i4 + 4;
            return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
        }

        public long P() {
            int i4 = this.f5047k;
            if (this.f5045i - i4 < 8) {
                U(8);
                i4 = this.f5047k;
            }
            byte[] bArr = this.f5044h;
            this.f5047k = i4 + 8;
            return ((bArr[i4 + 7] & 255) << 56) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16) | ((bArr[i4 + 3] & 255) << 24) | ((bArr[i4 + 4] & 255) << 32) | ((bArr[i4 + 5] & 255) << 40) | ((bArr[i4 + 6] & 255) << 48);
        }

        public int Q() {
            int i4;
            int i5 = this.f5047k;
            int i6 = this.f5045i;
            if (i6 != i5) {
                byte[] bArr = this.f5044h;
                int i7 = i5 + 1;
                byte b2 = bArr[i5];
                if (b2 >= 0) {
                    this.f5047k = i7;
                    return b2;
                }
                if (i6 - i7 >= 9) {
                    int i8 = i5 + 2;
                    int i9 = (bArr[i7] << 7) ^ b2;
                    if (i9 < 0) {
                        i4 = i9 ^ (-128);
                    } else {
                        int i10 = i5 + 3;
                        int i11 = (bArr[i8] << 14) ^ i9;
                        if (i11 >= 0) {
                            i4 = i11 ^ 16256;
                        } else {
                            int i12 = i5 + 4;
                            int i13 = i11 ^ (bArr[i10] << 21);
                            if (i13 < 0) {
                                i4 = (-2080896) ^ i13;
                            } else {
                                i10 = i5 + 5;
                                byte b5 = bArr[i12];
                                int i14 = (i13 ^ (b5 << 28)) ^ 266354560;
                                if (b5 < 0) {
                                    i12 = i5 + 6;
                                    if (bArr[i10] < 0) {
                                        i10 = i5 + 7;
                                        if (bArr[i12] < 0) {
                                            i12 = i5 + 8;
                                            if (bArr[i10] < 0) {
                                                i10 = i5 + 9;
                                                if (bArr[i12] < 0) {
                                                    int i15 = i5 + 10;
                                                    if (bArr[i10] >= 0) {
                                                        i8 = i15;
                                                        i4 = i14;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i4 = i14;
                                }
                                i4 = i14;
                            }
                            i8 = i12;
                        }
                        i8 = i10;
                    }
                    this.f5047k = i8;
                    return i4;
                }
            }
            return (int) S();
        }

        public long R() {
            long j2;
            long j4;
            long j5;
            int i4 = this.f5047k;
            int i5 = this.f5045i;
            if (i5 != i4) {
                byte[] bArr = this.f5044h;
                int i6 = i4 + 1;
                byte b2 = bArr[i4];
                if (b2 >= 0) {
                    this.f5047k = i6;
                    return b2;
                }
                if (i5 - i6 >= 9) {
                    int i7 = i4 + 2;
                    int i8 = (bArr[i6] << 7) ^ b2;
                    if (i8 < 0) {
                        j2 = i8 ^ (-128);
                    } else {
                        int i9 = i4 + 3;
                        int i10 = (bArr[i7] << 14) ^ i8;
                        if (i10 >= 0) {
                            j2 = i10 ^ 16256;
                            i7 = i9;
                        } else {
                            int i11 = i4 + 4;
                            int i12 = i10 ^ (bArr[i9] << 21);
                            if (i12 < 0) {
                                long j6 = (-2080896) ^ i12;
                                i7 = i11;
                                j2 = j6;
                            } else {
                                long j7 = i12;
                                i7 = i4 + 5;
                                long j8 = j7 ^ (bArr[i11] << 28);
                                if (j8 >= 0) {
                                    j5 = 266354560;
                                } else {
                                    int i13 = i4 + 6;
                                    long j9 = j8 ^ (bArr[i7] << 35);
                                    if (j9 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        i7 = i4 + 7;
                                        j8 = j9 ^ (bArr[i13] << 42);
                                        if (j8 >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            i13 = i4 + 8;
                                            j9 = j8 ^ (bArr[i7] << 49);
                                            if (j9 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                i7 = i4 + 9;
                                                long j10 = (j9 ^ (bArr[i13] << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    int i14 = i4 + 10;
                                                    if (bArr[i7] >= 0) {
                                                        i7 = i14;
                                                    }
                                                }
                                                j2 = j10;
                                            }
                                        }
                                    }
                                    j2 = j9 ^ j4;
                                    i7 = i13;
                                }
                                j2 = j8 ^ j5;
                            }
                        }
                    }
                    this.f5047k = i7;
                    return j2;
                }
            }
            return S();
        }

        long S() {
            long j2 = 0;
            for (int i4 = 0; i4 < 64; i4 += 7) {
                j2 |= (r3 & Byte.MAX_VALUE) << i4;
                if ((K() & 128) == 0) {
                    return j2;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        public void W(int i4) {
            int i5 = this.f5045i;
            int i6 = this.f5047k;
            if (i4 > i5 - i6 || i4 < 0) {
                X(i4);
            } else {
                this.f5047k = i6 + i4;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public void a(int i4) {
            if (this.f5048l != i4) {
                throw InvalidProtocolBufferException.b();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int e() {
            return this.f5049m + this.f5047k;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean f() {
            return this.f5047k == this.f5045i && !b0(1);
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public void l(int i4) {
            this.f5050n = i4;
            T();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int m(int i4) {
            if (i4 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            int i5 = i4 + this.f5049m + this.f5047k;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i6 = this.f5050n;
            if (i5 > i6) {
                throw InvalidProtocolBufferException.m();
            }
            this.f5050n = i5;
            T();
            return i6;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public boolean n() {
            return R() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public ByteString o() {
            int Q = Q();
            int i4 = this.f5045i;
            int i5 = this.f5047k;
            if (Q <= i4 - i5 && Q > 0) {
                ByteString g4 = ByteString.g(this.f5044h, i5, Q);
                this.f5047k += Q;
                return g4;
            }
            if (Q == 0) {
                return ByteString.f4882b;
            }
            if (Q >= 0) {
                return J(Q);
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public double p() {
            return Double.longBitsToDouble(P());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int q() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int r() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long s() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public float t() {
            return Float.intBitsToFloat(O());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int u() {
            return Q();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long v() {
            return R();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int w() {
            return O();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long x() {
            return P();
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public int y() {
            return g.c(Q());
        }

        @Override // androidx.datastore.preferences.protobuf.g
        public long z() {
            return g.d(R());
        }
    }

    private g() {
        this.f5030b = f5029f;
        this.f5031c = Integer.MAX_VALUE;
        this.f5033e = false;
    }

    public static int c(int i4) {
        return (-(i4 & 1)) ^ (i4 >>> 1);
    }

    public static long d(long j2) {
        return (-(j2 & 1)) ^ (j2 >>> 1);
    }

    public static g g(InputStream inputStream) {
        return h(inputStream, 4096);
    }

    public static g h(InputStream inputStream, int i4) {
        if (i4 > 0) {
            return inputStream == null ? i(u.f5092d) : new c(inputStream, i4);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static g i(byte[] bArr) {
        return j(bArr, 0, bArr.length);
    }

    public static g j(byte[] bArr, int i4, int i5) {
        return k(bArr, i4, i5, false);
    }

    static g k(byte[] bArr, int i4, int i5, boolean z4) {
        b bVar = new b(bArr, i4, i5, z4);
        try {
            bVar.m(i5);
            return bVar;
        } catch (InvalidProtocolBufferException e4) {
            throw new IllegalArgumentException(e4);
        }
    }

    public abstract String A();

    public abstract String B();

    public abstract int C();

    public abstract int D();

    public abstract long E();

    public abstract boolean F(int i4);

    public void G() {
        int C;
        do {
            C = C();
            if (C == 0) {
                return;
            }
            b();
            this.a++;
            this.a--;
        } while (F(C));
    }

    public abstract void a(int i4);

    public void b() {
        if (this.a >= this.f5030b) {
            throw InvalidProtocolBufferException.i();
        }
    }

    public abstract int e();

    public abstract boolean f();

    public abstract void l(int i4);

    public abstract int m(int i4);

    public abstract boolean n();

    public abstract ByteString o();

    public abstract double p();

    public abstract int q();

    public abstract int r();

    public abstract long s();

    public abstract float t();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract int y();

    public abstract long z();
}
