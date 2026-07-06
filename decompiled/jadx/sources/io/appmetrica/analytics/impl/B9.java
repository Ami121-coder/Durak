package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class B9 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static final int f9982c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f9983d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f9984e = 2;

    /* renamed from: f, reason: collision with root package name */
    public static final int f9985f = 3;

    /* renamed from: g, reason: collision with root package name */
    public static final int f9986g = 4;

    /* renamed from: h, reason: collision with root package name */
    public static final int f9987h = 5;

    /* renamed from: i, reason: collision with root package name */
    public static final int f9988i = 6;

    /* renamed from: j, reason: collision with root package name */
    public static volatile B9[] f9989j;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f9990b;

    public B9() {
        a();
    }

    public static B9 a(byte[] bArr) {
        return (B9) MessageNano.mergeFrom(new B9(), bArr);
    }

    public static B9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new B9().mergeFrom(codedInputByteBufferNano);
    }

    public static B9[] b() {
        if (f9989j == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9989j == null) {
                        f9989j = new B9[0];
                    }
                } finally {
                }
            }
        }
        return f9989j;
    }

    public final B9 a() {
        this.a = 0;
        this.f9990b = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final B9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                switch (readInt32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        this.a = readInt32;
                        break;
                }
            } else if (readTag == 18) {
                this.f9990b = codedInputByteBufferNano.readBytes();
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
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i4);
        }
        return !Arrays.equals(this.f9990b, WireFormatNano.EMPTY_BYTES) ? computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f9990b) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i4);
        }
        if (!Arrays.equals(this.f9990b, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(2, this.f9990b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
