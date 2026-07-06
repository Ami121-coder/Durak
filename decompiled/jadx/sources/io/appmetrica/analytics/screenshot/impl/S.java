package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class S extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile S[] f12451c;
    public boolean a;

    /* renamed from: b, reason: collision with root package name */
    public Q f12452b;

    public S() {
        a();
    }

    public static S a(byte[] bArr) {
        return (S) MessageNano.mergeFrom(new S(), bArr);
    }

    public static S b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new S().mergeFrom(codedInputByteBufferNano);
    }

    public static S[] b() {
        if (f12451c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12451c == null) {
                        f12451c = new S[0];
                    }
                } finally {
                }
            }
        }
        return f12451c;
    }

    public final S a() {
        this.a = true;
        this.f12452b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final S mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readBool();
            } else if (readTag == 18) {
                if (this.f12452b == null) {
                    this.f12452b = new Q();
                }
                codedInputByteBufferNano.readMessage(this.f12452b);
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
        Q q4 = this.f12452b;
        return q4 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, q4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        boolean z4 = this.a;
        if (!z4) {
            codedOutputByteBufferNano.writeBool(1, z4);
        }
        Q q4 = this.f12452b;
        if (q4 != null) {
            codedOutputByteBufferNano.writeMessage(2, q4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
