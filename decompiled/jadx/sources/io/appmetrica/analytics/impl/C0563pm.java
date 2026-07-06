package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.pm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0563pm extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0563pm[] f11843b;
    public long a;

    public C0563pm() {
        a();
    }

    public static C0563pm a(byte[] bArr) {
        return (C0563pm) MessageNano.mergeFrom(new C0563pm(), bArr);
    }

    public static C0563pm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0563pm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0563pm[] b() {
        if (f11843b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11843b == null) {
                        f11843b = new C0563pm[0];
                    }
                } finally {
                }
            }
        }
        return f11843b;
    }

    public final C0563pm a() {
        this.a = 864000000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0563pm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        long j2 = this.a;
        return j2 != 864000000 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(1, j2) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        long j2 = this.a;
        if (j2 != 864000000) {
            codedOutputByteBufferNano.writeInt64(1, j2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
