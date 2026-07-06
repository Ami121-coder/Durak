package com.badlogic.gdx.utils.compression;

/* loaded from: classes.dex */
public class CRC {
    public static int[] Table = new int[256];
    int _value = -1;

    static {
        for (int i4 = 0; i4 < 256; i4++) {
            int i5 = i4;
            for (int i6 = 0; i6 < 8; i6++) {
                i5 = (i5 & 1) != 0 ? (i5 >>> 1) ^ (-306674912) : i5 >>> 1;
            }
            Table[i4] = i5;
        }
    }

    public int GetDigest() {
        return ~this._value;
    }

    public void Init() {
        this._value = -1;
    }

    public void Update(byte[] bArr) {
        for (byte b2 : bArr) {
            int[] iArr = Table;
            int i4 = this._value;
            this._value = iArr[(b2 ^ i4) & 255] ^ (i4 >>> 8);
        }
    }

    public void Update(byte[] bArr, int i4, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            int[] iArr = Table;
            int i7 = this._value;
            this._value = iArr[(bArr[i4 + i6] ^ i7) & 255] ^ (i7 >>> 8);
        }
    }

    public void UpdateByte(int i4) {
        int[] iArr = Table;
        int i5 = this._value;
        this._value = iArr[(i4 ^ i5) & 255] ^ (i5 >>> 8);
    }
}
