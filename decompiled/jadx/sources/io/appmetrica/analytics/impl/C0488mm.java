package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.mm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0488mm extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0488mm[] f11679b;
    public C0463lm[] a;

    public C0488mm() {
        a();
    }

    public static C0488mm a(byte[] bArr) {
        return (C0488mm) MessageNano.mergeFrom(new C0488mm(), bArr);
    }

    public static C0488mm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0488mm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0488mm[] b() {
        if (f11679b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11679b == null) {
                        f11679b = new C0488mm[0];
                    }
                } finally {
                }
            }
        }
        return f11679b;
    }

    public final C0488mm a() {
        this.a = C0463lm.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0488mm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C0463lm[] c0463lmArr = this.a;
                int length = c0463lmArr == null ? 0 : c0463lmArr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0463lm[] c0463lmArr2 = new C0463lm[i4];
                if (length != 0) {
                    System.arraycopy(c0463lmArr, 0, c0463lmArr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0463lm c0463lm = new C0463lm();
                    c0463lmArr2[length] = c0463lm;
                    codedInputByteBufferNano.readMessage(c0463lm);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0463lm c0463lm2 = new C0463lm();
                c0463lmArr2[length] = c0463lm2;
                codedInputByteBufferNano.readMessage(c0463lm2);
                this.a = c0463lmArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0463lm[] c0463lmArr = this.a;
        if (c0463lmArr != null && c0463lmArr.length > 0) {
            int i4 = 0;
            while (true) {
                C0463lm[] c0463lmArr2 = this.a;
                if (i4 >= c0463lmArr2.length) {
                    break;
                }
                C0463lm c0463lm = c0463lmArr2[i4];
                if (c0463lm != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0463lm) + computeSerializedSize;
                }
                i4++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0463lm[] c0463lmArr = this.a;
        if (c0463lmArr != null && c0463lmArr.length > 0) {
            int i4 = 0;
            while (true) {
                C0463lm[] c0463lmArr2 = this.a;
                if (i4 >= c0463lmArr2.length) {
                    break;
                }
                C0463lm c0463lm = c0463lmArr2[i4];
                if (c0463lm != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0463lm);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
