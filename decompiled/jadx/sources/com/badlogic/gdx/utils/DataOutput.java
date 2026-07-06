package com.badlogic.gdx.utils;

import com.badlogic.gdx.Input;
import java.io.DataOutputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class DataOutput extends DataOutputStream {
    public DataOutput(OutputStream outputStream) {
        super(outputStream);
    }

    private void writeString_slow(String str, int i4, int i5) {
        while (i5 < i4) {
            char charAt = str.charAt(i5);
            if (charAt <= 127) {
                write((byte) charAt);
            } else if (charAt > 2047) {
                write((byte) (((charAt >> '\f') & 15) | 224));
                write((byte) (((charAt >> 6) & 63) | 128));
                write((byte) ((charAt & '?') | 128));
            } else {
                write((byte) (((charAt >> 6) & 31) | Input.Keys.F22));
                write((byte) ((charAt & '?') | 128));
            }
            i5++;
        }
    }

    public int writeInt(int i4, boolean z4) {
        if (!z4) {
            i4 = (i4 >> 31) ^ (i4 << 1);
        }
        int i5 = i4 >>> 7;
        if (i5 == 0) {
            write((byte) i4);
            return 1;
        }
        write((byte) ((i4 & 127) | 128));
        int i6 = i4 >>> 14;
        if (i6 == 0) {
            write((byte) i5);
            return 2;
        }
        write((byte) (i5 | 128));
        int i7 = i4 >>> 21;
        if (i7 == 0) {
            write((byte) i6);
            return 3;
        }
        write((byte) (i6 | 128));
        int i8 = i4 >>> 28;
        if (i8 == 0) {
            write((byte) i7);
            return 4;
        }
        write((byte) (i7 | 128));
        write((byte) i8);
        return 5;
    }

    public void writeString(@Null String str) {
        int i4 = 0;
        if (str == null) {
            write(0);
            return;
        }
        int length = str.length();
        if (length == 0) {
            writeByte(1);
            return;
        }
        writeInt(length + 1, true);
        while (i4 < length) {
            char charAt = str.charAt(i4);
            if (charAt > 127) {
                break;
            }
            write((byte) charAt);
            i4++;
        }
        if (i4 < length) {
            writeString_slow(str, length, i4);
        }
    }
}
