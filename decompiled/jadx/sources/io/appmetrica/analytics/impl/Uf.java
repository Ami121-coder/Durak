package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class Uf extends MessageNano {

    /* renamed from: e, reason: collision with root package name */
    public static final int f10666e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static final int f10667f = 1;

    /* renamed from: g, reason: collision with root package name */
    public static final int f10668g = 2;

    /* renamed from: h, reason: collision with root package name */
    public static volatile Uf[] f10669h;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public long f10670b;

    /* renamed from: c, reason: collision with root package name */
    public long f10671c;

    /* renamed from: d, reason: collision with root package name */
    public int f10672d;

    public Uf() {
        a();
    }

    public static Uf a(byte[] bArr) {
        return (Uf) MessageNano.mergeFrom(new Uf(), bArr);
    }

    public static Uf b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Uf().mergeFrom(codedInputByteBufferNano);
    }

    public static Uf[] b() {
        if (f10669h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10669h == null) {
                        f10669h = new Uf[0];
                    }
                } finally {
                }
            }
        }
        return f10669h;
    }

    public final Uf a() {
        this.a = WireFormatNano.EMPTY_BYTES;
        this.f10670b = 0L;
        this.f10671c = 0L;
        this.f10672d = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Uf mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 16) {
                this.f10670b = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 24) {
                this.f10671c = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 32) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                    this.f10672d = readInt32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeBytesSize = CodedOutputByteBufferNano.computeBytesSize(1, this.a) + super.computeSerializedSize();
        long j2 = this.f10670b;
        if (j2 != 0) {
            computeBytesSize += CodedOutputByteBufferNano.computeUInt64Size(2, j2);
        }
        long j4 = this.f10671c;
        if (j4 != 0) {
            computeBytesSize += CodedOutputByteBufferNano.computeUInt64Size(3, j4);
        }
        int i4 = this.f10672d;
        return i4 != 0 ? computeBytesSize + CodedOutputByteBufferNano.computeInt32Size(4, i4) : computeBytesSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeBytes(1, this.a);
        long j2 = this.f10670b;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j2);
        }
        long j4 = this.f10671c;
        if (j4 != 0) {
            codedOutputByteBufferNano.writeUInt64(3, j4);
        }
        int i4 = this.f10672d;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
