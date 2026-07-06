package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.t8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0648t8 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0648t8[] f11967c;
    public C0524o8 a;

    /* renamed from: b, reason: collision with root package name */
    public C0574q8 f11968b;

    public C0648t8() {
        a();
    }

    public static C0648t8 a(byte[] bArr) {
        return (C0648t8) MessageNano.mergeFrom(new C0648t8(), bArr);
    }

    public static C0648t8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0648t8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0648t8[] b() {
        if (f11967c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11967c == null) {
                        f11967c = new C0648t8[0];
                    }
                } finally {
                }
            }
        }
        return f11967c;
    }

    public final C0648t8 a() {
        this.a = null;
        this.f11968b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0648t8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new C0524o8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (readTag == 18) {
                if (this.f11968b == null) {
                    this.f11968b = new C0574q8();
                }
                codedInputByteBufferNano.readMessage(this.f11968b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0524o8 c0524o8 = this.a;
        if (c0524o8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0524o8);
        }
        C0574q8 c0574q8 = this.f11968b;
        return c0574q8 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c0574q8) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0524o8 c0524o8 = this.a;
        if (c0524o8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0524o8);
        }
        C0574q8 c0574q8 = this.f11968b;
        if (c0574q8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0574q8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
