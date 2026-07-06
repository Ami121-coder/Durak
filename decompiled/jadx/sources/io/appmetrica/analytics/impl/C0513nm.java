package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.nm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0513nm extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0513nm[] f11734b;
    public long a;

    public C0513nm() {
        a();
    }

    public static C0513nm a(byte[] bArr) {
        return (C0513nm) MessageNano.mergeFrom(new C0513nm(), bArr);
    }

    public static C0513nm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0513nm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0513nm[] b() {
        if (f11734b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11734b == null) {
                        f11734b = new C0513nm[0];
                    }
                } finally {
                }
            }
        }
        return f11734b;
    }

    public final C0513nm a() {
        this.a = 10000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0513nm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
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
        return j2 != 10000 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt64Size(1, j2) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        long j2 = this.a;
        if (j2 != 10000) {
            codedOutputByteBufferNano.writeInt64(1, j2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
