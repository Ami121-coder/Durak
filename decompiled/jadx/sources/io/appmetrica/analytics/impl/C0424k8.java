package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.k8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0424k8 extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0424k8[] f11547b;
    public C0374i8 a;

    public C0424k8() {
        a();
    }

    public static C0424k8 a(byte[] bArr) {
        return (C0424k8) MessageNano.mergeFrom(new C0424k8(), bArr);
    }

    public static C0424k8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0424k8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0424k8[] b() {
        if (f11547b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11547b == null) {
                        f11547b = new C0424k8[0];
                    }
                } finally {
                }
            }
        }
        return f11547b;
    }

    public final C0424k8 a() {
        this.a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0424k8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new C0374i8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0374i8 c0374i8 = this.a;
        return c0374i8 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, c0374i8) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0374i8 c0374i8 = this.a;
        if (c0374i8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0374i8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
