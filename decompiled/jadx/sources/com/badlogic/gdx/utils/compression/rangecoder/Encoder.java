package com.badlogic.gdx.utils.compression.rangecoder;

import java.io.OutputStream;

/* loaded from: classes.dex */
public class Encoder {
    private static int[] ProbPrices = new int[512];
    static final int kBitModelTotal = 2048;
    static final int kNumBitModelTotalBits = 11;
    public static final int kNumBitPriceShiftBits = 6;
    static final int kNumMoveBits = 5;
    static final int kNumMoveReducingBits = 2;
    static final int kTopMask = -16777216;
    long Low;
    int Range;
    OutputStream Stream;
    int _cache;
    int _cacheSize;
    long _position;

    static {
        for (int i4 = 8; i4 >= 0; i4--) {
            int i5 = 8 - i4;
            int i6 = 1 << (9 - i4);
            for (int i7 = 1 << i5; i7 < i6; i7++) {
                ProbPrices[i7] = (i4 << 6) + (((i6 - i7) << 6) >>> i5);
            }
        }
    }

    public static int GetPrice(int i4, int i5) {
        return ProbPrices[(((i4 - i5) ^ (-i5)) & 2047) >>> 2];
    }

    public static int GetPrice0(int i4) {
        return ProbPrices[i4 >>> 2];
    }

    public static int GetPrice1(int i4) {
        return ProbPrices[(2048 - i4) >>> 2];
    }

    public static void InitBitModels(short[] sArr) {
        for (int i4 = 0; i4 < sArr.length; i4++) {
            sArr[i4] = 1024;
        }
    }

    public void Encode(short[] sArr, int i4, int i5) {
        short s4 = sArr[i4];
        int i6 = this.Range;
        int i7 = (i6 >>> 11) * s4;
        if (i5 == 0) {
            this.Range = i7;
            sArr[i4] = (short) (s4 + ((2048 - s4) >>> 5));
        } else {
            this.Low += i7 & 4294967295L;
            this.Range = i6 - i7;
            sArr[i4] = (short) (s4 - (s4 >>> 5));
        }
        int i8 = this.Range;
        if ((kTopMask & i8) == 0) {
            this.Range = i8 << 8;
            ShiftLow();
        }
    }

    public void EncodeDirectBits(int i4, int i5) {
        for (int i6 = i5 - 1; i6 >= 0; i6--) {
            int i7 = this.Range >>> 1;
            this.Range = i7;
            if (((i4 >>> i6) & 1) == 1) {
                this.Low += i7;
            }
            if ((kTopMask & i7) == 0) {
                this.Range = i7 << 8;
                ShiftLow();
            }
        }
    }

    public void FlushData() {
        for (int i4 = 0; i4 < 5; i4++) {
            ShiftLow();
        }
    }

    public void FlushStream() {
        this.Stream.flush();
    }

    public long GetProcessedSizeAdd() {
        return this._cacheSize + this._position + 4;
    }

    public void Init() {
        this._position = 0L;
        this.Low = 0L;
        this.Range = -1;
        this._cacheSize = 1;
        this._cache = 0;
    }

    public void ReleaseStream() {
        this.Stream = null;
    }

    public void SetStream(OutputStream outputStream) {
        this.Stream = outputStream;
    }

    public void ShiftLow() {
        long j2 = this.Low;
        int i4 = (int) (j2 >>> 32);
        if (i4 != 0 || j2 < 4278190080L) {
            this._position += this._cacheSize;
            int i5 = this._cache;
            while (true) {
                this.Stream.write(i5 + i4);
                int i6 = this._cacheSize - 1;
                this._cacheSize = i6;
                if (i6 == 0) {
                    break;
                } else {
                    i5 = 255;
                }
            }
            this._cache = ((int) this.Low) >>> 24;
        }
        this._cacheSize++;
        this.Low = (this.Low & 16777215) << 8;
    }
}
