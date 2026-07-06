package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class V5 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile V5[] f10681c;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public Z5 f10682b;

    public V5() {
        a();
    }

    public static V5 a(byte[] bArr) {
        return (V5) MessageNano.mergeFrom(new V5(), bArr);
    }

    public static V5 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new V5().mergeFrom(codedInputByteBufferNano);
    }

    public static V5[] b() {
        if (f10681c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10681c == null) {
                        f10681c = new V5[0];
                    }
                } finally {
                }
            }
        }
        return f10681c;
    }

    public final V5 a() {
        this.a = WireFormatNano.EMPTY_BYTES;
        this.f10682b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final V5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 18) {
                if (this.f10682b == null) {
                    this.f10682b = new Z5();
                }
                codedInputByteBufferNano.readMessage(this.f10682b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        Z5 z5 = this.f10682b;
        return z5 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, z5) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        Z5 z5 = this.f10682b;
        if (z5 != null) {
            codedOutputByteBufferNano.writeMessage(2, z5);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
