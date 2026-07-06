package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class Kk extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile Kk[] f10295c;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f10296b;

    public Kk() {
        a();
    }

    public static Kk a(byte[] bArr) {
        return (Kk) MessageNano.mergeFrom(new Kk(), bArr);
    }

    public static Kk b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Kk().mergeFrom(codedInputByteBufferNano);
    }

    public static Kk[] b() {
        if (f10295c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10295c == null) {
                        f10295c = new Kk[0];
                    }
                } finally {
                }
            }
        }
        return f10295c;
    }

    public final Kk a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f10296b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Kk mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 18) {
                this.f10296b = codedInputByteBufferNano.readBytes();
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
        return !Arrays.equals(this.f10296b, bArr2) ? computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f10296b) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        if (!Arrays.equals(this.f10296b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f10296b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
