package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class W1 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static final int f10737c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f10738d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f10739e = 2;

    /* renamed from: f, reason: collision with root package name */
    public static final int f10740f = 3;

    /* renamed from: g, reason: collision with root package name */
    public static final int f10741g = 4;

    /* renamed from: h, reason: collision with root package name */
    public static final int f10742h = 5;

    /* renamed from: i, reason: collision with root package name */
    public static final int f10743i = 6;

    /* renamed from: j, reason: collision with root package name */
    public static final int f10744j = -1;

    /* renamed from: k, reason: collision with root package name */
    public static final int f10745k = 0;

    /* renamed from: l, reason: collision with root package name */
    public static final int f10746l = 1;

    /* renamed from: m, reason: collision with root package name */
    public static volatile W1[] f10747m;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public int f10748b;

    public W1() {
        a();
    }

    public static W1 a(byte[] bArr) {
        return (W1) MessageNano.mergeFrom(new W1(), bArr);
    }

    public static W1 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new W1().mergeFrom(codedInputByteBufferNano);
    }

    public static W1[] b() {
        if (f10747m == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10747m == null) {
                        f10747m = new W1[0];
                    }
                } finally {
                }
            }
        }
        return f10747m;
    }

    public final W1 a() {
        this.a = 0;
        this.f10748b = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final W1 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 16) {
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
            } else if (readTag == 24) {
                int readInt322 = codedInputByteBufferNano.readInt32();
                if (readInt322 == -1 || readInt322 == 0 || readInt322 == 1) {
                    this.f10748b = readInt322;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeInt32Size(3, this.f10748b) + CodedOutputByteBufferNano.computeInt32Size(2, this.a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeInt32(2, this.a);
        codedOutputByteBufferNano.writeInt32(3, this.f10748b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
