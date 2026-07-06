package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class m extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static final int f9883c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f9884d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static volatile m[] f9885e;
    public boolean a;

    /* renamed from: b, reason: collision with root package name */
    public l f9886b;

    public m() {
        a();
    }

    public static m a(byte[] bArr) {
        return (m) MessageNano.mergeFrom(new m(), bArr);
    }

    public static m b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new m().mergeFrom(codedInputByteBufferNano);
    }

    public static m[] b() {
        if (f9885e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9885e == null) {
                        f9885e = new m[0];
                    }
                } finally {
                }
            }
        }
        return f9885e;
    }

    public final m a() {
        this.a = false;
        this.f9886b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final m mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readBool();
            } else if (readTag == 18) {
                if (this.f9886b == null) {
                    this.f9886b = new l();
                }
                codedInputByteBufferNano.readMessage(this.f9886b);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        boolean z4 = this.a;
        if (z4) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z4);
        }
        l lVar = this.f9886b;
        return lVar != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, lVar) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        boolean z4 = this.a;
        if (z4) {
            codedOutputByteBufferNano.writeBool(1, z4);
        }
        l lVar = this.f9886b;
        if (lVar != null) {
            codedOutputByteBufferNano.writeMessage(2, lVar);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
