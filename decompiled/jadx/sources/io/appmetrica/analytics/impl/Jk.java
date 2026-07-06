package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class Jk extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile Jk[] f10263b;
    public Kk[] a;

    public Jk() {
        a();
    }

    public static Jk a(byte[] bArr) {
        return (Jk) MessageNano.mergeFrom(new Jk(), bArr);
    }

    public static Jk b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Jk().mergeFrom(codedInputByteBufferNano);
    }

    public static Jk[] b() {
        if (f10263b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10263b == null) {
                        f10263b = new Jk[0];
                    }
                } finally {
                }
            }
        }
        return f10263b;
    }

    public final Jk a() {
        this.a = Kk.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Jk mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                Kk[] kkArr = this.a;
                int length = kkArr == null ? 0 : kkArr.length;
                int i4 = repeatedFieldArrayLength + length;
                Kk[] kkArr2 = new Kk[i4];
                if (length != 0) {
                    System.arraycopy(kkArr, 0, kkArr2, 0, length);
                }
                while (length < i4 - 1) {
                    Kk kk = new Kk();
                    kkArr2[length] = kk;
                    codedInputByteBufferNano.readMessage(kk);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                Kk kk2 = new Kk();
                kkArr2[length] = kk2;
                codedInputByteBufferNano.readMessage(kk2);
                this.a = kkArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        Kk[] kkArr = this.a;
        if (kkArr != null && kkArr.length > 0) {
            int i4 = 0;
            while (true) {
                Kk[] kkArr2 = this.a;
                if (i4 >= kkArr2.length) {
                    break;
                }
                Kk kk = kkArr2[i4];
                if (kk != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, kk) + computeSerializedSize;
                }
                i4++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        Kk[] kkArr = this.a;
        if (kkArr != null && kkArr.length > 0) {
            int i4 = 0;
            while (true) {
                Kk[] kkArr2 = this.a;
                if (i4 >= kkArr2.length) {
                    break;
                }
                Kk kk = kkArr2[i4];
                if (kk != null) {
                    codedOutputByteBufferNano.writeMessage(1, kk);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
