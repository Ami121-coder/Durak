package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.ho, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0364ho extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0364ho[] f11404b;
    public C0286eo[] a;

    public C0364ho() {
        a();
    }

    public static C0364ho a(byte[] bArr) {
        return (C0364ho) MessageNano.mergeFrom(new C0364ho(), bArr);
    }

    public static C0364ho b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0364ho().mergeFrom(codedInputByteBufferNano);
    }

    public static C0364ho[] b() {
        if (f11404b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11404b == null) {
                        f11404b = new C0364ho[0];
                    }
                } finally {
                }
            }
        }
        return f11404b;
    }

    public final C0364ho a() {
        this.a = C0286eo.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0364ho mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C0286eo[] c0286eoArr = this.a;
                int length = c0286eoArr == null ? 0 : c0286eoArr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0286eo[] c0286eoArr2 = new C0286eo[i4];
                if (length != 0) {
                    System.arraycopy(c0286eoArr, 0, c0286eoArr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0286eo c0286eo = new C0286eo();
                    c0286eoArr2[length] = c0286eo;
                    codedInputByteBufferNano.readMessage(c0286eo);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0286eo c0286eo2 = new C0286eo();
                c0286eoArr2[length] = c0286eo2;
                codedInputByteBufferNano.readMessage(c0286eo2);
                this.a = c0286eoArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0286eo[] c0286eoArr = this.a;
        if (c0286eoArr != null && c0286eoArr.length > 0) {
            int i4 = 0;
            while (true) {
                C0286eo[] c0286eoArr2 = this.a;
                if (i4 >= c0286eoArr2.length) {
                    break;
                }
                C0286eo c0286eo = c0286eoArr2[i4];
                if (c0286eo != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0286eo) + computeSerializedSize;
                }
                i4++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0286eo[] c0286eoArr = this.a;
        if (c0286eoArr != null && c0286eoArr.length > 0) {
            int i4 = 0;
            while (true) {
                C0286eo[] c0286eoArr2 = this.a;
                if (i4 >= c0286eoArr2.length) {
                    break;
                }
                C0286eo c0286eo = c0286eoArr2[i4];
                if (c0286eo != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0286eo);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
