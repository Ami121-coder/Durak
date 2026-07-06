package com.badlogic.gdx.utils.compression.lz;

import java.io.OutputStream;

/* loaded from: classes.dex */
public class OutWindow {
    byte[] _buffer;
    int _pos;
    OutputStream _stream;
    int _streamPos;
    int _windowSize = 0;

    public void CopyBlock(int i4, int i5) {
        int i6 = (this._pos - i4) - 1;
        if (i6 < 0) {
            i6 += this._windowSize;
        }
        while (i5 != 0) {
            int i7 = this._windowSize;
            if (i6 >= i7) {
                i6 = 0;
            }
            byte[] bArr = this._buffer;
            int i8 = this._pos;
            int i9 = i8 + 1;
            this._pos = i9;
            int i10 = i6 + 1;
            bArr[i8] = bArr[i6];
            if (i9 >= i7) {
                Flush();
            }
            i5--;
            i6 = i10;
        }
    }

    public void Create(int i4) {
        if (this._buffer == null || this._windowSize != i4) {
            this._buffer = new byte[i4];
        }
        this._windowSize = i4;
        this._pos = 0;
        this._streamPos = 0;
    }

    public void Flush() {
        int i4 = this._pos;
        int i5 = this._streamPos;
        int i6 = i4 - i5;
        if (i6 == 0) {
            return;
        }
        this._stream.write(this._buffer, i5, i6);
        if (this._pos >= this._windowSize) {
            this._pos = 0;
        }
        this._streamPos = this._pos;
    }

    public byte GetByte(int i4) {
        int i5 = (this._pos - i4) - 1;
        if (i5 < 0) {
            i5 += this._windowSize;
        }
        return this._buffer[i5];
    }

    public void Init(boolean z4) {
        if (z4) {
            return;
        }
        this._streamPos = 0;
        this._pos = 0;
    }

    public void PutByte(byte b2) {
        byte[] bArr = this._buffer;
        int i4 = this._pos;
        int i5 = i4 + 1;
        this._pos = i5;
        bArr[i4] = b2;
        if (i5 >= this._windowSize) {
            Flush();
        }
    }

    public void ReleaseStream() {
        Flush();
        this._stream = null;
    }

    public void SetStream(OutputStream outputStream) {
        ReleaseStream();
        this._stream = outputStream;
    }
}
