package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.j8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0399j8 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0399j8[] f11493c;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public C0296f8 f11494b;

    public C0399j8() {
        a();
    }

    public static C0399j8 a(byte[] bArr) {
        return (C0399j8) MessageNano.mergeFrom(new C0399j8(), bArr);
    }

    public static C0399j8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0399j8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0399j8[] b() {
        if (f11493c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11493c == null) {
                        f11493c = new C0399j8[0];
                    }
                } finally {
                }
            }
        }
        return f11493c;
    }

    public final C0399j8 a() {
        this.a = 0;
        this.f11494b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0399j8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readUInt32();
            } else if (readTag == 18) {
                if (this.f11494b == null) {
                    this.f11494b = new C0296f8();
                }
                codedInputByteBufferNano.readMessage(this.f11494b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i4 = this.a;
        if (i4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i4);
        }
        C0296f8 c0296f8 = this.f11494b;
        return c0296f8 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c0296f8) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i4);
        }
        C0296f8 c0296f8 = this.f11494b;
        if (c0296f8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0296f8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
