package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class T5 extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static volatile T5[] f10589d;
    public S5 a;

    /* renamed from: b, reason: collision with root package name */
    public String f10590b;

    /* renamed from: c, reason: collision with root package name */
    public int f10591c;

    public T5() {
        a();
    }

    public static T5 a(byte[] bArr) {
        return (T5) MessageNano.mergeFrom(new T5(), bArr);
    }

    public static T5 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new T5().mergeFrom(codedInputByteBufferNano);
    }

    public static T5[] b() {
        if (f10589d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10589d == null) {
                        f10589d = new T5[0];
                    }
                } finally {
                }
            }
        }
        return f10589d;
    }

    public final T5 a() {
        this.a = null;
        this.f10590b = "";
        this.f10591c = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final T5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new S5();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (readTag == 18) {
                this.f10590b = codedInputByteBufferNano.readString();
            } else if (readTag == 24) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == -1 || readInt32 == 0 || readInt32 == 1) {
                    this.f10591c = readInt32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        S5 s5 = this.a;
        if (s5 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, s5);
        }
        if (!this.f10590b.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f10590b);
        }
        int i4 = this.f10591c;
        return i4 != -1 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(3, i4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        S5 s5 = this.a;
        if (s5 != null) {
            codedOutputByteBufferNano.writeMessage(1, s5);
        }
        if (!this.f10590b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f10590b);
        }
        int i4 = this.f10591c;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeInt32(3, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
