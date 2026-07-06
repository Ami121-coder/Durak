package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.sm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0637sm extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0637sm[] f11952c;
    public long a;

    /* renamed from: b, reason: collision with root package name */
    public long f11953b;

    public C0637sm() {
        a();
    }

    public static C0637sm a(byte[] bArr) {
        return (C0637sm) MessageNano.mergeFrom(new C0637sm(), bArr);
    }

    public static C0637sm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0637sm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0637sm[] b() {
        if (f11952c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11952c == null) {
                        f11952c = new C0637sm[0];
                    }
                } finally {
                }
            }
        }
        return f11952c;
    }

    public final C0637sm a() {
        this.a = 86400L;
        this.f11953b = 432000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0637sm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readInt64();
            } else if (readTag == 16) {
                this.f11953b = codedInputByteBufferNano.readInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeInt64Size(2, this.f11953b) + CodedOutputByteBufferNano.computeInt64Size(1, this.a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeInt64(1, this.a);
        codedOutputByteBufferNano.writeInt64(2, this.f11953b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
