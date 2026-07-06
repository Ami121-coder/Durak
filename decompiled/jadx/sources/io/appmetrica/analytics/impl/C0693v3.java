package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.v3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0693v3 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0693v3[] f12048c;
    public C0743x3 a;

    /* renamed from: b, reason: collision with root package name */
    public int f12049b;

    public C0693v3() {
        a();
    }

    public static C0693v3 a(byte[] bArr) {
        return (C0693v3) MessageNano.mergeFrom(new C0693v3(), bArr);
    }

    public static C0693v3 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0693v3().mergeFrom(codedInputByteBufferNano);
    }

    public static C0693v3[] b() {
        if (f12048c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12048c == null) {
                        f12048c = new C0693v3[0];
                    }
                } finally {
                }
            }
        }
        return f12048c;
    }

    public final C0693v3 a() {
        this.a = null;
        this.f12049b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0693v3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new C0743x3();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (readTag == 16) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                    this.f12049b = readInt32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0743x3 c0743x3 = this.a;
        if (c0743x3 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0743x3);
        }
        int i4 = this.f12049b;
        return i4 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(2, i4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0743x3 c0743x3 = this.a;
        if (c0743x3 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0743x3);
        }
        int i4 = this.f12049b;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
