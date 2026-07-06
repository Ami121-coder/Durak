package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class d extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static final int f9573c = 1;

    /* renamed from: d, reason: collision with root package name */
    public static final int f9574d = 2;

    /* renamed from: e, reason: collision with root package name */
    public static final int f9575e = 3;

    /* renamed from: f, reason: collision with root package name */
    public static volatile d[] f9576f;
    public c[] a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9577b;

    public d() {
        a();
    }

    public static d a(byte[] bArr) {
        return (d) MessageNano.mergeFrom(new d(), bArr);
    }

    public static d b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new d().mergeFrom(codedInputByteBufferNano);
    }

    public static d[] b() {
        if (f9576f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9576f == null) {
                        f9576f = new d[0];
                    }
                } finally {
                }
            }
        }
        return f9576f;
    }

    public final d a() {
        this.a = c.b();
        this.f9577b = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final d mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                c[] cVarArr = this.a;
                int length = cVarArr == null ? 0 : cVarArr.length;
                int i4 = repeatedFieldArrayLength + length;
                c[] cVarArr2 = new c[i4];
                if (length != 0) {
                    System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
                }
                while (length < i4 - 1) {
                    c cVar = new c();
                    cVarArr2[length] = cVar;
                    codedInputByteBufferNano.readMessage(cVar);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                c cVar2 = new c();
                cVarArr2[length] = cVar2;
                codedInputByteBufferNano.readMessage(cVar2);
                this.a = cVarArr2;
            } else if (readTag == 16) {
                this.f9577b = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        c[] cVarArr = this.a;
        if (cVarArr != null && cVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                c[] cVarArr2 = this.a;
                if (i4 >= cVarArr2.length) {
                    break;
                }
                c cVar = cVarArr2[i4];
                if (cVar != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, cVar) + computeSerializedSize;
                }
                i4++;
            }
        }
        return CodedOutputByteBufferNano.computeBoolSize(2, this.f9577b) + computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        c[] cVarArr = this.a;
        if (cVarArr != null && cVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                c[] cVarArr2 = this.a;
                if (i4 >= cVarArr2.length) {
                    break;
                }
                c cVar = cVarArr2[i4];
                if (cVar != null) {
                    codedOutputByteBufferNano.writeMessage(1, cVar);
                }
                i4++;
            }
        }
        codedOutputByteBufferNano.writeBool(2, this.f9577b);
        super.writeTo(codedOutputByteBufferNano);
    }
}
