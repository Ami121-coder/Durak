package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.b9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0194b9 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0194b9[] f10975c;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public long f10976b;

    public C0194b9() {
        a();
    }

    public static C0194b9 a(byte[] bArr) {
        return (C0194b9) MessageNano.mergeFrom(new C0194b9(), bArr);
    }

    public static C0194b9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0194b9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0194b9[] b() {
        if (f10975c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10975c == null) {
                        f10975c = new C0194b9[0];
                    }
                } finally {
                }
            }
        }
        return f10975c;
    }

    public final C0194b9 a() {
        this.a = "";
        this.f10976b = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0194b9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 16) {
                this.f10976b = codedInputByteBufferNano.readUInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeUInt64Size(2, this.f10976b) + CodedOutputByteBufferNano.computeStringSize(1, this.a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeString(1, this.a);
        codedOutputByteBufferNano.writeUInt64(2, this.f10976b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
