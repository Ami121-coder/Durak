package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class Y1 extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static volatile Y1[] f10808d;
    public X1[] a;

    /* renamed from: b, reason: collision with root package name */
    public W1 f10809b;

    /* renamed from: c, reason: collision with root package name */
    public String[] f10810c;

    public Y1() {
        a();
    }

    public static Y1 a(byte[] bArr) {
        return (Y1) MessageNano.mergeFrom(new Y1(), bArr);
    }

    public static Y1 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Y1().mergeFrom(codedInputByteBufferNano);
    }

    public static Y1[] b() {
        if (f10808d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10808d == null) {
                        f10808d = new Y1[0];
                    }
                } finally {
                }
            }
        }
        return f10808d;
    }

    public final Y1 a() {
        this.a = X1.b();
        this.f10809b = null;
        this.f10810c = WireFormatNano.EMPTY_STRING_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Y1 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                X1[] x1Arr = this.a;
                int length = x1Arr == null ? 0 : x1Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                X1[] x1Arr2 = new X1[i4];
                if (length != 0) {
                    System.arraycopy(x1Arr, 0, x1Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    X1 x12 = new X1();
                    x1Arr2[length] = x12;
                    codedInputByteBufferNano.readMessage(x12);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                X1 x13 = new X1();
                x1Arr2[length] = x13;
                codedInputByteBufferNano.readMessage(x13);
                this.a = x1Arr2;
            } else if (readTag == 18) {
                if (this.f10809b == null) {
                    this.f10809b = new W1();
                }
                codedInputByteBufferNano.readMessage(this.f10809b);
            } else if (readTag == 26) {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                String[] strArr = this.f10810c;
                int length2 = strArr == null ? 0 : strArr.length;
                int i5 = repeatedFieldArrayLength2 + length2;
                String[] strArr2 = new String[i5];
                if (length2 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length2);
                }
                while (length2 < i5 - 1) {
                    strArr2[length2] = codedInputByteBufferNano.readString();
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                strArr2[length2] = codedInputByteBufferNano.readString();
                this.f10810c = strArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        X1[] x1Arr = this.a;
        int i4 = 0;
        if (x1Arr != null && x1Arr.length > 0) {
            int i5 = 0;
            while (true) {
                X1[] x1Arr2 = this.a;
                if (i5 >= x1Arr2.length) {
                    break;
                }
                X1 x12 = x1Arr2[i5];
                if (x12 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, x12) + computeSerializedSize;
                }
                i5++;
            }
        }
        W1 w1 = this.f10809b;
        if (w1 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, w1);
        }
        String[] strArr = this.f10810c;
        if (strArr == null || strArr.length <= 0) {
            return computeSerializedSize;
        }
        int i6 = 0;
        int i7 = 0;
        while (true) {
            String[] strArr2 = this.f10810c;
            if (i4 >= strArr2.length) {
                return computeSerializedSize + i6 + i7;
            }
            String str = strArr2[i4];
            if (str != null) {
                i7++;
                i6 = CodedOutputByteBufferNano.computeStringSizeNoTag(str) + i6;
            }
            i4++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        X1[] x1Arr = this.a;
        int i4 = 0;
        if (x1Arr != null && x1Arr.length > 0) {
            int i5 = 0;
            while (true) {
                X1[] x1Arr2 = this.a;
                if (i5 >= x1Arr2.length) {
                    break;
                }
                X1 x12 = x1Arr2[i5];
                if (x12 != null) {
                    codedOutputByteBufferNano.writeMessage(1, x12);
                }
                i5++;
            }
        }
        W1 w1 = this.f10809b;
        if (w1 != null) {
            codedOutputByteBufferNano.writeMessage(2, w1);
        }
        String[] strArr = this.f10810c;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.f10810c;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i4];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(3, str);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
