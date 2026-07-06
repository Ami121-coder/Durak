package com.badlogic.gdx.utils.compression.lz;

import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;

/* loaded from: classes.dex */
public class BinTree extends InWindow {
    private static final int[] CrcTable = new int[256];
    static final int kBT2HashSize = 65536;
    static final int kEmptyHashValue = 0;
    static final int kHash2Size = 1024;
    static final int kHash3Offset = 1024;
    static final int kHash3Size = 65536;
    static final int kMaxValForNormalize = 1073741823;
    static final int kStartMaxLen = 1;
    int _cyclicBufferPos;
    int[] _hash;
    int _hashMask;
    int _matchMaxLen;
    int[] _son;
    int _cyclicBufferSize = 0;
    int _cutValue = 255;
    int _hashSizeSum = 0;
    boolean HASH_ARRAY = true;
    int kNumHashDirectBytes = 0;
    int kMinMatchCheck = 4;
    int kFixHashSize = 66560;

    static {
        for (int i4 = 0; i4 < 256; i4++) {
            int i5 = i4;
            for (int i6 = 0; i6 < 8; i6++) {
                i5 = (i5 & 1) != 0 ? (i5 >>> 1) ^ (-306674912) : i5 >>> 1;
            }
            CrcTable[i4] = i5;
        }
    }

    public boolean Create(int i4, int i5, int i6, int i7) {
        int i8;
        if (i4 > 1073741567) {
            return false;
        }
        this._cutValue = (i6 >> 1) + 16;
        int i9 = i5 + i4;
        super.Create(i9, i7 + i6, (((i9 + i6) + i7) / 2) + 256);
        this._matchMaxLen = i6;
        int i10 = i4 + 1;
        if (this._cyclicBufferSize != i10) {
            this._cyclicBufferSize = i10;
            this._son = new int[i10 * 2];
        }
        if (this.HASH_ARRAY) {
            int i11 = i4 - 1;
            int i12 = i11 | (i11 >> 1);
            int i13 = i12 | (i12 >> 2);
            int i14 = i13 | (i13 >> 4);
            int i15 = ((i14 | (i14 >> 8)) >> 1) | MeshBuilder.MAX_INDEX;
            if (i15 > 16777216) {
                i15 >>= 1;
            }
            this._hashMask = i15;
            i8 = i15 + 1 + this.kFixHashSize;
        } else {
            i8 = MeshBuilder.MAX_VERTICES;
        }
        if (i8 != this._hashSizeSum) {
            this._hashSizeSum = i8;
            this._hash = new int[i8];
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int GetMatches(int[] r22) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.compression.lz.BinTree.GetMatches(int[]):int");
    }

    @Override // com.badlogic.gdx.utils.compression.lz.InWindow
    public void Init() {
        super.Init();
        for (int i4 = 0; i4 < this._hashSizeSum; i4++) {
            this._hash[i4] = 0;
        }
        this._cyclicBufferPos = 0;
        ReduceOffsets(-1);
    }

    @Override // com.badlogic.gdx.utils.compression.lz.InWindow
    public void MovePos() {
        int i4 = this._cyclicBufferPos + 1;
        this._cyclicBufferPos = i4;
        if (i4 >= this._cyclicBufferSize) {
            this._cyclicBufferPos = 0;
        }
        super.MovePos();
        if (this._pos == kMaxValForNormalize) {
            Normalize();
        }
    }

    void Normalize() {
        int i4 = this._pos;
        int i5 = this._cyclicBufferSize;
        int i6 = i4 - i5;
        NormalizeLinks(this._son, i5 * 2, i6);
        NormalizeLinks(this._hash, this._hashSizeSum, i6);
        ReduceOffsets(i6);
    }

    void NormalizeLinks(int[] iArr, int i4, int i5) {
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = iArr[i6];
            iArr[i6] = i7 <= i5 ? 0 : i7 - i5;
        }
    }

    public void SetCutValue(int i4) {
        this._cutValue = i4;
    }

    public void SetType(int i4) {
        boolean z4 = i4 > 2;
        this.HASH_ARRAY = z4;
        if (z4) {
            this.kNumHashDirectBytes = 0;
            this.kMinMatchCheck = 4;
            this.kFixHashSize = 66560;
        } else {
            this.kNumHashDirectBytes = 2;
            this.kMinMatchCheck = 3;
            this.kFixHashSize = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b1, code lost:
    
        if (r15[r13 + r14] == r15[r6 + r14]) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b3, code lost:
    
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b5, code lost:
    
        if (r14 == r3) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
    
        r5 = r17._bufferBase;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c1, code lost:
    
        if (r5[r13 + r14] == r5[r6 + r14]) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c3, code lost:
    
        if (r14 != r3) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c5, code lost:
    
        r3 = r17._son;
        r3[r2] = r3[r10];
        r3[r7] = r3[r10 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d2, code lost:
    
        r5 = r17._bufferBase;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00df, code lost:
    
        if ((r5[r13 + r14] & 255) >= (r5[r6 + r14] & 255)) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e1, code lost:
    
        r5 = r17._son;
        r5[r2] = r11;
        r10 = r10 + 1;
        r11 = r5[r10];
        r2 = r10;
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f6, code lost:
    
        r10 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ed, code lost:
    
        r5 = r17._son;
        r5[r7] = r11;
        r11 = r5[r10];
        r7 = r10;
        r8 = r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Skip(int r18) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.compression.lz.BinTree.Skip(int):void");
    }
}
