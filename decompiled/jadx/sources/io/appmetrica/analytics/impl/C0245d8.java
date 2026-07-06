package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.d8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0245d8 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0245d8[] f11126c;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public C0348h8 f11127b;

    public C0245d8() {
        a();
    }

    public static C0245d8 a(byte[] bArr) {
        return (C0245d8) MessageNano.mergeFrom(new C0245d8(), bArr);
    }

    public static C0245d8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0245d8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0245d8[] b() {
        if (f11126c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11126c == null) {
                        f11126c = new C0245d8[0];
                    }
                } finally {
                }
            }
        }
        return f11126c;
    }

    public final C0245d8 a() {
        this.a = WireFormatNano.EMPTY_BYTES;
        this.f11127b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0245d8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 18) {
                if (this.f11127b == null) {
                    this.f11127b = new C0348h8();
                }
                codedInputByteBufferNano.readMessage(this.f11127b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        C0348h8 c0348h8 = this.f11127b;
        return c0348h8 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c0348h8) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        C0348h8 c0348h8 = this.f11127b;
        if (c0348h8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0348h8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
