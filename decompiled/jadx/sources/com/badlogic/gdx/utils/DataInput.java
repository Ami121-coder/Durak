package com.badlogic.gdx.utils;

import java.io.DataInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public class DataInput extends DataInputStream {
    private char[] chars;

    public DataInput(InputStream inputStream) {
        super(inputStream);
        this.chars = new char[32];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037 A[LOOP:0: B:2:0x0002->B:9:0x0037, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void readUtf8_slow(int r3, int r4, int r5) {
        /*
            r2 = this;
            char[] r0 = r2.chars
        L2:
            int r1 = r5 >> 4
            switch(r1) {
                case 0: goto L2f;
                case 1: goto L2f;
                case 2: goto L2f;
                case 3: goto L2f;
                case 4: goto L2f;
                case 5: goto L2f;
                case 6: goto L2f;
                case 7: goto L2f;
                case 8: goto L7;
                case 9: goto L7;
                case 10: goto L7;
                case 11: goto L7;
                case 12: goto L20;
                case 13: goto L20;
                case 14: goto L8;
                default: goto L7;
            }
        L7:
            goto L32
        L8:
            r5 = r5 & 15
            int r5 = r5 << 12
            byte r1 = r2.readByte()
            r1 = r1 & 63
            int r1 = r1 << 6
            r5 = r5 | r1
            byte r1 = r2.readByte()
            r1 = r1 & 63
            r5 = r5 | r1
            char r5 = (char) r5
            r0[r4] = r5
            goto L32
        L20:
            r5 = r5 & 31
            int r5 = r5 << 6
            byte r1 = r2.readByte()
            r1 = r1 & 63
            r5 = r5 | r1
            char r5 = (char) r5
            r0[r4] = r5
            goto L32
        L2f:
            char r5 = (char) r5
            r0[r4] = r5
        L32:
            int r4 = r4 + 1
            if (r4 < r3) goto L37
            return
        L37:
            byte r5 = r2.readByte()
            r5 = r5 & 255(0xff, float:3.57E-43)
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.DataInput.readUtf8_slow(int, int, int):void");
    }

    public int readInt(boolean z4) {
        byte readByte = readByte();
        int i4 = readByte & Byte.MAX_VALUE;
        if ((readByte & 128) != 0) {
            byte readByte2 = readByte();
            i4 |= (readByte2 & Byte.MAX_VALUE) << 7;
            if ((readByte2 & 128) != 0) {
                byte readByte3 = readByte();
                i4 |= (readByte3 & Byte.MAX_VALUE) << 14;
                if ((readByte3 & 128) != 0) {
                    byte readByte4 = readByte();
                    i4 |= (readByte4 & Byte.MAX_VALUE) << 21;
                    if ((readByte4 & 128) != 0) {
                        i4 |= (readByte() & Byte.MAX_VALUE) << 28;
                    }
                }
            }
        }
        return z4 ? i4 : (i4 >>> 1) ^ (-(i4 & 1));
    }

    @Null
    public String readString() {
        int readInt = readInt(true);
        if (readInt == 0) {
            return null;
        }
        if (readInt == 1) {
            return "";
        }
        int i4 = readInt - 1;
        if (this.chars.length < i4) {
            this.chars = new char[i4];
        }
        char[] cArr = this.chars;
        int i5 = 0;
        byte b2 = 0;
        while (i5 < i4) {
            b2 = readByte();
            if (b2 < 0) {
                break;
            }
            cArr[i5] = (char) b2;
            i5++;
        }
        if (i5 < i4) {
            readUtf8_slow(i4, i5, b2 & 255);
        }
        return new String(cArr, 0, i4);
    }
}
