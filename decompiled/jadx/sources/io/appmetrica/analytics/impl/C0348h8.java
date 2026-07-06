package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.h8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0348h8 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0348h8[] f11349c;
    public long a;

    /* renamed from: b, reason: collision with root package name */
    public int f11350b;

    public C0348h8() {
        a();
    }

    public static C0348h8 a(byte[] bArr) {
        return (C0348h8) MessageNano.mergeFrom(new C0348h8(), bArr);
    }

    public static C0348h8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0348h8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0348h8[] b() {
        if (f11349c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11349c == null) {
                        f11349c = new C0348h8[0];
                    }
                } finally {
                }
            }
        }
        return f11349c;
    }

    public final C0348h8 a() {
        this.a = 0L;
        this.f11350b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0348h8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readInt64();
            } else if (readTag == 16) {
                this.f11350b = codedInputByteBufferNano.readInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        long j2 = this.a;
        if (j2 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j2);
        }
        int i4 = this.f11350b;
        return i4 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        long j2 = this.a;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeInt64(1, j2);
        }
        int i4 = this.f11350b;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
