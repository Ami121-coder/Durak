package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.um, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0687um extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0687um[] f12041b;
    public long a;

    public C0687um() {
        a();
    }

    public static C0687um a(byte[] bArr) {
        return (C0687um) MessageNano.mergeFrom(new C0687um(), bArr);
    }

    public static C0687um b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0687um().mergeFrom(codedInputByteBufferNano);
    }

    public static C0687um[] b() {
        if (f12041b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12041b == null) {
                        f12041b = new C0687um[0];
                    }
                } finally {
                }
            }
        }
        return f12041b;
    }

    public final C0687um a() {
        this.a = 18000000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0687um mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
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
        return CodedOutputByteBufferNano.computeInt64Size(1, this.a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeInt64(1, this.a);
        super.writeTo(codedOutputByteBufferNano);
    }
}
