package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class Ii extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static final int f10191c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f10192d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f10193e = 2;

    /* renamed from: f, reason: collision with root package name */
    public static final int f10194f = 3;

    /* renamed from: g, reason: collision with root package name */
    public static final int f10195g = 4;

    /* renamed from: h, reason: collision with root package name */
    public static volatile Ii[] f10196h;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public int f10197b;

    public Ii() {
        a();
    }

    public static Ii a(byte[] bArr) {
        return (Ii) MessageNano.mergeFrom(new Ii(), bArr);
    }

    public static Ii b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Ii().mergeFrom(codedInputByteBufferNano);
    }

    public static Ii[] b() {
        if (f10196h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10196h == null) {
                        f10196h = new Ii[0];
                    }
                } finally {
                }
            }
        }
        return f10196h;
    }

    public final Ii a() {
        this.a = 0;
        this.f10197b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ii mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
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
                    this.f10197b = readInt32;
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
        int i5 = this.f10197b;
        return i5 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i5) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i4);
        }
        int i5 = this.f10197b;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i5);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
