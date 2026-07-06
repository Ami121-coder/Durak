package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class Utf8 {
    private static final b a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class UnpairedSurrogateException extends IllegalArgumentException {
        UnpairedSurrogateException(int i4, int i5) {
            super("Unpaired surrogate at index " + i4 + " of " + i5);
        }
    }

    /* loaded from: classes.dex */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte b2, byte b5, byte b6, byte b7, char[] cArr, int i4) {
            if (m(b5) || (((b2 << 28) + (b5 + 112)) >> 30) != 0 || m(b6) || m(b7)) {
                throw InvalidProtocolBufferException.d();
            }
            int r4 = ((b2 & 7) << 18) | (r(b5) << 12) | (r(b6) << 6) | r(b7);
            cArr[i4] = l(r4);
            cArr[i4 + 1] = q(r4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void i(byte b2, char[] cArr, int i4) {
            cArr[i4] = (char) b2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte b2, byte b5, byte b6, char[] cArr, int i4) {
            if (m(b5) || ((b2 == -32 && b5 < -96) || ((b2 == -19 && b5 >= -96) || m(b6)))) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i4] = (char) (((b2 & 15) << 12) | (r(b5) << 6) | r(b6));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b2, byte b5, char[] cArr, int i4) {
            if (b2 < -62 || m(b5)) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i4] = (char) (((b2 & 31) << 6) | r(b5));
        }

        private static char l(int i4) {
            return (char) ((i4 >>> 10) + 55232);
        }

        private static boolean m(byte b2) {
            return b2 > -65;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean n(byte b2) {
            return b2 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean o(byte b2) {
            return b2 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean p(byte b2) {
            return b2 < -32;
        }

        private static char q(int i4) {
            return (char) ((i4 & 1023) + 56320);
        }

        private static int r(byte b2) {
            return b2 & 63;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class b {
        b() {
        }

        abstract String a(byte[] bArr, int i4, int i5);

        abstract int b(String str, byte[] bArr, int i4, int i5);
    }

    /* loaded from: classes.dex */
    static final class c extends b {
        c() {
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.b
        String a(byte[] bArr, int i4, int i5) {
            if ((i4 | i5 | ((bArr.length - i4) - i5)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i5)));
            }
            int i6 = i4 + i5;
            char[] cArr = new char[i5];
            int i7 = 0;
            while (i4 < i6) {
                byte b2 = bArr[i4];
                if (!a.n(b2)) {
                    break;
                }
                i4++;
                a.i(b2, cArr, i7);
                i7++;
            }
            int i8 = i7;
            while (i4 < i6) {
                int i9 = i4 + 1;
                byte b5 = bArr[i4];
                if (a.n(b5)) {
                    int i10 = i8 + 1;
                    a.i(b5, cArr, i8);
                    while (i9 < i6) {
                        byte b6 = bArr[i9];
                        if (!a.n(b6)) {
                            break;
                        }
                        i9++;
                        a.i(b6, cArr, i10);
                        i10++;
                    }
                    i8 = i10;
                    i4 = i9;
                } else if (a.p(b5)) {
                    if (i9 >= i6) {
                        throw InvalidProtocolBufferException.d();
                    }
                    i4 += 2;
                    a.k(b5, bArr[i9], cArr, i8);
                    i8++;
                } else if (a.o(b5)) {
                    if (i9 >= i6 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int i11 = i4 + 2;
                    i4 += 3;
                    a.j(b5, bArr[i9], bArr[i11], cArr, i8);
                    i8++;
                } else {
                    if (i9 >= i6 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte b7 = bArr[i9];
                    int i12 = i4 + 3;
                    byte b8 = bArr[i4 + 2];
                    i4 += 4;
                    a.h(b5, b7, b8, bArr[i12], cArr, i8);
                    i8 += 2;
                }
            }
            return new String(cArr, 0, i8);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        
            return r10 + r0;
         */
        @Override // androidx.datastore.preferences.protobuf.Utf8.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        int b(java.lang.String r8, byte[] r9, int r10, int r11) {
            /*
                Method dump skipped, instructions count: 254
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Utf8.c.b(java.lang.String, byte[], int, int):int");
        }
    }

    /* loaded from: classes.dex */
    static final class d extends b {
        d() {
        }

        static boolean c() {
            return f1.B() && f1.C();
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.b
        String a(byte[] bArr, int i4, int i5) {
            Charset charset = u.f5090b;
            String str = new String(bArr, i4, i5, charset);
            if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i4, i5 + i4))) {
                throw InvalidProtocolBufferException.d();
            }
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.Utf8.b
        int b(String str, byte[] bArr, int i4, int i5) {
            long j2;
            String str2;
            String str3;
            int i6;
            long j4;
            long j5;
            char charAt;
            long j6 = i4;
            long j7 = i5 + j6;
            int length = str.length();
            String str4 = " at index ";
            String str5 = "Failed writing ";
            if (length > i5 || bArr.length - i5 < i4) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + (i4 + i5));
            }
            int i7 = 0;
            while (true) {
                j2 = 1;
                if (i7 >= length || (charAt = str.charAt(i7)) >= 128) {
                    break;
                }
                f1.H(bArr, j6, (byte) charAt);
                i7++;
                j6 = 1 + j6;
            }
            if (i7 == length) {
                return (int) j6;
            }
            while (i7 < length) {
                char charAt2 = str.charAt(i7);
                if (charAt2 >= 128 || j6 >= j7) {
                    if (charAt2 >= 2048 || j6 > j7 - 2) {
                        str2 = str4;
                        str3 = str5;
                        if ((charAt2 >= 55296 && 57343 >= charAt2) || j6 > j7 - 3) {
                            if (j6 > j7 - 4) {
                                if (55296 <= charAt2 && charAt2 <= 57343 && ((i6 = i7 + 1) == length || !Character.isSurrogatePair(charAt2, str.charAt(i6)))) {
                                    throw new UnpairedSurrogateException(i7, length);
                                }
                                throw new ArrayIndexOutOfBoundsException(str3 + charAt2 + str2 + j6);
                            }
                            int i8 = i7 + 1;
                            if (i8 != length) {
                                char charAt3 = str.charAt(i8);
                                if (Character.isSurrogatePair(charAt2, charAt3)) {
                                    int codePoint = Character.toCodePoint(charAt2, charAt3);
                                    j4 = 1;
                                    f1.H(bArr, j6, (byte) ((codePoint >>> 18) | 240));
                                    j5 = j7;
                                    f1.H(bArr, j6 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j8 = j6 + 3;
                                    f1.H(bArr, j6 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j6 += 4;
                                    f1.H(bArr, j8, (byte) ((codePoint & 63) | 128));
                                    i7 = i8;
                                } else {
                                    i7 = i8;
                                }
                            }
                            throw new UnpairedSurrogateException(i7 - 1, length);
                        }
                        f1.H(bArr, j6, (byte) ((charAt2 >>> '\f') | 480));
                        long j9 = j6 + 2;
                        f1.H(bArr, j6 + 1, (byte) (((charAt2 >>> 6) & 63) | 128));
                        j6 += 3;
                        f1.H(bArr, j9, (byte) ((charAt2 & '?') | 128));
                    } else {
                        str2 = str4;
                        str3 = str5;
                        long j10 = j6 + j2;
                        f1.H(bArr, j6, (byte) ((charAt2 >>> 6) | 960));
                        j6 += 2;
                        f1.H(bArr, j10, (byte) ((charAt2 & '?') | 128));
                    }
                    j5 = j7;
                    j4 = 1;
                } else {
                    f1.H(bArr, j6, (byte) charAt2);
                    j5 = j7;
                    str3 = str5;
                    j4 = j2;
                    j6 += j2;
                    str2 = str4;
                }
                i7++;
                str4 = str2;
                str5 = str3;
                j2 = j4;
                j7 = j5;
            }
            return (int) j6;
        }
    }

    static {
        a = (!d.c() || androidx.datastore.preferences.protobuf.d.c()) ? new c() : new d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(byte[] bArr, int i4, int i5) {
        return a.a(bArr, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(String str, byte[] bArr, int i4, int i5) {
        return a.b(str, bArr, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length && str.charAt(i4) < 128) {
            i4++;
        }
        int i5 = length;
        while (true) {
            if (i4 < length) {
                char charAt = str.charAt(i4);
                if (charAt >= 2048) {
                    i5 += d(str, i4);
                    break;
                }
                i5 += (127 - charAt) >>> 31;
                i4++;
            } else {
                break;
            }
        }
        if (i5 >= length) {
            return i5;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i5 + 4294967296L));
    }

    private static int d(String str, int i4) {
        int length = str.length();
        int i5 = 0;
        while (i4 < length) {
            char charAt = str.charAt(i4);
            if (charAt < 2048) {
                i5 += (127 - charAt) >>> 31;
            } else {
                i5 += 2;
                if (55296 <= charAt && charAt <= 57343) {
                    if (Character.codePointAt(str, i4) < 65536) {
                        throw new UnpairedSurrogateException(i4, length);
                    }
                    i4++;
                }
            }
            i4++;
        }
        return i5;
    }
}
