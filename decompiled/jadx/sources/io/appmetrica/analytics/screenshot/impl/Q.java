package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class Q extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static volatile Q[] f12448d;
    public N a;

    /* renamed from: b, reason: collision with root package name */
    public P f12449b;

    /* renamed from: c, reason: collision with root package name */
    public O f12450c;

    public Q() {
        a();
    }

    public static Q a(byte[] bArr) {
        return (Q) MessageNano.mergeFrom(new Q(), bArr);
    }

    public static Q b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Q().mergeFrom(codedInputByteBufferNano);
    }

    public static Q[] b() {
        if (f12448d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12448d == null) {
                        f12448d = new Q[0];
                    }
                } finally {
                }
            }
        }
        return f12448d;
    }

    public final Q a() {
        this.a = null;
        this.f12449b = null;
        this.f12450c = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Q mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new N();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (readTag == 18) {
                if (this.f12449b == null) {
                    this.f12449b = new P();
                }
                codedInputByteBufferNano.readMessage(this.f12449b);
            } else if (readTag == 26) {
                if (this.f12450c == null) {
                    this.f12450c = new O();
                }
                codedInputByteBufferNano.readMessage(this.f12450c);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        N n4 = this.a;
        if (n4 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, n4);
        }
        P p4 = this.f12449b;
        if (p4 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, p4);
        }
        O o2 = this.f12450c;
        return o2 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, o2) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        N n4 = this.a;
        if (n4 != null) {
            codedOutputByteBufferNano.writeMessage(1, n4);
        }
        P p4 = this.f12449b;
        if (p4 != null) {
            codedOutputByteBufferNano.writeMessage(2, p4);
        }
        O o2 = this.f12450c;
        if (o2 != null) {
            codedOutputByteBufferNano.writeMessage(3, o2);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
