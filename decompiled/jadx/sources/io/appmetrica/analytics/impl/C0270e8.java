package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.e8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0270e8 extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0270e8[] f11184b;
    public C0296f8 a;

    public C0270e8() {
        a();
    }

    public static C0270e8 a(byte[] bArr) {
        return (C0270e8) MessageNano.mergeFrom(new C0270e8(), bArr);
    }

    public static C0270e8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0270e8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0270e8[] b() {
        if (f11184b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11184b == null) {
                        f11184b = new C0270e8[0];
                    }
                } finally {
                }
            }
        }
        return f11184b;
    }

    public final C0270e8 a() {
        this.a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0270e8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new C0296f8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0296f8 c0296f8 = this.a;
        return c0296f8 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, c0296f8) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0296f8 c0296f8 = this.a;
        if (c0296f8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0296f8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
