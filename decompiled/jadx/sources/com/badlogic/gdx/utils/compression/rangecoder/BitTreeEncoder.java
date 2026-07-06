package com.badlogic.gdx.utils.compression.rangecoder;

/* loaded from: classes.dex */
public class BitTreeEncoder {
    short[] Models;
    int NumBitLevels;

    public BitTreeEncoder(int i4) {
        this.NumBitLevels = i4;
        this.Models = new short[1 << i4];
    }

    public static void ReverseEncode(short[] sArr, int i4, Encoder encoder, int i5, int i6) {
        int i7 = 1;
        for (int i8 = 0; i8 < i5; i8++) {
            int i9 = i6 & 1;
            encoder.Encode(sArr, i4 + i7, i9);
            i7 = (i7 << 1) | i9;
            i6 >>= 1;
        }
    }

    public static int ReverseGetPrice(short[] sArr, int i4, int i5, int i6) {
        int i7 = 0;
        int i8 = 1;
        while (i5 != 0) {
            int i9 = i6 & 1;
            i6 >>>= 1;
            i7 += Encoder.GetPrice(sArr[i4 + i8], i9);
            i8 = (i8 << 1) | i9;
            i5--;
        }
        return i7;
    }

    public void Encode(Encoder encoder, int i4) {
        int i5 = this.NumBitLevels;
        int i6 = 1;
        while (i5 != 0) {
            i5--;
            int i7 = (i4 >>> i5) & 1;
            encoder.Encode(this.Models, i6, i7);
            i6 = (i6 << 1) | i7;
        }
    }

    public int GetPrice(int i4) {
        int i5 = this.NumBitLevels;
        int i6 = 0;
        int i7 = 1;
        while (i5 != 0) {
            i5--;
            int i8 = (i4 >>> i5) & 1;
            i6 += Encoder.GetPrice(this.Models[i7], i8);
            i7 = (i7 << 1) + i8;
        }
        return i6;
    }

    public void Init() {
        Decoder.InitBitModels(this.Models);
    }

    public void ReverseEncode(Encoder encoder, int i4) {
        int i5 = 1;
        for (int i6 = 0; i6 < this.NumBitLevels; i6++) {
            int i7 = i4 & 1;
            encoder.Encode(this.Models, i5, i7);
            i5 = (i5 << 1) | i7;
            i4 >>= 1;
        }
    }

    public int ReverseGetPrice(int i4) {
        int i5 = 0;
        int i6 = 1;
        for (int i7 = this.NumBitLevels; i7 != 0; i7--) {
            int i8 = i4 & 1;
            i4 >>>= 1;
            i5 += Encoder.GetPrice(this.Models[i6], i8);
            i6 = (i6 << 1) | i8;
        }
        return i5;
    }
}
