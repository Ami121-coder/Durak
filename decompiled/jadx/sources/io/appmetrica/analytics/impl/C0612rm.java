package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.rm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0612rm extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0612rm[] f11913c;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f11914b;

    public C0612rm() {
        a();
    }

    public static C0612rm a(byte[] bArr) {
        return (C0612rm) MessageNano.mergeFrom(new C0612rm(), bArr);
    }

    public static C0612rm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0612rm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0612rm[] b() {
        if (f11913c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11913c == null) {
                        f11913c = new C0612rm[0];
                    }
                } finally {
                }
            }
        }
        return f11913c;
    }

    public final C0612rm a() {
        this.a = "";
        this.f11914b = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0612rm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 18) {
                this.f11914b = codedInputByteBufferNano.readBytes();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if (!this.a.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.a);
        }
        return !Arrays.equals(this.f11914b, WireFormatNano.EMPTY_BYTES) ? computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f11914b) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        if (!Arrays.equals(this.f11914b, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(2, this.f11914b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
