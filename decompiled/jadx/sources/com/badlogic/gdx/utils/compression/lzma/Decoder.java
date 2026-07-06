package com.badlogic.gdx.utils.compression.lzma;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.utils.compression.lz.OutWindow;
import com.badlogic.gdx.utils.compression.rangecoder.BitTreeDecoder;

/* loaded from: classes.dex */
public class Decoder {
    int m_PosStateMask;
    OutWindow m_OutWindow = new OutWindow();
    com.badlogic.gdx.utils.compression.rangecoder.Decoder m_RangeDecoder = new com.badlogic.gdx.utils.compression.rangecoder.Decoder();
    short[] m_IsMatchDecoders = new short[Input.Keys.F22];
    short[] m_IsRepDecoders = new short[12];
    short[] m_IsRepG0Decoders = new short[12];
    short[] m_IsRepG1Decoders = new short[12];
    short[] m_IsRepG2Decoders = new short[12];
    short[] m_IsRep0LongDecoders = new short[Input.Keys.F22];
    BitTreeDecoder[] m_PosSlotDecoder = new BitTreeDecoder[4];
    short[] m_PosDecoders = new short[114];
    BitTreeDecoder m_PosAlignDecoder = new BitTreeDecoder(4);
    LenDecoder m_LenDecoder = new LenDecoder();
    LenDecoder m_RepLenDecoder = new LenDecoder();
    LiteralDecoder m_LiteralDecoder = new LiteralDecoder();
    int m_DictionarySize = -1;
    int m_DictionarySizeCheck = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LenDecoder {
        short[] m_Choice = new short[2];
        BitTreeDecoder[] m_LowCoder = new BitTreeDecoder[16];
        BitTreeDecoder[] m_MidCoder = new BitTreeDecoder[16];
        BitTreeDecoder m_HighCoder = new BitTreeDecoder(8);
        int m_NumPosStates = 0;

        LenDecoder() {
        }

        public void Create(int i4) {
            while (true) {
                int i5 = this.m_NumPosStates;
                if (i5 >= i4) {
                    return;
                }
                this.m_LowCoder[i5] = new BitTreeDecoder(3);
                this.m_MidCoder[this.m_NumPosStates] = new BitTreeDecoder(3);
                this.m_NumPosStates++;
            }
        }

        public int Decode(com.badlogic.gdx.utils.compression.rangecoder.Decoder decoder, int i4) {
            return decoder.DecodeBit(this.m_Choice, 0) == 0 ? this.m_LowCoder[i4].Decode(decoder) : decoder.DecodeBit(this.m_Choice, 1) == 0 ? this.m_MidCoder[i4].Decode(decoder) + 8 : this.m_HighCoder.Decode(decoder) + 16;
        }

        public void Init() {
            com.badlogic.gdx.utils.compression.rangecoder.Decoder.InitBitModels(this.m_Choice);
            for (int i4 = 0; i4 < this.m_NumPosStates; i4++) {
                this.m_LowCoder[i4].Init();
                this.m_MidCoder[i4].Init();
            }
            this.m_HighCoder.Init();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LiteralDecoder {
        Decoder2[] m_Coders;
        int m_NumPosBits;
        int m_NumPrevBits;
        int m_PosMask;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class Decoder2 {
            short[] m_Decoders = new short[GL20.GL_SRC_COLOR];

            Decoder2() {
            }

            public byte DecodeNormal(com.badlogic.gdx.utils.compression.rangecoder.Decoder decoder) {
                int i4 = 1;
                do {
                    i4 = decoder.DecodeBit(this.m_Decoders, i4) | (i4 << 1);
                } while (i4 < 256);
                return (byte) i4;
            }

            public byte DecodeWithMatchByte(com.badlogic.gdx.utils.compression.rangecoder.Decoder decoder, byte b2) {
                int i4 = 1;
                while (true) {
                    int i5 = (b2 >> 7) & 1;
                    b2 = (byte) (b2 << 1);
                    int DecodeBit = decoder.DecodeBit(this.m_Decoders, ((i5 + 1) << 8) + i4);
                    i4 = (i4 << 1) | DecodeBit;
                    if (i5 != DecodeBit) {
                        while (i4 < 256) {
                            i4 = (i4 << 1) | decoder.DecodeBit(this.m_Decoders, i4);
                        }
                    } else if (i4 >= 256) {
                        break;
                    }
                }
                return (byte) i4;
            }

            public void Init() {
                com.badlogic.gdx.utils.compression.rangecoder.Decoder.InitBitModels(this.m_Decoders);
            }
        }

        LiteralDecoder() {
        }

        public void Create(int i4, int i5) {
            if (this.m_Coders != null && this.m_NumPrevBits == i5 && this.m_NumPosBits == i4) {
                return;
            }
            this.m_NumPosBits = i4;
            this.m_PosMask = (1 << i4) - 1;
            this.m_NumPrevBits = i5;
            int i6 = 1 << (i5 + i4);
            this.m_Coders = new Decoder2[i6];
            for (int i7 = 0; i7 < i6; i7++) {
                this.m_Coders[i7] = new Decoder2();
            }
        }

        Decoder2 GetDecoder(int i4, byte b2) {
            Decoder2[] decoder2Arr = this.m_Coders;
            int i5 = i4 & this.m_PosMask;
            int i6 = this.m_NumPrevBits;
            return decoder2Arr[(i5 << i6) + ((b2 & 255) >>> (8 - i6))];
        }

        public void Init() {
            int i4 = 1 << (this.m_NumPrevBits + this.m_NumPosBits);
            for (int i5 = 0; i5 < i4; i5++) {
                this.m_Coders[i5].Init();
            }
        }
    }

    public Decoder() {
        for (int i4 = 0; i4 < 4; i4++) {
            this.m_PosSlotDecoder[i4] = new BitTreeDecoder(6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0116, code lost:
    
        r17.m_OutWindow.Flush();
        r17.m_OutWindow.ReleaseStream();
        r17.m_RangeDecoder.ReleaseStream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0125, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean Code(java.io.InputStream r18, java.io.OutputStream r19, long r20) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.compression.lzma.Decoder.Code(java.io.InputStream, java.io.OutputStream, long):boolean");
    }

    void Init() {
        this.m_OutWindow.Init(false);
        com.badlogic.gdx.utils.compression.rangecoder.Decoder.InitBitModels(this.m_IsMatchDecoders);
        com.badlogic.gdx.utils.compression.rangecoder.Decoder.InitBitModels(this.m_IsRep0LongDecoders);
        com.badlogic.gdx.utils.compression.rangecoder.Decoder.InitBitModels(this.m_IsRepDecoders);
        com.badlogic.gdx.utils.compression.rangecoder.Decoder.InitBitModels(this.m_IsRepG0Decoders);
        com.badlogic.gdx.utils.compression.rangecoder.Decoder.InitBitModels(this.m_IsRepG1Decoders);
        com.badlogic.gdx.utils.compression.rangecoder.Decoder.InitBitModels(this.m_IsRepG2Decoders);
        com.badlogic.gdx.utils.compression.rangecoder.Decoder.InitBitModels(this.m_PosDecoders);
        this.m_LiteralDecoder.Init();
        for (int i4 = 0; i4 < 4; i4++) {
            this.m_PosSlotDecoder[i4].Init();
        }
        this.m_LenDecoder.Init();
        this.m_RepLenDecoder.Init();
        this.m_PosAlignDecoder.Init();
        this.m_RangeDecoder.Init();
    }

    public boolean SetDecoderProperties(byte[] bArr) {
        if (bArr.length < 5) {
            return false;
        }
        int i4 = bArr[0] & 255;
        int i5 = i4 % 9;
        int i6 = i4 / 9;
        int i7 = i6 % 5;
        int i8 = i6 / 5;
        int i9 = 0;
        int i10 = 0;
        while (i9 < 4) {
            int i11 = i9 + 1;
            i10 += (bArr[i11] & 255) << (i9 * 8);
            i9 = i11;
        }
        if (SetLcLpPb(i5, i7, i8)) {
            return SetDictionarySize(i10);
        }
        return false;
    }

    boolean SetDictionarySize(int i4) {
        if (i4 < 0) {
            return false;
        }
        if (this.m_DictionarySize != i4) {
            this.m_DictionarySize = i4;
            int max = Math.max(i4, 1);
            this.m_DictionarySizeCheck = max;
            this.m_OutWindow.Create(Math.max(max, 4096));
        }
        return true;
    }

    boolean SetLcLpPb(int i4, int i5, int i6) {
        if (i4 > 8 || i5 > 4 || i6 > 4) {
            return false;
        }
        this.m_LiteralDecoder.Create(i5, i4);
        int i7 = 1 << i6;
        this.m_LenDecoder.Create(i7);
        this.m_RepLenDecoder.Create(i7);
        this.m_PosStateMask = i7 - 1;
        return true;
    }
}
