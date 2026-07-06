package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.e9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0271e9 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0271e9[] f11185c;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public String f11186b;

    public C0271e9() {
        a();
    }

    public static C0271e9 a(byte[] bArr) {
        return (C0271e9) MessageNano.mergeFrom(new C0271e9(), bArr);
    }

    public static C0271e9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0271e9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0271e9[] b() {
        if (f11185c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11185c == null) {
                        f11185c = new C0271e9[0];
                    }
                } finally {
                }
            }
        }
        return f11185c;
    }

    public final C0271e9 a() {
        this.a = 2;
        this.f11186b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0271e9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 24) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                switch (readInt32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        this.a = readInt32;
                        break;
                }
            } else if (readTag == 34) {
                this.f11186b = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i4 = this.a;
        if (i4 != 2) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i4);
        }
        return !this.f11186b.equals("") ? computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(4, this.f11186b) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 2) {
            codedOutputByteBufferNano.writeInt32(3, i4);
        }
        if (!this.f11186b.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f11186b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
