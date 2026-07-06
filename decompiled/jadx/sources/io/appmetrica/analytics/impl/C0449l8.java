package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.l8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0449l8 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0449l8[] f11601c;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f11602b;

    public C0449l8() {
        a();
    }

    public static C0449l8 a(byte[] bArr) {
        return (C0449l8) MessageNano.mergeFrom(new C0449l8(), bArr);
    }

    public static C0449l8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0449l8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0449l8[] b() {
        if (f11601c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11601c == null) {
                        f11601c = new C0449l8[0];
                    }
                } finally {
                }
            }
        }
        return f11601c;
    }

    public final C0449l8 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f11602b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0449l8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 18) {
                this.f11602b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        return !Arrays.equals(this.f11602b, bArr2) ? computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f11602b) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        if (!Arrays.equals(this.f11602b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f11602b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
