package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class c extends MessageNano {

    /* renamed from: f, reason: collision with root package name */
    public static volatile c[] f9568f;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public String f9569b;

    /* renamed from: c, reason: collision with root package name */
    public String f9570c;

    /* renamed from: d, reason: collision with root package name */
    public long f9571d;

    /* renamed from: e, reason: collision with root package name */
    public long f9572e;

    public c() {
        a();
    }

    public static c a(byte[] bArr) {
        return (c) MessageNano.mergeFrom(new c(), bArr);
    }

    public static c b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new c().mergeFrom(codedInputByteBufferNano);
    }

    public static c[] b() {
        if (f9568f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9568f == null) {
                        f9568f = new c[0];
                    }
                } finally {
                }
            }
        }
        return f9568f;
    }

    public final c a() {
        this.a = 1;
        this.f9569b = "";
        this.f9570c = "";
        this.f9571d = 0L;
        this.f9572e = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                    this.a = readInt32;
                }
            } else if (readTag == 18) {
                this.f9569b = codedInputByteBufferNano.readString();
            } else if (readTag == 26) {
                this.f9570c = codedInputByteBufferNano.readString();
            } else if (readTag == 32) {
                this.f9571d = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 40) {
                this.f9572e = codedInputByteBufferNano.readUInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeUInt64Size(5, this.f9572e) + CodedOutputByteBufferNano.computeUInt64Size(4, this.f9571d) + CodedOutputByteBufferNano.computeStringSize(3, this.f9570c) + CodedOutputByteBufferNano.computeStringSize(2, this.f9569b) + CodedOutputByteBufferNano.computeInt32Size(1, this.a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeInt32(1, this.a);
        codedOutputByteBufferNano.writeString(2, this.f9569b);
        codedOutputByteBufferNano.writeString(3, this.f9570c);
        codedOutputByteBufferNano.writeUInt64(4, this.f9571d);
        codedOutputByteBufferNano.writeUInt64(5, this.f9572e);
        super.writeTo(codedOutputByteBufferNano);
    }
}
