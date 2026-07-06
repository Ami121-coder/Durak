package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.w3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0718w3 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0718w3[] f12120c;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public String f12121b;

    public C0718w3() {
        a();
    }

    public static C0718w3 a(byte[] bArr) {
        return (C0718w3) MessageNano.mergeFrom(new C0718w3(), bArr);
    }

    public static C0718w3 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0718w3().mergeFrom(codedInputByteBufferNano);
    }

    public static C0718w3[] b() {
        if (f12120c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12120c == null) {
                        f12120c = new C0718w3[0];
                    }
                } finally {
                }
            }
        }
        return f12120c;
    }

    public final C0718w3 a() {
        this.a = "";
        this.f12121b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0718w3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 18) {
                this.f12121b = codedInputByteBufferNano.readString();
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
        return !this.f12121b.equals("") ? computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(2, this.f12121b) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        if (!this.f12121b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f12121b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
