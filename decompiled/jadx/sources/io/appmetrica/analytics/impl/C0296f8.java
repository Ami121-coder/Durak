package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.f8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0296f8 extends MessageNano {

    /* renamed from: e, reason: collision with root package name */
    public static volatile C0296f8[] f11259e;
    public C0524o8 a;

    /* renamed from: b, reason: collision with root package name */
    public C0574q8 f11260b;

    /* renamed from: c, reason: collision with root package name */
    public C0348h8 f11261c;

    /* renamed from: d, reason: collision with root package name */
    public C0499n8 f11262d;

    public C0296f8() {
        a();
    }

    public static C0296f8 a(byte[] bArr) {
        return (C0296f8) MessageNano.mergeFrom(new C0296f8(), bArr);
    }

    public static C0296f8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0296f8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0296f8[] b() {
        if (f11259e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11259e == null) {
                        f11259e = new C0296f8[0];
                    }
                } finally {
                }
            }
        }
        return f11259e;
    }

    public final C0296f8 a() {
        this.a = null;
        this.f11260b = null;
        this.f11261c = null;
        this.f11262d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0296f8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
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
                if (this.f11260b == null) {
                    this.f11260b = new C0574q8();
                }
                codedInputByteBufferNano.readMessage(this.f11260b);
            } else if (readTag == 26) {
                if (this.f11261c == null) {
                    this.f11261c = new C0348h8();
                }
                codedInputByteBufferNano.readMessage(this.f11261c);
            } else if (readTag == 34) {
                if (this.f11262d == null) {
                    this.f11262d = new C0499n8();
                }
                codedInputByteBufferNano.readMessage(this.f11262d);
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
        C0574q8 c0574q8 = this.f11260b;
        if (c0574q8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0574q8);
        }
        C0348h8 c0348h8 = this.f11261c;
        if (c0348h8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0348h8);
        }
        C0499n8 c0499n8 = this.f11262d;
        return c0499n8 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, c0499n8) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0524o8 c0524o8 = this.a;
        if (c0524o8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0524o8);
        }
        C0574q8 c0574q8 = this.f11260b;
        if (c0574q8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0574q8);
        }
        C0348h8 c0348h8 = this.f11261c;
        if (c0348h8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0348h8);
        }
        C0499n8 c0499n8 = this.f11262d;
        if (c0499n8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0499n8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
