package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public class Base64Coder {
    private static final String systemLineSeparator = Application.s("ೃ");
    public static final CharMap regularMap = new CharMap('+', '/');
    public static final CharMap urlsafeMap = new CharMap('-', '_');

    /* loaded from: classes.dex */
    public static class CharMap {
        protected final char[] encodingMap = new char[64];
        protected final byte[] decodingMap = new byte[128];

        public CharMap(char c2, char c4) {
            char c5 = 'A';
            int i4 = 0;
            while (c5 <= 'Z') {
                this.encodingMap[i4] = c5;
                c5 = (char) (c5 + 1);
                i4++;
            }
            char c6 = 'a';
            while (c6 <= 'z') {
                this.encodingMap[i4] = c6;
                c6 = (char) (c6 + 1);
                i4++;
            }
            char c7 = '0';
            while (c7 <= '9') {
                this.encodingMap[i4] = c7;
                c7 = (char) (c7 + 1);
                i4++;
            }
            char[] cArr = this.encodingMap;
            cArr[i4] = c2;
            cArr[i4 + 1] = c4;
            int i5 = 0;
            while (true) {
                byte[] bArr = this.decodingMap;
                if (i5 >= bArr.length) {
                    break;
                }
                bArr[i5] = -1;
                i5++;
            }
            for (int i6 = 0; i6 < 64; i6++) {
                this.decodingMap[this.encodingMap[i6]] = (byte) i6;
            }
        }

        public byte[] getDecodingMap() {
            return this.decodingMap;
        }

        public char[] getEncodingMap() {
            return this.encodingMap;
        }
    }

    private Base64Coder() {
    }

    public static byte[] decode(String str) {
        return decode(str.toCharArray());
    }

    public static byte[] decode(String str, CharMap charMap) {
        return decode(str.toCharArray(), charMap);
    }

    public static byte[] decode(char[] cArr) {
        return decode(cArr, 0, cArr.length, regularMap.decodingMap);
    }

    public static byte[] decode(char[] cArr, int i4, int i5, CharMap charMap) {
        return decode(cArr, i4, i5, charMap.decodingMap);
    }

    public static byte[] decode(char[] cArr, int i4, int i5, byte[] bArr) {
        char c2;
        if (i5 % 4 != 0) {
            throw new IllegalArgumentException(Application.s("\u0cc5"));
        }
        while (i5 > 0 && cArr[(i4 + i5) - 1] == '=') {
            i5--;
        }
        int i6 = (i5 * 3) / 4;
        byte[] bArr2 = new byte[i6];
        int i7 = i5 + i4;
        int i8 = 0;
        while (i4 < i7) {
            char c4 = cArr[i4];
            int i9 = i4 + 2;
            char c5 = cArr[i4 + 1];
            char c6 = 'A';
            if (i9 < i7) {
                i4 += 3;
                c2 = cArr[i9];
            } else {
                i4 = i9;
                c2 = 'A';
            }
            if (i4 < i7) {
                c6 = cArr[i4];
                i4++;
            }
            String s4 = Application.s("ೄ");
            if (c4 > 127 || c5 > 127 || c2 > 127 || c6 > 127) {
                throw new IllegalArgumentException(s4);
            }
            byte b2 = bArr[c4];
            byte b5 = bArr[c5];
            byte b6 = bArr[c2];
            byte b7 = bArr[c6];
            if (b2 < 0 || b5 < 0 || b6 < 0 || b7 < 0) {
                throw new IllegalArgumentException(s4);
            }
            int i10 = (b2 << 2) | (b5 >>> 4);
            int i11 = ((b5 & 15) << 4) | (b6 >>> 2);
            int i12 = ((b6 & 3) << 6) | b7;
            int i13 = i8 + 1;
            bArr2[i8] = (byte) i10;
            if (i13 < i6) {
                bArr2[i13] = (byte) i11;
                i13 = i8 + 2;
            }
            if (i13 < i6) {
                i8 = i13 + 1;
                bArr2[i13] = (byte) i12;
            } else {
                i8 = i13;
            }
        }
        return bArr2;
    }

    public static byte[] decode(char[] cArr, CharMap charMap) {
        return decode(cArr, 0, cArr.length, charMap);
    }

    public static byte[] decode(char[] cArr, byte[] bArr) {
        return decode(cArr, 0, cArr.length, bArr);
    }

    public static byte[] decodeLines(String str) {
        return decodeLines(str, regularMap.decodingMap);
    }

    public static byte[] decodeLines(String str, CharMap charMap) {
        return decodeLines(str, charMap.decodingMap);
    }

    public static byte[] decodeLines(String str, byte[] bArr) {
        char[] cArr = new char[str.length()];
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char charAt = str.charAt(i5);
            if (charAt != ' ' && charAt != '\r' && charAt != '\n' && charAt != '\t') {
                cArr[i4] = charAt;
                i4++;
            }
        }
        return decode(cArr, 0, i4, bArr);
    }

    public static String decodeString(String str) {
        return decodeString(str, false);
    }

    public static String decodeString(String str, boolean z4) {
        return new String(decode(str.toCharArray(), (z4 ? urlsafeMap : regularMap).decodingMap));
    }

    public static char[] encode(byte[] bArr) {
        return encode(bArr, regularMap.encodingMap);
    }

    public static char[] encode(byte[] bArr, int i4) {
        return encode(bArr, 0, i4, regularMap.encodingMap);
    }

    public static char[] encode(byte[] bArr, int i4, int i5, CharMap charMap) {
        return encode(bArr, i4, i5, charMap.encodingMap);
    }

    public static char[] encode(byte[] bArr, int i4, int i5, char[] cArr) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = ((i5 * 4) + 2) / 3;
        char[] cArr2 = new char[((i5 + 2) / 3) * 4];
        int i11 = i5 + i4;
        int i12 = 0;
        while (i4 < i11) {
            int i13 = i4 + 1;
            byte b2 = bArr[i4];
            int i14 = b2 & 255;
            if (i13 < i11) {
                i6 = i4 + 2;
                i7 = bArr[i13] & 255;
            } else {
                i6 = i13;
                i7 = 0;
            }
            if (i6 < i11) {
                i8 = i6 + 1;
                i9 = bArr[i6] & 255;
            } else {
                i8 = i6;
                i9 = 0;
            }
            int i15 = ((b2 & 3) << 4) | (i7 >>> 4);
            int i16 = ((i7 & 15) << 2) | (i9 >>> 6);
            int i17 = i9 & 63;
            cArr2[i12] = cArr[i14 >>> 2];
            int i18 = i12 + 2;
            cArr2[i12 + 1] = cArr[i15];
            char c2 = '=';
            cArr2[i18] = i18 < i10 ? cArr[i16] : '=';
            int i19 = i12 + 3;
            if (i19 < i10) {
                c2 = cArr[i17];
            }
            cArr2[i19] = c2;
            i12 += 4;
            i4 = i8;
        }
        return cArr2;
    }

    public static char[] encode(byte[] bArr, CharMap charMap) {
        return encode(bArr, 0, bArr.length, charMap);
    }

    public static char[] encode(byte[] bArr, char[] cArr) {
        return encode(bArr, 0, bArr.length, cArr);
    }

    public static String encodeLines(byte[] bArr) {
        return encodeLines(bArr, 0, bArr.length, 76, Application.s("ೃ"), regularMap.encodingMap);
    }

    public static String encodeLines(byte[] bArr, int i4, int i5, int i6, String str, CharMap charMap) {
        return encodeLines(bArr, i4, i5, i6, str, charMap.encodingMap);
    }

    public static String encodeLines(byte[] bArr, int i4, int i5, int i6, String str, char[] cArr) {
        int i7 = (i6 * 3) / 4;
        if (i7 <= 0) {
            throw new IllegalArgumentException();
        }
        StringBuilder stringBuilder = new StringBuilder((((i5 + 2) / 3) * 4) + ((((i5 + i7) - 1) / i7) * str.length()));
        int i8 = 0;
        while (i8 < i5) {
            int min = Math.min(i5 - i8, i7);
            stringBuilder.append(encode(bArr, i4 + i8, min, cArr));
            stringBuilder.append(str);
            i8 += min;
        }
        return stringBuilder.toString();
    }

    public static String encodeString(String str) {
        return encodeString(str, false);
    }

    public static String encodeString(String str, boolean z4) {
        try {
            return new String(encode(str.getBytes(Application.s("ೆ")), (z4 ? urlsafeMap : regularMap).encodingMap));
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }
}
