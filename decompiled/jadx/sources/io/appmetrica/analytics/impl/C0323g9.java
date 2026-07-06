package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.g9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0323g9 extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static final int f11328d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static final int f11329e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static final int f11330f = 2;

    /* renamed from: g, reason: collision with root package name */
    public static volatile C0323g9[] f11331g;
    public C0400j9 a;

    /* renamed from: b, reason: collision with root package name */
    public String f11332b;

    /* renamed from: c, reason: collision with root package name */
    public int f11333c;

    public C0323g9() {
        a();
    }

    public static C0323g9 a(byte[] bArr) {
        return (C0323g9) MessageNano.mergeFrom(new C0323g9(), bArr);
    }

    public static C0323g9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0323g9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0323g9[] b() {
        if (f11331g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11331g == null) {
                        f11331g = new C0323g9[0];
                    }
                } finally {
                }
            }
        }
        return f11331g;
    }

    public final C0323g9 a() {
        this.a = null;
        this.f11332b = "";
        this.f11333c = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0323g9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new C0400j9();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (readTag == 18) {
                this.f11332b = codedInputByteBufferNano.readString();
            } else if (readTag == 40) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                    this.f11333c = readInt32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0400j9 c0400j9 = this.a;
        if (c0400j9 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0400j9);
        }
        int computeStringSize = CodedOutputByteBufferNano.computeStringSize(2, this.f11332b) + computeSerializedSize;
        int i4 = this.f11333c;
        return i4 != 0 ? computeStringSize + CodedOutputByteBufferNano.computeInt32Size(5, i4) : computeStringSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0400j9 c0400j9 = this.a;
        if (c0400j9 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0400j9);
        }
        codedOutputByteBufferNano.writeString(2, this.f11332b);
        int i4 = this.f11333c;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(5, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
