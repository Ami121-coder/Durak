package com.badlogic.gdx.utils.compression.lzma;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL31;
import com.badlogic.gdx.utils.compression.ICodeProgress;
import com.badlogic.gdx.utils.compression.lz.BinTree;
import com.badlogic.gdx.utils.compression.rangecoder.BitTreeEncoder;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class Encoder {
    public static final int EMatchFinderTypeBT2 = 0;
    public static final int EMatchFinderTypeBT4 = 1;
    static byte[] g_FastPos = null;
    static final int kDefaultDictionaryLogSize = 22;
    static final int kIfinityPrice = 268435455;
    static final int kNumFastBytesDefault = 32;
    public static final int kNumLenSpecSymbols = 16;
    static final int kNumOpts = 4096;
    public static final int kPropSize = 5;
    int _additionalOffset;
    int _alignPriceCount;
    boolean _finished;
    InputStream _inStream;
    int _longestMatchLength;
    boolean _longestMatchWasFound;
    int _matchPriceCount;
    int _numDistancePairs;
    int _optimumCurrentIndex;
    int _optimumEndIndex;
    byte _previousByte;
    int backRes;
    long nowPos64;
    int _state = Base.StateInit();
    int[] _repDistances = new int[4];
    Optimal[] _optimum = new Optimal[4096];
    BinTree _matchFinder = null;
    com.badlogic.gdx.utils.compression.rangecoder.Encoder _rangeEncoder = new com.badlogic.gdx.utils.compression.rangecoder.Encoder();
    short[] _isMatch = new short[Input.Keys.F22];
    short[] _isRep = new short[12];
    short[] _isRepG0 = new short[12];
    short[] _isRepG1 = new short[12];
    short[] _isRepG2 = new short[12];
    short[] _isRep0Long = new short[Input.Keys.F22];
    BitTreeEncoder[] _posSlotEncoder = new BitTreeEncoder[4];
    short[] _posEncoders = new short[114];
    BitTreeEncoder _posAlignEncoder = new BitTreeEncoder(4);
    LenPriceTableEncoder _lenEncoder = new LenPriceTableEncoder();
    LenPriceTableEncoder _repMatchLenEncoder = new LenPriceTableEncoder();
    LiteralEncoder _literalEncoder = new LiteralEncoder();
    int[] _matchDistances = new int[548];
    int _numFastBytes = 32;
    int[] _posSlotPrices = new int[256];
    int[] _distancesPrices = new int[512];
    int[] _alignPrices = new int[16];
    int _distTableSize = 44;
    int _posStateBits = 2;
    int _posStateMask = 3;
    int _numLiteralPosStateBits = 0;
    int _numLiteralContextBits = 3;
    int _dictionarySize = 4194304;
    int _dictionarySizePrev = -1;
    int _numFastBytesPrev = -1;
    int _matchFinderType = 1;
    boolean _writeEndMark = false;
    boolean _needReleaseMFStream = false;
    int[] reps = new int[4];
    int[] repLens = new int[4];
    long[] processedInSize = new long[1];
    long[] processedOutSize = new long[1];
    boolean[] finished = new boolean[1];
    byte[] properties = new byte[5];
    int[] tempPrices = new int[128];

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LenEncoder {
        short[] _choice = new short[2];
        BitTreeEncoder[] _lowCoder = new BitTreeEncoder[16];
        BitTreeEncoder[] _midCoder = new BitTreeEncoder[16];
        BitTreeEncoder _highCoder = new BitTreeEncoder(8);

        public LenEncoder() {
            for (int i4 = 0; i4 < 16; i4++) {
                this._lowCoder[i4] = new BitTreeEncoder(3);
                this._midCoder[i4] = new BitTreeEncoder(3);
            }
        }

        public void Encode(com.badlogic.gdx.utils.compression.rangecoder.Encoder encoder, int i4, int i5) {
            if (i4 < 8) {
                encoder.Encode(this._choice, 0, 0);
                this._lowCoder[i5].Encode(encoder, i4);
                return;
            }
            int i6 = i4 - 8;
            encoder.Encode(this._choice, 0, 1);
            if (i6 < 8) {
                encoder.Encode(this._choice, 1, 0);
                this._midCoder[i5].Encode(encoder, i6);
            } else {
                encoder.Encode(this._choice, 1, 1);
                this._highCoder.Encode(encoder, i4 - 16);
            }
        }

        public void Init(int i4) {
            com.badlogic.gdx.utils.compression.rangecoder.Encoder.InitBitModels(this._choice);
            for (int i5 = 0; i5 < i4; i5++) {
                this._lowCoder[i5].Init();
                this._midCoder[i5].Init();
            }
            this._highCoder.Init();
        }

        public void SetPrices(int i4, int i5, int[] iArr, int i6) {
            int i7 = 0;
            int GetPrice0 = com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice0(this._choice[0]);
            int GetPrice1 = com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice1(this._choice[0]);
            int GetPrice02 = com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice0(this._choice[1]) + GetPrice1;
            int GetPrice12 = GetPrice1 + com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice1(this._choice[1]);
            while (i7 < 8) {
                if (i7 >= i5) {
                    return;
                }
                iArr[i6 + i7] = this._lowCoder[i4].GetPrice(i7) + GetPrice0;
                i7++;
            }
            while (i7 < 16) {
                if (i7 >= i5) {
                    return;
                }
                iArr[i6 + i7] = this._midCoder[i4].GetPrice(i7 - 8) + GetPrice02;
                i7++;
            }
            while (i7 < i5) {
                iArr[i6 + i7] = this._highCoder.GetPrice(i7 - 16) + GetPrice12;
                i7++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LenPriceTableEncoder extends LenEncoder {
        int[] _counters;
        int[] _prices;
        int _tableSize;

        LenPriceTableEncoder() {
            super();
            this._prices = new int[GL20.GL_DONT_CARE];
            this._counters = new int[16];
        }

        @Override // com.badlogic.gdx.utils.compression.lzma.Encoder.LenEncoder
        public void Encode(com.badlogic.gdx.utils.compression.rangecoder.Encoder encoder, int i4, int i5) {
            super.Encode(encoder, i4, i5);
            int[] iArr = this._counters;
            int i6 = iArr[i5] - 1;
            iArr[i5] = i6;
            if (i6 == 0) {
                UpdateTable(i5);
            }
        }

        public int GetPrice(int i4, int i5) {
            return this._prices[(i5 * Base.kNumLenSymbols) + i4];
        }

        public void SetTableSize(int i4) {
            this._tableSize = i4;
        }

        void UpdateTable(int i4) {
            SetPrices(i4, this._tableSize, this._prices, i4 * Base.kNumLenSymbols);
            this._counters[i4] = this._tableSize;
        }

        public void UpdateTables(int i4) {
            for (int i5 = 0; i5 < i4; i5++) {
                UpdateTable(i5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LiteralEncoder {
        Encoder2[] m_Coders;
        int m_NumPosBits;
        int m_NumPrevBits;
        int m_PosMask;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class Encoder2 {
            short[] m_Encoders = new short[GL20.GL_SRC_COLOR];

            Encoder2() {
            }

            public void Encode(com.badlogic.gdx.utils.compression.rangecoder.Encoder encoder, byte b2) {
                int i4 = 1;
                for (int i5 = 7; i5 >= 0; i5--) {
                    int i6 = (b2 >> i5) & 1;
                    encoder.Encode(this.m_Encoders, i4, i6);
                    i4 = (i4 << 1) | i6;
                }
            }

            public void EncodeMatched(com.badlogic.gdx.utils.compression.rangecoder.Encoder encoder, byte b2, byte b5) {
                int i4;
                int i5 = 1;
                boolean z4 = true;
                for (int i6 = 7; i6 >= 0; i6--) {
                    int i7 = (b5 >> i6) & 1;
                    if (z4) {
                        int i8 = (b2 >> i6) & 1;
                        i4 = ((i8 + 1) << 8) + i5;
                        z4 = i8 == i7;
                    } else {
                        i4 = i5;
                    }
                    encoder.Encode(this.m_Encoders, i4, i7);
                    i5 = (i5 << 1) | i7;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0039 A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:7:0x0021). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public int GetPrice(boolean r8, byte r9, byte r10) {
                /*
                    r7 = this;
                    r0 = 0
                    r1 = 1
                    r2 = 7
                    if (r8 == 0) goto L27
                    r8 = r1
                L6:
                    if (r2 < 0) goto L28
                    int r3 = r9 >> r2
                    r3 = r3 & r1
                    int r4 = r10 >> r2
                    r4 = r4 & r1
                    short[] r5 = r7.m_Encoders
                    int r6 = r3 + 1
                    int r6 = r6 << 8
                    int r6 = r6 + r8
                    short r5 = r5[r6]
                    int r5 = com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice(r5, r4)
                    int r0 = r0 + r5
                    int r8 = r8 << 1
                    r8 = r8 | r4
                    if (r3 == r4) goto L24
                L21:
                    int r2 = r2 + (-1)
                    goto L28
                L24:
                    int r2 = r2 + (-1)
                    goto L6
                L27:
                    r8 = r1
                L28:
                    if (r2 < 0) goto L39
                    int r9 = r10 >> r2
                    r9 = r9 & r1
                    short[] r3 = r7.m_Encoders
                    short r3 = r3[r8]
                    int r3 = com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice(r3, r9)
                    int r0 = r0 + r3
                    int r8 = r8 << r1
                    r8 = r8 | r9
                    goto L21
                L39:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.compression.lzma.Encoder.LiteralEncoder.Encoder2.GetPrice(boolean, byte, byte):int");
            }

            public void Init() {
                com.badlogic.gdx.utils.compression.rangecoder.Encoder.InitBitModels(this.m_Encoders);
            }
        }

        LiteralEncoder() {
        }

        public void Create(int i4, int i5) {
            if (this.m_Coders != null && this.m_NumPrevBits == i5 && this.m_NumPosBits == i4) {
                return;
            }
            this.m_NumPosBits = i4;
            this.m_PosMask = (1 << i4) - 1;
            this.m_NumPrevBits = i5;
            int i6 = 1 << (i5 + i4);
            this.m_Coders = new Encoder2[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                this.m_Coders[i7] = new Encoder2();
            }
        }

        public Encoder2 GetSubCoder(int i4, byte b2) {
            Encoder2[] encoder2Arr = this.m_Coders;
            int i5 = i4 & this.m_PosMask;
            int i6 = this.m_NumPrevBits;
            return encoder2Arr[(i5 << i6) + ((b2 & 255) >>> (8 - i6))];
        }

        public void Init() {
            int i4 = 1 << (this.m_NumPrevBits + this.m_NumPosBits);
            for (int i5 = 0; i5 < i4; i5++) {
                this.m_Coders[i5].Init();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class Optimal {
        public int BackPrev;
        public int BackPrev2;
        public int Backs0;
        public int Backs1;
        public int Backs2;
        public int Backs3;
        public int PosPrev;
        public int PosPrev2;
        public boolean Prev1IsChar;
        public boolean Prev2;
        public int Price;
        public int State;

        Optimal() {
        }

        public boolean IsShortRep() {
            return this.BackPrev == 0;
        }

        public void MakeAsChar() {
            this.BackPrev = -1;
            this.Prev1IsChar = false;
        }

        public void MakeAsShortRep() {
            this.BackPrev = 0;
            this.Prev1IsChar = false;
        }
    }

    static {
        byte[] bArr = new byte[GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT];
        g_FastPos = bArr;
        bArr[0] = 0;
        bArr[1] = 1;
        int i4 = 2;
        for (int i5 = 2; i5 < 22; i5++) {
            int i6 = 1 << ((i5 >> 1) - 1);
            int i7 = 0;
            while (i7 < i6) {
                g_FastPos[i4] = (byte) i5;
                i7++;
                i4++;
            }
        }
    }

    public Encoder() {
        for (int i4 = 0; i4 < 4096; i4++) {
            this._optimum[i4] = new Optimal();
        }
        for (int i5 = 0; i5 < 4; i5++) {
            this._posSlotEncoder[i5] = new BitTreeEncoder(6);
        }
    }

    static int GetPosSlot(int i4) {
        return i4 < 2048 ? g_FastPos[i4] : i4 < 2097152 ? g_FastPos[i4 >> 10] + 20 : g_FastPos[i4 >> 20] + 40;
    }

    static int GetPosSlot2(int i4) {
        return i4 < 131072 ? g_FastPos[i4 >> 6] + 12 : i4 < 134217728 ? g_FastPos[i4 >> 16] + 32 : g_FastPos[i4 >> 26] + 52;
    }

    int Backward(int i4) {
        this._optimumEndIndex = i4;
        Optimal optimal = this._optimum[i4];
        int i5 = optimal.PosPrev;
        int i6 = optimal.BackPrev;
        while (true) {
            Optimal[] optimalArr = this._optimum;
            if (optimalArr[i4].Prev1IsChar) {
                optimalArr[i5].MakeAsChar();
                Optimal[] optimalArr2 = this._optimum;
                int i7 = i5 - 1;
                optimalArr2[i5].PosPrev = i7;
                Optimal optimal2 = optimalArr2[i4];
                if (optimal2.Prev2) {
                    Optimal optimal3 = optimalArr2[i7];
                    optimal3.Prev1IsChar = false;
                    optimal3.PosPrev = optimal2.PosPrev2;
                    optimal3.BackPrev = optimal2.BackPrev2;
                }
            }
            Optimal[] optimalArr3 = this._optimum;
            Optimal optimal4 = optimalArr3[i5];
            int i8 = optimal4.BackPrev;
            int i9 = optimal4.PosPrev;
            optimal4.BackPrev = i6;
            optimal4.PosPrev = i4;
            if (i5 <= 0) {
                Optimal optimal5 = optimalArr3[0];
                this.backRes = optimal5.BackPrev;
                int i10 = optimal5.PosPrev;
                this._optimumCurrentIndex = i10;
                return i10;
            }
            i4 = i5;
            i6 = i8;
            i5 = i9;
        }
    }

    void BaseInit() {
        this._state = Base.StateInit();
        this._previousByte = (byte) 0;
        for (int i4 = 0; i4 < 4; i4++) {
            this._repDistances[i4] = 0;
        }
    }

    boolean ChangePair(int i4, int i5) {
        return i4 < 33554432 && i5 >= (i4 << 7);
    }

    public void Code(InputStream inputStream, OutputStream outputStream, long j2, long j4, ICodeProgress iCodeProgress) {
        this._needReleaseMFStream = false;
        try {
            SetStreams(inputStream, outputStream, j2, j4);
            while (true) {
                CodeOneBlock(this.processedInSize, this.processedOutSize, this.finished);
                if (this.finished[0]) {
                    return;
                }
                if (iCodeProgress != null) {
                    iCodeProgress.SetProgress(this.processedInSize[0], this.processedOutSize[0]);
                }
            }
        } finally {
            ReleaseStreams();
        }
    }

    public void CodeOneBlock(long[] jArr, long[] jArr2, boolean[] zArr) {
        jArr[0] = 0;
        jArr2[0] = 0;
        zArr[0] = true;
        InputStream inputStream = this._inStream;
        if (inputStream != null) {
            this._matchFinder.SetStream(inputStream);
            this._matchFinder.Init();
            this._needReleaseMFStream = true;
            this._inStream = null;
        }
        if (this._finished) {
            return;
        }
        this._finished = true;
        long j2 = this.nowPos64;
        if (j2 == 0) {
            if (this._matchFinder.GetNumAvailableBytes() == 0) {
                Flush((int) this.nowPos64);
                return;
            }
            ReadMatchDistances();
            this._rangeEncoder.Encode(this._isMatch, (this._state << 4) + (((int) this.nowPos64) & this._posStateMask), 0);
            this._state = Base.StateUpdateChar(this._state);
            byte GetIndexByte = this._matchFinder.GetIndexByte(0 - this._additionalOffset);
            this._literalEncoder.GetSubCoder((int) this.nowPos64, this._previousByte).Encode(this._rangeEncoder, GetIndexByte);
            this._previousByte = GetIndexByte;
            this._additionalOffset--;
            this.nowPos64++;
        }
        if (this._matchFinder.GetNumAvailableBytes() == 0) {
            Flush((int) this.nowPos64);
            return;
        }
        while (true) {
            int GetOptimum = GetOptimum((int) this.nowPos64);
            int i4 = this.backRes;
            int i5 = ((int) this.nowPos64) & this._posStateMask;
            int i6 = (this._state << 4) + i5;
            if (GetOptimum == 1 && i4 == -1) {
                this._rangeEncoder.Encode(this._isMatch, i6, 0);
                byte GetIndexByte2 = this._matchFinder.GetIndexByte(0 - this._additionalOffset);
                LiteralEncoder.Encoder2 GetSubCoder = this._literalEncoder.GetSubCoder((int) this.nowPos64, this._previousByte);
                if (Base.StateIsCharState(this._state)) {
                    GetSubCoder.Encode(this._rangeEncoder, GetIndexByte2);
                } else {
                    GetSubCoder.EncodeMatched(this._rangeEncoder, this._matchFinder.GetIndexByte(((-1) - this._repDistances[0]) - this._additionalOffset), GetIndexByte2);
                }
                this._previousByte = GetIndexByte2;
                this._state = Base.StateUpdateChar(this._state);
            } else {
                this._rangeEncoder.Encode(this._isMatch, i6, 1);
                if (i4 < 4) {
                    this._rangeEncoder.Encode(this._isRep, this._state, 1);
                    if (i4 == 0) {
                        this._rangeEncoder.Encode(this._isRepG0, this._state, 0);
                        if (GetOptimum == 1) {
                            this._rangeEncoder.Encode(this._isRep0Long, i6, 0);
                        } else {
                            this._rangeEncoder.Encode(this._isRep0Long, i6, 1);
                        }
                    } else {
                        this._rangeEncoder.Encode(this._isRepG0, this._state, 1);
                        if (i4 == 1) {
                            this._rangeEncoder.Encode(this._isRepG1, this._state, 0);
                        } else {
                            this._rangeEncoder.Encode(this._isRepG1, this._state, 1);
                            this._rangeEncoder.Encode(this._isRepG2, this._state, i4 - 2);
                        }
                    }
                    if (GetOptimum == 1) {
                        this._state = Base.StateUpdateShortRep(this._state);
                    } else {
                        this._repMatchLenEncoder.Encode(this._rangeEncoder, GetOptimum - 2, i5);
                        this._state = Base.StateUpdateRep(this._state);
                    }
                    int i7 = this._repDistances[i4];
                    if (i4 != 0) {
                        while (i4 >= 1) {
                            int[] iArr = this._repDistances;
                            iArr[i4] = iArr[i4 - 1];
                            i4--;
                        }
                        this._repDistances[0] = i7;
                    }
                } else {
                    this._rangeEncoder.Encode(this._isRep, this._state, 0);
                    this._state = Base.StateUpdateMatch(this._state);
                    this._lenEncoder.Encode(this._rangeEncoder, GetOptimum - 2, i5);
                    int i8 = i4 - 4;
                    int GetPosSlot = GetPosSlot(i8);
                    this._posSlotEncoder[Base.GetLenToPosState(GetOptimum)].Encode(this._rangeEncoder, GetPosSlot);
                    if (GetPosSlot >= 4) {
                        int i9 = GetPosSlot >> 1;
                        int i10 = i9 - 1;
                        int i11 = ((GetPosSlot & 1) | 2) << i10;
                        int i12 = i8 - i11;
                        if (GetPosSlot < 14) {
                            BitTreeEncoder.ReverseEncode(this._posEncoders, (i11 - GetPosSlot) - 1, this._rangeEncoder, i10, i12);
                        } else {
                            this._rangeEncoder.EncodeDirectBits(i12 >> 4, i9 - 5);
                            this._posAlignEncoder.ReverseEncode(this._rangeEncoder, i12 & 15);
                            this._alignPriceCount++;
                        }
                    }
                    for (int i13 = 3; i13 >= 1; i13--) {
                        int[] iArr2 = this._repDistances;
                        iArr2[i13] = iArr2[i13 - 1];
                    }
                    this._repDistances[0] = i8;
                    this._matchPriceCount++;
                }
                this._previousByte = this._matchFinder.GetIndexByte((GetOptimum - 1) - this._additionalOffset);
            }
            int i14 = this._additionalOffset - GetOptimum;
            this._additionalOffset = i14;
            this.nowPos64 += GetOptimum;
            if (i14 == 0) {
                if (this._matchPriceCount >= 128) {
                    FillDistancesPrices();
                }
                if (this._alignPriceCount >= 16) {
                    FillAlignPrices();
                }
                jArr[0] = this.nowPos64;
                jArr2[0] = this._rangeEncoder.GetProcessedSizeAdd();
                if (this._matchFinder.GetNumAvailableBytes() == 0) {
                    Flush((int) this.nowPos64);
                    return;
                } else if (this.nowPos64 - j2 >= 4096) {
                    this._finished = false;
                    zArr[0] = false;
                    return;
                }
            }
        }
    }

    void Create() {
        if (this._matchFinder == null) {
            BinTree binTree = new BinTree();
            binTree.SetType(this._matchFinderType == 0 ? 2 : 4);
            this._matchFinder = binTree;
        }
        this._literalEncoder.Create(this._numLiteralPosStateBits, this._numLiteralContextBits);
        int i4 = this._dictionarySize;
        if (i4 == this._dictionarySizePrev && this._numFastBytesPrev == this._numFastBytes) {
            return;
        }
        this._matchFinder.Create(i4, 4096, this._numFastBytes, 274);
        this._dictionarySizePrev = this._dictionarySize;
        this._numFastBytesPrev = this._numFastBytes;
    }

    void FillAlignPrices() {
        for (int i4 = 0; i4 < 16; i4++) {
            this._alignPrices[i4] = this._posAlignEncoder.ReverseGetPrice(i4);
        }
        this._alignPriceCount = 0;
    }

    void FillDistancesPrices() {
        for (int i4 = 4; i4 < 128; i4++) {
            int GetPosSlot = GetPosSlot(i4);
            int i5 = (GetPosSlot >> 1) - 1;
            this.tempPrices[i4] = BitTreeEncoder.ReverseGetPrice(this._posEncoders, (r4 - GetPosSlot) - 1, i5, i4 - (((GetPosSlot & 1) | 2) << i5));
        }
        for (int i6 = 0; i6 < 4; i6++) {
            BitTreeEncoder bitTreeEncoder = this._posSlotEncoder[i6];
            int i7 = i6 << 6;
            for (int i8 = 0; i8 < this._distTableSize; i8++) {
                this._posSlotPrices[i7 + i8] = bitTreeEncoder.GetPrice(i8);
            }
            for (int i9 = 14; i9 < this._distTableSize; i9++) {
                int[] iArr = this._posSlotPrices;
                int i10 = i7 + i9;
                iArr[i10] = iArr[i10] + (((i9 >> 1) - 5) << 6);
            }
            int i11 = i6 * 128;
            int i12 = 0;
            while (i12 < 4) {
                this._distancesPrices[i11 + i12] = this._posSlotPrices[i7 + i12];
                i12++;
            }
            while (i12 < 128) {
                this._distancesPrices[i11 + i12] = this._posSlotPrices[GetPosSlot(i12) + i7] + this.tempPrices[i12];
                i12++;
            }
        }
        this._matchPriceCount = 0;
    }

    void Flush(int i4) {
        ReleaseMFStream();
        WriteEndMarker(i4 & this._posStateMask);
        this._rangeEncoder.FlushData();
        this._rangeEncoder.FlushStream();
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0650 A[EDGE_INSN: B:212:0x0650->B:213:0x0650 BREAK  A[LOOP:14: B:194:0x0561->B:218:0x0661], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0661 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x066d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0538  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int GetOptimum(int r25) {
        /*
            Method dump skipped, instructions count: 1661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.compression.lzma.Encoder.GetOptimum(int):int");
    }

    int GetPosLenPrice(int i4, int i5, int i6) {
        int i7;
        int GetLenToPosState = Base.GetLenToPosState(i5);
        if (i4 < 128) {
            i7 = this._distancesPrices[(GetLenToPosState * 128) + i4];
        } else {
            i7 = this._alignPrices[i4 & 15] + this._posSlotPrices[(GetLenToPosState << 6) + GetPosSlot2(i4)];
        }
        return i7 + this._lenEncoder.GetPrice(i5 - 2, i6);
    }

    int GetPureRepPrice(int i4, int i5, int i6) {
        int GetPrice;
        if (i4 == 0) {
            return com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice0(this._isRepG0[i5]) + com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice1(this._isRep0Long[(i5 << 4) + i6]);
        }
        int GetPrice1 = com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice1(this._isRepG0[i5]);
        if (i4 == 1) {
            GetPrice = com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice0(this._isRepG1[i5]);
        } else {
            GetPrice1 += com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice1(this._isRepG1[i5]);
            GetPrice = com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice(this._isRepG2[i5], i4 - 2);
        }
        return GetPrice + GetPrice1;
    }

    int GetRepLen1Price(int i4, int i5) {
        return com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice0(this._isRepG0[i4]) + com.badlogic.gdx.utils.compression.rangecoder.Encoder.GetPrice0(this._isRep0Long[(i4 << 4) + i5]);
    }

    int GetRepPrice(int i4, int i5, int i6, int i7) {
        return this._repMatchLenEncoder.GetPrice(i5 - 2, i7) + GetPureRepPrice(i4, i6, i7);
    }

    void Init() {
        BaseInit();
        this._rangeEncoder.Init();
        com.badlogic.gdx.utils.compression.rangecoder.Encoder.InitBitModels(this._isMatch);
        com.badlogic.gdx.utils.compression.rangecoder.Encoder.InitBitModels(this._isRep0Long);
        com.badlogic.gdx.utils.compression.rangecoder.Encoder.InitBitModels(this._isRep);
        com.badlogic.gdx.utils.compression.rangecoder.Encoder.InitBitModels(this._isRepG0);
        com.badlogic.gdx.utils.compression.rangecoder.Encoder.InitBitModels(this._isRepG1);
        com.badlogic.gdx.utils.compression.rangecoder.Encoder.InitBitModels(this._isRepG2);
        com.badlogic.gdx.utils.compression.rangecoder.Encoder.InitBitModels(this._posEncoders);
        this._literalEncoder.Init();
        for (int i4 = 0; i4 < 4; i4++) {
            this._posSlotEncoder[i4].Init();
        }
        this._lenEncoder.Init(1 << this._posStateBits);
        this._repMatchLenEncoder.Init(1 << this._posStateBits);
        this._posAlignEncoder.Init();
        this._longestMatchWasFound = false;
        this._optimumEndIndex = 0;
        this._optimumCurrentIndex = 0;
        this._additionalOffset = 0;
    }

    void MovePos(int i4) {
        if (i4 > 0) {
            this._matchFinder.Skip(i4);
            this._additionalOffset += i4;
        }
    }

    int ReadMatchDistances() {
        int i4;
        int GetMatches = this._matchFinder.GetMatches(this._matchDistances);
        this._numDistancePairs = GetMatches;
        if (GetMatches > 0) {
            int[] iArr = this._matchDistances;
            i4 = iArr[GetMatches - 2];
            if (i4 == this._numFastBytes) {
                i4 += this._matchFinder.GetMatchLen(i4 - 1, iArr[GetMatches - 1], 273 - i4);
            }
        } else {
            i4 = 0;
        }
        this._additionalOffset++;
        return i4;
    }

    void ReleaseMFStream() {
        BinTree binTree = this._matchFinder;
        if (binTree == null || !this._needReleaseMFStream) {
            return;
        }
        binTree.ReleaseStream();
        this._needReleaseMFStream = false;
    }

    void ReleaseOutStream() {
        this._rangeEncoder.ReleaseStream();
    }

    void ReleaseStreams() {
        ReleaseMFStream();
        ReleaseOutStream();
    }

    public boolean SetAlgorithm(int i4) {
        return true;
    }

    public boolean SetDictionarySize(int i4) {
        int i5 = 0;
        if (i4 < 1 || i4 > 536870912) {
            return false;
        }
        this._dictionarySize = i4;
        while (i4 > (1 << i5)) {
            i5++;
        }
        this._distTableSize = i5 * 2;
        return true;
    }

    public void SetEndMarkerMode(boolean z4) {
        this._writeEndMark = z4;
    }

    public boolean SetLcLpPb(int i4, int i5, int i6) {
        if (i5 < 0 || i5 > 4 || i4 < 0 || i4 > 8 || i6 < 0 || i6 > 4) {
            return false;
        }
        this._numLiteralPosStateBits = i5;
        this._numLiteralContextBits = i4;
        this._posStateBits = i6;
        this._posStateMask = (1 << i6) - 1;
        return true;
    }

    public boolean SetMatchFinder(int i4) {
        if (i4 < 0 || i4 > 2) {
            return false;
        }
        int i5 = this._matchFinderType;
        this._matchFinderType = i4;
        if (this._matchFinder == null || i5 == i4) {
            return true;
        }
        this._dictionarySizePrev = -1;
        this._matchFinder = null;
        return true;
    }

    public boolean SetNumFastBytes(int i4) {
        if (i4 < 5 || i4 > 273) {
            return false;
        }
        this._numFastBytes = i4;
        return true;
    }

    void SetOutStream(OutputStream outputStream) {
        this._rangeEncoder.SetStream(outputStream);
    }

    void SetStreams(InputStream inputStream, OutputStream outputStream, long j2, long j4) {
        this._inStream = inputStream;
        this._finished = false;
        Create();
        SetOutStream(outputStream);
        Init();
        FillDistancesPrices();
        FillAlignPrices();
        this._lenEncoder.SetTableSize(this._numFastBytes - 1);
        this._lenEncoder.UpdateTables(1 << this._posStateBits);
        this._repMatchLenEncoder.SetTableSize(this._numFastBytes - 1);
        this._repMatchLenEncoder.UpdateTables(1 << this._posStateBits);
        this.nowPos64 = 0L;
    }

    void SetWriteEndMarkerMode(boolean z4) {
        this._writeEndMark = z4;
    }

    public void WriteCoderProperties(OutputStream outputStream) {
        this.properties[0] = (byte) ((((this._posStateBits * 5) + this._numLiteralPosStateBits) * 9) + this._numLiteralContextBits);
        int i4 = 0;
        while (i4 < 4) {
            int i5 = i4 + 1;
            this.properties[i5] = (byte) (this._dictionarySize >> (i4 * 8));
            i4 = i5;
        }
        outputStream.write(this.properties, 0, 5);
    }

    void WriteEndMarker(int i4) {
        if (this._writeEndMark) {
            this._rangeEncoder.Encode(this._isMatch, (this._state << 4) + i4, 1);
            this._rangeEncoder.Encode(this._isRep, this._state, 0);
            this._state = Base.StateUpdateMatch(this._state);
            this._lenEncoder.Encode(this._rangeEncoder, 0, i4);
            this._posSlotEncoder[Base.GetLenToPosState(2)].Encode(this._rangeEncoder, 63);
            this._rangeEncoder.EncodeDirectBits(67108863, 26);
            this._posAlignEncoder.ReverseEncode(this._rangeEncoder, 15);
        }
    }
}
