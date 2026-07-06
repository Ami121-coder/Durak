package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class X1 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile X1[] f10778c;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f10779b;

    public X1() {
        a();
    }

    public static X1 a(byte[] bArr) {
        return (X1) MessageNano.mergeFrom(new X1(), bArr);
    }

    public static X1 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new X1().mergeFrom(codedInputByteBufferNano);
    }

    public static X1[] b() {
        if (f10778c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10778c == null) {
                        f10778c = new X1[0];
                    }
                } finally {
                }
            }
        }
        return f10778c;
    }

    public final X1 a() {
        this.a = "";
        this.f10779b = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final X1 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 16) {
                this.f10779b = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeBoolSize(2, this.f10779b) + CodedOutputByteBufferNano.computeStringSize(1, this.a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeString(1, this.a);
        codedOutputByteBufferNano.writeBool(2, this.f10779b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
