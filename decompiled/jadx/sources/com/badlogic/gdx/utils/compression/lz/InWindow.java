package com.badlogic.gdx.utils.compression.lz;

import java.io.InputStream;

/* loaded from: classes.dex */
public class InWindow {
    public int _blockSize;
    public byte[] _bufferBase;
    public int _bufferOffset;
    int _keepSizeAfter;
    int _keepSizeBefore;
    int _pointerToLastSafePosition;
    public int _pos;
    int _posLimit;
    InputStream _stream;
    boolean _streamEndWasReached;
    public int _streamPos;

    public void Create(int i4, int i5, int i6) {
        this._keepSizeBefore = i4;
        this._keepSizeAfter = i5;
        int i7 = i4 + i5 + i6;
        if (this._bufferBase == null || this._blockSize != i7) {
            Free();
            this._blockSize = i7;
            this._bufferBase = new byte[i7];
        }
        this._pointerToLastSafePosition = this._blockSize - i5;
    }

    void Free() {
        this._bufferBase = null;
    }

    public byte GetIndexByte(int i4) {
        return this._bufferBase[this._bufferOffset + this._pos + i4];
    }

    public int GetMatchLen(int i4, int i5, int i6) {
        if (this._streamEndWasReached) {
            int i7 = this._pos;
            int i8 = i7 + i4 + i6;
            int i9 = this._streamPos;
            if (i8 > i9) {
                i6 = i9 - (i7 + i4);
            }
        }
        int i10 = i5 + 1;
        int i11 = this._bufferOffset + this._pos + i4;
        int i12 = 0;
        while (i12 < i6) {
            byte[] bArr = this._bufferBase;
            int i13 = i11 + i12;
            if (bArr[i13] != bArr[i13 - i10]) {
                break;
            }
            i12++;
        }
        return i12;
    }

    public int GetNumAvailableBytes() {
        return this._streamPos - this._pos;
    }

    public void Init() {
        this._bufferOffset = 0;
        this._pos = 0;
        this._streamPos = 0;
        this._streamEndWasReached = false;
        ReadBlock();
    }

    public void MoveBlock() {
        int i4 = this._bufferOffset;
        int i5 = (this._pos + i4) - this._keepSizeBefore;
        if (i5 > 0) {
            i5--;
        }
        int i6 = (i4 + this._streamPos) - i5;
        for (int i7 = 0; i7 < i6; i7++) {
            byte[] bArr = this._bufferBase;
            bArr[i7] = bArr[i5 + i7];
        }
        this._bufferOffset -= i5;
    }

    public void MovePos() {
        int i4 = this._pos + 1;
        this._pos = i4;
        if (i4 > this._posLimit) {
            if (this._bufferOffset + i4 > this._pointerToLastSafePosition) {
                MoveBlock();
            }
            ReadBlock();
        }
    }

    public void ReadBlock() {
        if (this._streamEndWasReached) {
            return;
        }
        while (true) {
            int i4 = this._bufferOffset;
            int i5 = (0 - i4) + this._blockSize;
            int i6 = this._streamPos;
            int i7 = i5 - i6;
            if (i7 == 0) {
                return;
            }
            int read = this._stream.read(this._bufferBase, i4 + i6, i7);
            if (read == -1) {
                int i8 = this._streamPos;
                this._posLimit = i8;
                int i9 = this._bufferOffset;
                int i10 = i8 + i9;
                int i11 = this._pointerToLastSafePosition;
                if (i10 > i11) {
                    this._posLimit = i11 - i9;
                }
                this._streamEndWasReached = true;
                return;
            }
            int i12 = this._streamPos + read;
            this._streamPos = i12;
            int i13 = this._pos;
            int i14 = this._keepSizeAfter;
            if (i12 >= i13 + i14) {
                this._posLimit = i12 - i14;
            }
        }
    }

    public void ReduceOffsets(int i4) {
        this._bufferOffset += i4;
        this._posLimit -= i4;
        this._pos -= i4;
        this._streamPos -= i4;
    }

    public void ReleaseStream() {
        this._stream = null;
    }

    public void SetStream(InputStream inputStream) {
        this._stream = inputStream;
    }
}
