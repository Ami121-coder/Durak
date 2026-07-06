package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class M8 extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile M8[] f10358b;
    public L8[] a;

    public M8() {
        a();
    }

    public static M8 a(byte[] bArr) {
        return (M8) MessageNano.mergeFrom(new M8(), bArr);
    }

    public static M8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new M8().mergeFrom(codedInputByteBufferNano);
    }

    public static M8[] b() {
        if (f10358b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10358b == null) {
                        f10358b = new M8[0];
                    }
                } finally {
                }
            }
        }
        return f10358b;
    }

    public final M8 a() {
        this.a = L8.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final M8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                L8[] l8Arr = this.a;
                int length = l8Arr == null ? 0 : l8Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                L8[] l8Arr2 = new L8[i4];
                if (length != 0) {
                    System.arraycopy(l8Arr, 0, l8Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    L8 l8 = new L8();
                    l8Arr2[length] = l8;
                    codedInputByteBufferNano.readMessage(l8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                L8 l82 = new L8();
                l8Arr2[length] = l82;
                codedInputByteBufferNano.readMessage(l82);
                this.a = l8Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        L8[] l8Arr = this.a;
        if (l8Arr != null && l8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                L8[] l8Arr2 = this.a;
                if (i4 >= l8Arr2.length) {
                    break;
                }
                L8 l8 = l8Arr2[i4];
                if (l8 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, l8) + computeSerializedSize;
                }
                i4++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        L8[] l8Arr = this.a;
        if (l8Arr != null && l8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                L8[] l8Arr2 = this.a;
                if (i4 >= l8Arr2.length) {
                    break;
                }
                L8 l8 = l8Arr2[i4];
                if (l8 != null) {
                    codedOutputByteBufferNano.writeMessage(1, l8);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
