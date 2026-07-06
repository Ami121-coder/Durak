package com.badlogic.gdx.utils.compression.rangecoder;

import androidx.recyclerview.widget.RecyclerView;
import java.io.InputStream;

/* loaded from: classes.dex */
public class Decoder {
    static final int kBitModelTotal = 2048;
    static final int kNumBitModelTotalBits = 11;
    static final int kNumMoveBits = 5;
    static final int kTopMask = -16777216;
    int Code;
    int Range;
    InputStream Stream;

    public static void InitBitModels(short[] sArr) {
        for (int i4 = 0; i4 < sArr.length; i4++) {
            sArr[i4] = 1024;
        }
    }

    public int DecodeBit(short[] sArr, int i4) {
        short s4 = sArr[i4];
        int i5 = this.Range;
        int i6 = (i5 >>> 11) * s4;
        int i7 = this.Code;
        if ((i7 ^ RecyclerView.UNDEFINED_DURATION) < (Integer.MIN_VALUE ^ i6)) {
            this.Range = i6;
            sArr[i4] = (short) (s4 + ((2048 - s4) >>> 5));
            if ((i6 & kTopMask) != 0) {
                return 0;
            }
            this.Code = (i7 << 8) | this.Stream.read();
            this.Range <<= 8;
            return 0;
        }
        int i8 = i5 - i6;
        this.Range = i8;
        int i9 = i7 - i6;
        this.Code = i9;
        sArr[i4] = (short) (s4 - (s4 >>> 5));
        if ((i8 & kTopMask) != 0) {
            return 1;
        }
        this.Code = (i9 << 8) | this.Stream.read();
        this.Range <<= 8;
        return 1;
    }

    public final int DecodeDirectBits(int i4) {
        int i5 = 0;
        while (i4 != 0) {
            int i6 = this.Range >>> 1;
            this.Range = i6;
            int i7 = this.Code;
            int i8 = (i7 - i6) >>> 31;
            int i9 = i7 - ((i8 - 1) & i6);
            this.Code = i9;
            i5 = (i5 << 1) | (1 - i8);
            if ((i6 & kTopMask) == 0) {
                this.Code = (i9 << 8) | this.Stream.read();
                this.Range <<= 8;
            }
            i4--;
        }
        return i5;
    }

    public final void Init() {
        this.Code = 0;
        this.Range = -1;
        for (int i4 = 0; i4 < 5; i4++) {
            this.Code = (this.Code << 8) | this.Stream.read();
        }
    }

    public final void ReleaseStream() {
        this.Stream = null;
    }

    public final void SetStream(InputStream inputStream) {
        this.Stream = inputStream;
    }
}
