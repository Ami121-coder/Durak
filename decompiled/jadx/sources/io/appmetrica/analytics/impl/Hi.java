package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class Hi extends MessageNano {

    /* renamed from: e, reason: collision with root package name */
    public static volatile Hi[] f10181e;
    public long a;

    /* renamed from: b, reason: collision with root package name */
    public Ii f10182b;

    /* renamed from: c, reason: collision with root package name */
    public int f10183c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f10184d;

    public Hi() {
        a();
    }

    public static Hi a(byte[] bArr) {
        return (Hi) MessageNano.mergeFrom(new Hi(), bArr);
    }

    public static Hi b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Hi().mergeFrom(codedInputByteBufferNano);
    }

    public static Hi[] b() {
        if (f10181e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10181e == null) {
                        f10181e = new Hi[0];
                    }
                } finally {
                }
            }
        }
        return f10181e;
    }

    public final Hi a() {
        this.a = 0L;
        this.f10182b = null;
        this.f10183c = 0;
        this.f10184d = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Hi mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readInt64();
            } else if (readTag == 18) {
                if (this.f10182b == null) {
                    this.f10182b = new Ii();
                }
                codedInputByteBufferNano.readMessage(this.f10182b);
            } else if (readTag == 24) {
                this.f10183c = codedInputByteBufferNano.readUInt32();
            } else if (readTag == 34) {
                this.f10184d = codedInputByteBufferNano.readBytes();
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
        Ii ii = this.f10182b;
        if (ii != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, ii);
        }
        int i4 = this.f10183c;
        if (i4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(3, i4);
        }
        return !Arrays.equals(this.f10184d, WireFormatNano.EMPTY_BYTES) ? computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(4, this.f10184d) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        long j2 = this.a;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeInt64(1, j2);
        }
        Ii ii = this.f10182b;
        if (ii != null) {
            codedOutputByteBufferNano.writeMessage(2, ii);
        }
        int i4 = this.f10183c;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(3, i4);
        }
        if (!Arrays.equals(this.f10184d, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(4, this.f10184d);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
