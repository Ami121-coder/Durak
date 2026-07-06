package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class w extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static final int f9595c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f9596d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f9597e = 2;

    /* renamed from: f, reason: collision with root package name */
    public static final int f9598f = 3;

    /* renamed from: g, reason: collision with root package name */
    public static final int f9599g = 4;

    /* renamed from: h, reason: collision with root package name */
    public static volatile w[] f9600h;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public int f9601b;

    public w() {
        a();
    }

    public static w a(byte[] bArr) {
        return (w) MessageNano.mergeFrom(new w(), bArr);
    }

    public static w b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new w().mergeFrom(codedInputByteBufferNano);
    }

    public static w[] b() {
        if (f9600h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9600h == null) {
                        f9600h = new w[0];
                    }
                } finally {
                }
            }
        }
        return f9600h;
    }

    public final w a() {
        this.a = 0;
        this.f9601b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final w mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readUInt32();
            } else if (readTag == 16) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3 || readInt32 == 4) {
                    this.f9601b = readInt32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i4 = this.a;
        if (i4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i4);
        }
        int i5 = this.f9601b;
        return i5 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i5) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i4);
        }
        int i5 = this.f9601b;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i5);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
