package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.p7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0548p7 extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static volatile C0548p7[] f11826d;
    public long a;

    /* renamed from: b, reason: collision with root package name */
    public long f11827b;

    /* renamed from: c, reason: collision with root package name */
    public int f11828c;

    public C0548p7() {
        a();
    }

    public static C0548p7 a(byte[] bArr) {
        return (C0548p7) MessageNano.mergeFrom(new C0548p7(), bArr);
    }

    public static C0548p7 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0548p7().mergeFrom(codedInputByteBufferNano);
    }

    public static C0548p7[] b() {
        if (f11826d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11826d == null) {
                        f11826d = new C0548p7[0];
                    }
                } finally {
                }
            }
        }
        return f11826d;
    }

    public final C0548p7 a() {
        this.a = -1L;
        this.f11827b = -1L;
        this.f11828c = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0548p7 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readInt64();
            } else if (readTag == 16) {
                this.f11827b = codedInputByteBufferNano.readInt64();
            } else if (readTag == 24) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == -1 || readInt32 == 0 || readInt32 == 1) {
                    this.f11828c = readInt32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        long j2 = this.a;
        if (j2 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j2);
        }
        long j4 = this.f11827b;
        if (j4 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(2, j4);
        }
        int i4 = this.f11828c;
        return i4 != -1 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(3, i4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        long j2 = this.a;
        if (j2 != -1) {
            codedOutputByteBufferNano.writeInt64(1, j2);
        }
        long j4 = this.f11827b;
        if (j4 != -1) {
            codedOutputByteBufferNano.writeInt64(2, j4);
        }
        int i4 = this.f11828c;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeInt32(3, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
