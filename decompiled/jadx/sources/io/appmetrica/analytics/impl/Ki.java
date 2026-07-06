package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class Ki extends MessageNano {

    /* renamed from: f, reason: collision with root package name */
    public static final int f10287f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static final int f10288g = 1;

    /* renamed from: h, reason: collision with root package name */
    public static final int f10289h = 2;

    /* renamed from: i, reason: collision with root package name */
    public static volatile Ki[] f10290i;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public long f10291b;

    /* renamed from: c, reason: collision with root package name */
    public int f10292c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f10293d;

    /* renamed from: e, reason: collision with root package name */
    public long f10294e;

    public Ki() {
        a();
    }

    public static Ki a(byte[] bArr) {
        return (Ki) MessageNano.mergeFrom(new Ki(), bArr);
    }

    public static Ki b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Ki().mergeFrom(codedInputByteBufferNano);
    }

    public static Ki[] b() {
        if (f10290i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10290i == null) {
                        f10290i = new Ki[0];
                    }
                } finally {
                }
            }
        }
        return f10290i;
    }

    public final Ki a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f10291b = 0L;
        this.f10292c = 0;
        this.f10293d = bArr;
        this.f10294e = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ki mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 16) {
                this.f10291b = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 24) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                    this.f10292c = readInt32;
                }
            } else if (readTag == 34) {
                this.f10293d = codedInputByteBufferNano.readBytes();
            } else if (readTag == 40) {
                this.f10294e = codedInputByteBufferNano.readUInt64();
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
        long j2 = this.f10291b;
        if (j2 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(2, j2);
        }
        int i4 = this.f10292c;
        if (i4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i4);
        }
        if (!Arrays.equals(this.f10293d, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(4, this.f10293d);
        }
        long j4 = this.f10294e;
        return j4 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeUInt64Size(5, j4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        long j2 = this.f10291b;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j2);
        }
        int i4 = this.f10292c;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(3, i4);
        }
        if (!Arrays.equals(this.f10293d, bArr2)) {
            codedOutputByteBufferNano.writeBytes(4, this.f10293d);
        }
        long j4 = this.f10294e;
        if (j4 != 0) {
            codedOutputByteBufferNano.writeUInt64(5, j4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
