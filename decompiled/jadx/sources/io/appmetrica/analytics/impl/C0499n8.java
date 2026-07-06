package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.n8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0499n8 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0499n8[] f11711c;
    public C0245d8 a;

    /* renamed from: b, reason: collision with root package name */
    public C0245d8[] f11712b;

    public C0499n8() {
        a();
    }

    public static C0499n8 a(byte[] bArr) {
        return (C0499n8) MessageNano.mergeFrom(new C0499n8(), bArr);
    }

    public static C0499n8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0499n8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0499n8[] b() {
        if (f11711c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11711c == null) {
                        f11711c = new C0499n8[0];
                    }
                } finally {
                }
            }
        }
        return f11711c;
    }

    public final C0499n8 a() {
        this.a = null;
        this.f11712b = C0245d8.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0499n8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new C0245d8();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (readTag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0245d8[] c0245d8Arr = this.f11712b;
                int length = c0245d8Arr == null ? 0 : c0245d8Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0245d8[] c0245d8Arr2 = new C0245d8[i4];
                if (length != 0) {
                    System.arraycopy(c0245d8Arr, 0, c0245d8Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0245d8 c0245d8 = new C0245d8();
                    c0245d8Arr2[length] = c0245d8;
                    codedInputByteBufferNano.readMessage(c0245d8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0245d8 c0245d82 = new C0245d8();
                c0245d8Arr2[length] = c0245d82;
                codedInputByteBufferNano.readMessage(c0245d82);
                this.f11712b = c0245d8Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0245d8 c0245d8 = this.a;
        if (c0245d8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0245d8);
        }
        C0245d8[] c0245d8Arr = this.f11712b;
        if (c0245d8Arr != null && c0245d8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0245d8[] c0245d8Arr2 = this.f11712b;
                if (i4 >= c0245d8Arr2.length) {
                    break;
                }
                C0245d8 c0245d82 = c0245d8Arr2[i4];
                if (c0245d82 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c0245d82) + computeSerializedSize;
                }
                i4++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0245d8 c0245d8 = this.a;
        if (c0245d8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0245d8);
        }
        C0245d8[] c0245d8Arr = this.f11712b;
        if (c0245d8Arr != null && c0245d8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0245d8[] c0245d8Arr2 = this.f11712b;
                if (i4 >= c0245d8Arr2.length) {
                    break;
                }
                C0245d8 c0245d82 = c0245d8Arr2[i4];
                if (c0245d82 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0245d82);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
