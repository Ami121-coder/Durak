package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class P extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile P[] f12446c;
    public boolean a;

    /* renamed from: b, reason: collision with root package name */
    public long f12447b;

    public P() {
        a();
    }

    public static P a(byte[] bArr) {
        return (P) MessageNano.mergeFrom(new P(), bArr);
    }

    public static P b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new P().mergeFrom(codedInputByteBufferNano);
    }

    public static P[] b() {
        if (f12446c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12446c == null) {
                        f12446c = new P[0];
                    }
                } finally {
                }
            }
        }
        return f12446c;
    }

    public final P a() {
        this.a = true;
        this.f12447b = 1L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final P mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readBool();
            } else if (readTag == 16) {
                this.f12447b = codedInputByteBufferNano.readInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        boolean z4 = this.a;
        if (!z4) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z4);
        }
        long j2 = this.f12447b;
        return j2 != 1 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(2, j2) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        boolean z4 = this.a;
        if (!z4) {
            codedOutputByteBufferNano.writeBool(1, z4);
        }
        long j2 = this.f12447b;
        if (j2 != 1) {
            codedOutputByteBufferNano.writeInt64(2, j2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
