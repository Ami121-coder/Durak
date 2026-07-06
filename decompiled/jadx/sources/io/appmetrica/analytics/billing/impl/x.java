package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class x extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static volatile x[] f9602d;
    public boolean a;

    /* renamed from: b, reason: collision with root package name */
    public w f9603b;

    /* renamed from: c, reason: collision with root package name */
    public v f9604c;

    public x() {
        a();
    }

    public static x a(byte[] bArr) {
        return (x) MessageNano.mergeFrom(new x(), bArr);
    }

    public static x b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new x().mergeFrom(codedInputByteBufferNano);
    }

    public static x[] b() {
        if (f9602d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9602d == null) {
                        f9602d = new x[0];
                    }
                } finally {
                }
            }
        }
        return f9602d;
    }

    public final x a() {
        this.a = false;
        this.f9603b = null;
        this.f9604c = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final x mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readBool();
            } else if (readTag == 18) {
                if (this.f9603b == null) {
                    this.f9603b = new w();
                }
                codedInputByteBufferNano.readMessage(this.f9603b);
            } else if (readTag == 26) {
                if (this.f9604c == null) {
                    this.f9604c = new v();
                }
                codedInputByteBufferNano.readMessage(this.f9604c);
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
        w wVar = this.f9603b;
        if (wVar != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, wVar);
        }
        v vVar = this.f9604c;
        return vVar != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, vVar) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        boolean z4 = this.a;
        if (z4) {
            codedOutputByteBufferNano.writeBool(1, z4);
        }
        w wVar = this.f9603b;
        if (wVar != null) {
            codedOutputByteBufferNano.writeMessage(2, wVar);
        }
        v vVar = this.f9604c;
        if (vVar != null) {
            codedOutputByteBufferNano.writeMessage(3, vVar);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
