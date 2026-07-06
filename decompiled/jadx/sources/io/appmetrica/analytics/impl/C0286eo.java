package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.eo, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0286eo extends MessageNano {

    /* renamed from: e, reason: collision with root package name */
    public static final int f11238e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static final int f11239f = 1;

    /* renamed from: g, reason: collision with root package name */
    public static final int f11240g = 2;

    /* renamed from: h, reason: collision with root package name */
    public static final int f11241h = 3;

    /* renamed from: i, reason: collision with root package name */
    public static volatile C0286eo[] f11242i;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public int f11243b;

    /* renamed from: c, reason: collision with root package name */
    public C0312fo f11244c;

    /* renamed from: d, reason: collision with root package name */
    public C0338go f11245d;

    public C0286eo() {
        a();
    }

    public static C0286eo a(byte[] bArr) {
        return (C0286eo) MessageNano.mergeFrom(new C0286eo(), bArr);
    }

    public static C0286eo b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0286eo().mergeFrom(codedInputByteBufferNano);
    }

    public static C0286eo[] b() {
        if (f11242i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11242i == null) {
                        f11242i = new C0286eo[0];
                    }
                } finally {
                }
            }
        }
        return f11242i;
    }

    public final C0286eo a() {
        this.a = WireFormatNano.EMPTY_BYTES;
        this.f11243b = 0;
        this.f11244c = null;
        this.f11245d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0286eo mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 16) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                    this.f11243b = readInt32;
                }
            } else if (readTag == 26) {
                if (this.f11244c == null) {
                    this.f11244c = new C0312fo();
                }
                codedInputByteBufferNano.readMessage(this.f11244c);
            } else if (readTag == 34) {
                if (this.f11245d == null) {
                    this.f11245d = new C0338go();
                }
                codedInputByteBufferNano.readMessage(this.f11245d);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeInt32Size = CodedOutputByteBufferNano.computeInt32Size(2, this.f11243b) + CodedOutputByteBufferNano.computeBytesSize(1, this.a) + super.computeSerializedSize();
        C0312fo c0312fo = this.f11244c;
        if (c0312fo != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, c0312fo);
        }
        C0338go c0338go = this.f11245d;
        return c0338go != null ? computeInt32Size + CodedOutputByteBufferNano.computeMessageSize(4, c0338go) : computeInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeBytes(1, this.a);
        codedOutputByteBufferNano.writeInt32(2, this.f11243b);
        C0312fo c0312fo = this.f11244c;
        if (c0312fo != null) {
            codedOutputByteBufferNano.writeMessage(3, c0312fo);
        }
        C0338go c0338go = this.f11245d;
        if (c0338go != null) {
            codedOutputByteBufferNano.writeMessage(4, c0338go);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
