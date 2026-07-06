package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class Ji extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static volatile Ji[] f10259d;
    public boolean a;

    /* renamed from: b, reason: collision with root package name */
    public Ii f10260b;

    /* renamed from: c, reason: collision with root package name */
    public Hi f10261c;

    public Ji() {
        a();
    }

    public static Ji a(byte[] bArr) {
        return (Ji) MessageNano.mergeFrom(new Ji(), bArr);
    }

    public static Ji b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Ji().mergeFrom(codedInputByteBufferNano);
    }

    public static Ji[] b() {
        if (f10259d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10259d == null) {
                        f10259d = new Ji[0];
                    }
                } finally {
                }
            }
        }
        return f10259d;
    }

    public final Ji a() {
        this.a = false;
        this.f10260b = null;
        this.f10261c = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ji mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readBool();
            } else if (readTag == 18) {
                if (this.f10260b == null) {
                    this.f10260b = new Ii();
                }
                codedInputByteBufferNano.readMessage(this.f10260b);
            } else if (readTag == 26) {
                if (this.f10261c == null) {
                    this.f10261c = new Hi();
                }
                codedInputByteBufferNano.readMessage(this.f10261c);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        boolean z4 = this.a;
        if (z4) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z4);
        }
        Ii ii = this.f10260b;
        if (ii != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, ii);
        }
        Hi hi = this.f10261c;
        return hi != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, hi) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        boolean z4 = this.a;
        if (z4) {
            codedOutputByteBufferNano.writeBool(1, z4);
        }
        Ii ii = this.f10260b;
        if (ii != null) {
            codedOutputByteBufferNano.writeMessage(2, ii);
        }
        Hi hi = this.f10261c;
        if (hi != null) {
            codedOutputByteBufferNano.writeMessage(3, hi);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
