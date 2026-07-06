package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.d9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0246d9 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0246d9[] f11128c;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f11129b;

    public C0246d9() {
        a();
    }

    public static C0246d9 a(byte[] bArr) {
        return (C0246d9) MessageNano.mergeFrom(new C0246d9(), bArr);
    }

    public static C0246d9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0246d9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0246d9[] b() {
        if (f11128c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11128c == null) {
                        f11128c = new C0246d9[0];
                    }
                } finally {
                }
            }
        }
        return f11128c;
    }

    public final C0246d9 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f11129b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0246d9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 18) {
                this.f11129b = codedInputByteBufferNano.readBytes();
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
        return !Arrays.equals(this.f11129b, bArr2) ? computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.f11129b) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        if (!Arrays.equals(this.f11129b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f11129b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
