package com.badlogic.gdx.utils.compression.rangecoder;

/* loaded from: classes.dex */
public class BitTreeDecoder {
    short[] Models;
    int NumBitLevels;

    public BitTreeDecoder(int i4) {
        this.NumBitLevels = i4;
        this.Models = new short[1 << i4];
    }

    public static int ReverseDecode(short[] sArr, int i4, Decoder decoder, int i5) {
        int i6 = 1;
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            int DecodeBit = decoder.DecodeBit(sArr, i4 + i6);
            i6 = (i6 << 1) + DecodeBit;
            i7 |= DecodeBit << i8;
        }
        return i7;
    }

    public int Decode(Decoder decoder) {
        int i4 = 1;
        for (int i5 = this.NumBitLevels; i5 != 0; i5--) {
            i4 = decoder.DecodeBit(this.Models, i4) + (i4 << 1);
        }
        return i4 - (1 << this.NumBitLevels);
    }

    public void Init() {
        Decoder.InitBitModels(this.Models);
    }

    public int ReverseDecode(Decoder decoder) {
        int i4 = 1;
        int i5 = 0;
        for (int i6 = 0; i6 < this.NumBitLevels; i6++) {
            int DecodeBit = decoder.DecodeBit(this.Models, i4);
            i4 = (i4 << 1) + DecodeBit;
            i5 |= DecodeBit << i6;
        }
        return i5;
    }
}
