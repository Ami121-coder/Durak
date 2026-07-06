package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.tm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0662tm extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0662tm[] f12012b;
    public int a;

    public C0662tm() {
        a();
    }

    public static C0662tm a(byte[] bArr) {
        return (C0662tm) MessageNano.mergeFrom(new C0662tm(), bArr);
    }

    public static C0662tm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0662tm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0662tm[] b() {
        if (f12012b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12012b == null) {
                        f12012b = new C0662tm[0];
                    }
                } finally {
                }
            }
        }
        return f12012b;
    }

    public final C0662tm a() {
        this.a = 86400;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0662tm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readUInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i4 = this.a;
        return i4 != 86400 ? computeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(1, i4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 86400) {
            codedOutputByteBufferNano.writeUInt32(1, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
