package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class y extends MessageNano {

    /* renamed from: f, reason: collision with root package name */
    public static final int f9605f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static final int f9606g = 1;

    /* renamed from: h, reason: collision with root package name */
    public static final int f9607h = 2;

    /* renamed from: i, reason: collision with root package name */
    public static volatile y[] f9608i;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public long f9609b;

    /* renamed from: c, reason: collision with root package name */
    public int f9610c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f9611d;

    /* renamed from: e, reason: collision with root package name */
    public long f9612e;

    public y() {
        a();
    }

    public static y a(byte[] bArr) {
        return (y) MessageNano.mergeFrom(new y(), bArr);
    }

    public static y b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new y().mergeFrom(codedInputByteBufferNano);
    }

    public static y[] b() {
        if (f9608i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9608i == null) {
                        f9608i = new y[0];
                    }
                } finally {
                }
            }
        }
        return f9608i;
    }

    public final y a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f9609b = 0L;
        this.f9610c = 0;
        this.f9611d = bArr;
        this.f9612e = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final y mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 16) {
                this.f9609b = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 24) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                    this.f9610c = readInt32;
                }
            } else if (readTag == 34) {
                this.f9611d = codedInputByteBufferNano.readBytes();
            } else if (readTag == 40) {
                this.f9612e = codedInputByteBufferNano.readUInt64();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        long j2 = this.f9609b;
        if (j2 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(2, j2);
        }
        int i4 = this.f9610c;
        if (i4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i4);
        }
        if (!Arrays.equals(this.f9611d, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(4, this.f9611d);
        }
        long j4 = this.f9612e;
        return j4 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeUInt64Size(5, j4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        long j2 = this.f9609b;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j2);
        }
        int i4 = this.f9610c;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(3, i4);
        }
        if (!Arrays.equals(this.f9611d, bArr2)) {
            codedOutputByteBufferNano.writeBytes(4, this.f9611d);
        }
        long j4 = this.f9612e;
        if (j4 != 0) {
            codedOutputByteBufferNano.writeUInt64(5, j4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
