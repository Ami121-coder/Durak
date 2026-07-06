package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.i9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0375i9 extends MessageNano {

    /* renamed from: e, reason: collision with root package name */
    public static volatile C0375i9[] f11424e;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public int f11425b;

    /* renamed from: c, reason: collision with root package name */
    public String f11426c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11427d;

    public C0375i9() {
        a();
    }

    public static C0375i9 a(byte[] bArr) {
        return (C0375i9) MessageNano.mergeFrom(new C0375i9(), bArr);
    }

    public static C0375i9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0375i9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0375i9[] b() {
        if (f11424e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11424e == null) {
                        f11424e = new C0375i9[0];
                    }
                } finally {
                }
            }
        }
        return f11424e;
    }

    public final C0375i9 a() {
        this.a = 0;
        this.f11425b = 0;
        this.f11426c = "";
        this.f11427d = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0375i9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readUInt32();
            } else if (readTag == 16) {
                this.f11425b = codedInputByteBufferNano.readUInt32();
            } else if (readTag == 26) {
                this.f11426c = codedInputByteBufferNano.readString();
            } else if (readTag == 32) {
                this.f11427d = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i4 = this.a;
        if (i4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i4);
        }
        int i5 = this.f11425b;
        if (i5 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(2, i5);
        }
        if (!this.f11426c.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f11426c);
        }
        boolean z4 = this.f11427d;
        return z4 ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(4, z4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i4);
        }
        int i5 = this.f11425b;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeUInt32(2, i5);
        }
        if (!this.f11426c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f11426c);
        }
        boolean z4 = this.f11427d;
        if (z4) {
            codedOutputByteBufferNano.writeBool(4, z4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
