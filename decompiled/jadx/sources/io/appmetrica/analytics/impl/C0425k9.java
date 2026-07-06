package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.k9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0425k9 extends MessageNano {

    /* renamed from: g, reason: collision with root package name */
    public static final int f11548g = -1;

    /* renamed from: h, reason: collision with root package name */
    public static final int f11549h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static final int f11550i = 1;

    /* renamed from: j, reason: collision with root package name */
    public static volatile C0425k9[] f11551j;
    public C0349h9[] a;

    /* renamed from: b, reason: collision with root package name */
    public C0220c9 f11552b;

    /* renamed from: c, reason: collision with root package name */
    public Z8[] f11553c;

    /* renamed from: d, reason: collision with root package name */
    public C0375i9[] f11554d;

    /* renamed from: e, reason: collision with root package name */
    public String[] f11555e;

    /* renamed from: f, reason: collision with root package name */
    public byte[][] f11556f;

    public C0425k9() {
        a();
    }

    public static C0425k9 a(byte[] bArr) {
        return (C0425k9) MessageNano.mergeFrom(new C0425k9(), bArr);
    }

    public static C0425k9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0425k9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0425k9[] b() {
        if (f11551j == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11551j == null) {
                        f11551j = new C0425k9[0];
                    }
                } finally {
                }
            }
        }
        return f11551j;
    }

    public final C0425k9 a() {
        this.a = C0349h9.b();
        this.f11552b = null;
        this.f11553c = Z8.b();
        this.f11554d = C0375i9.b();
        this.f11555e = WireFormatNano.EMPTY_STRING_ARRAY;
        this.f11556f = WireFormatNano.EMPTY_BYTES_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0425k9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 26) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C0349h9[] c0349h9Arr = this.a;
                int length = c0349h9Arr == null ? 0 : c0349h9Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0349h9[] c0349h9Arr2 = new C0349h9[i4];
                if (length != 0) {
                    System.arraycopy(c0349h9Arr, 0, c0349h9Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0349h9 c0349h9 = new C0349h9();
                    c0349h9Arr2[length] = c0349h9;
                    codedInputByteBufferNano.readMessage(c0349h9);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0349h9 c0349h92 = new C0349h9();
                c0349h9Arr2[length] = c0349h92;
                codedInputByteBufferNano.readMessage(c0349h92);
                this.a = c0349h9Arr2;
            } else if (readTag == 34) {
                if (this.f11552b == null) {
                    this.f11552b = new C0220c9();
                }
                codedInputByteBufferNano.readMessage(this.f11552b);
            } else if (readTag == 58) {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                Z8[] z8Arr = this.f11553c;
                int length2 = z8Arr == null ? 0 : z8Arr.length;
                int i5 = repeatedFieldArrayLength2 + length2;
                Z8[] z8Arr2 = new Z8[i5];
                if (length2 != 0) {
                    System.arraycopy(z8Arr, 0, z8Arr2, 0, length2);
                }
                while (length2 < i5 - 1) {
                    Z8 z8 = new Z8();
                    z8Arr2[length2] = z8;
                    codedInputByteBufferNano.readMessage(z8);
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                Z8 z82 = new Z8();
                z8Arr2[length2] = z82;
                codedInputByteBufferNano.readMessage(z82);
                this.f11553c = z8Arr2;
            } else if (readTag == 82) {
                int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 82);
                C0375i9[] c0375i9Arr = this.f11554d;
                int length3 = c0375i9Arr == null ? 0 : c0375i9Arr.length;
                int i6 = repeatedFieldArrayLength3 + length3;
                C0375i9[] c0375i9Arr2 = new C0375i9[i6];
                if (length3 != 0) {
                    System.arraycopy(c0375i9Arr, 0, c0375i9Arr2, 0, length3);
                }
                while (length3 < i6 - 1) {
                    C0375i9 c0375i9 = new C0375i9();
                    c0375i9Arr2[length3] = c0375i9;
                    codedInputByteBufferNano.readMessage(c0375i9);
                    codedInputByteBufferNano.readTag();
                    length3++;
                }
                C0375i9 c0375i92 = new C0375i9();
                c0375i9Arr2[length3] = c0375i92;
                codedInputByteBufferNano.readMessage(c0375i92);
                this.f11554d = c0375i9Arr2;
            } else if (readTag == 90) {
                int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 90);
                String[] strArr = this.f11555e;
                int length4 = strArr == null ? 0 : strArr.length;
                int i7 = repeatedFieldArrayLength4 + length4;
                String[] strArr2 = new String[i7];
                if (length4 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length4);
                }
                while (length4 < i7 - 1) {
                    strArr2[length4] = codedInputByteBufferNano.readString();
                    codedInputByteBufferNano.readTag();
                    length4++;
                }
                strArr2[length4] = codedInputByteBufferNano.readString();
                this.f11555e = strArr2;
            } else if (readTag == 98) {
                int repeatedFieldArrayLength5 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 98);
                byte[][] bArr = this.f11556f;
                int length5 = bArr == null ? 0 : bArr.length;
                int i8 = repeatedFieldArrayLength5 + length5;
                byte[][] bArr2 = new byte[i8];
                if (length5 != 0) {
                    System.arraycopy(bArr, 0, bArr2, 0, length5);
                }
                while (length5 < i8 - 1) {
                    bArr2[length5] = codedInputByteBufferNano.readBytes();
                    codedInputByteBufferNano.readTag();
                    length5++;
                }
                bArr2[length5] = codedInputByteBufferNano.readBytes();
                this.f11556f = bArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0349h9[] c0349h9Arr = this.a;
        int i4 = 0;
        if (c0349h9Arr != null && c0349h9Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C0349h9[] c0349h9Arr2 = this.a;
                if (i5 >= c0349h9Arr2.length) {
                    break;
                }
                C0349h9 c0349h9 = c0349h9Arr2[i5];
                if (c0349h9 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(3, c0349h9) + computeSerializedSize;
                }
                i5++;
            }
        }
        C0220c9 c0220c9 = this.f11552b;
        if (c0220c9 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c0220c9);
        }
        Z8[] z8Arr = this.f11553c;
        if (z8Arr != null && z8Arr.length > 0) {
            int i6 = 0;
            while (true) {
                Z8[] z8Arr2 = this.f11553c;
                if (i6 >= z8Arr2.length) {
                    break;
                }
                Z8 z8 = z8Arr2[i6];
                if (z8 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(7, z8) + computeSerializedSize;
                }
                i6++;
            }
        }
        C0375i9[] c0375i9Arr = this.f11554d;
        if (c0375i9Arr != null && c0375i9Arr.length > 0) {
            int i7 = 0;
            while (true) {
                C0375i9[] c0375i9Arr2 = this.f11554d;
                if (i7 >= c0375i9Arr2.length) {
                    break;
                }
                C0375i9 c0375i9 = c0375i9Arr2[i7];
                if (c0375i9 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(10, c0375i9) + computeSerializedSize;
                }
                i7++;
            }
        }
        String[] strArr = this.f11555e;
        if (strArr != null && strArr.length > 0) {
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                String[] strArr2 = this.f11555e;
                if (i8 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i8];
                if (str != null) {
                    i10++;
                    i9 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                }
                i8++;
            }
            computeSerializedSize = computeSerializedSize + i9 + i10;
        }
        byte[][] bArr = this.f11556f;
        if (bArr == null || bArr.length <= 0) {
            return computeSerializedSize;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[][] bArr2 = this.f11556f;
            if (i4 >= bArr2.length) {
                return computeSerializedSize + i11 + i12;
            }
            byte[] bArr3 = bArr2[i4];
            if (bArr3 != null) {
                i12++;
                i11 = CodedOutputByteBufferNano.computeBytesSizeNoTag(bArr3) + i11;
            }
            i4++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0349h9[] c0349h9Arr = this.a;
        int i4 = 0;
        if (c0349h9Arr != null && c0349h9Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C0349h9[] c0349h9Arr2 = this.a;
                if (i5 >= c0349h9Arr2.length) {
                    break;
                }
                C0349h9 c0349h9 = c0349h9Arr2[i5];
                if (c0349h9 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c0349h9);
                }
                i5++;
            }
        }
        C0220c9 c0220c9 = this.f11552b;
        if (c0220c9 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0220c9);
        }
        Z8[] z8Arr = this.f11553c;
        if (z8Arr != null && z8Arr.length > 0) {
            int i6 = 0;
            while (true) {
                Z8[] z8Arr2 = this.f11553c;
                if (i6 >= z8Arr2.length) {
                    break;
                }
                Z8 z8 = z8Arr2[i6];
                if (z8 != null) {
                    codedOutputByteBufferNano.writeMessage(7, z8);
                }
                i6++;
            }
        }
        C0375i9[] c0375i9Arr = this.f11554d;
        if (c0375i9Arr != null && c0375i9Arr.length > 0) {
            int i7 = 0;
            while (true) {
                C0375i9[] c0375i9Arr2 = this.f11554d;
                if (i7 >= c0375i9Arr2.length) {
                    break;
                }
                C0375i9 c0375i9 = c0375i9Arr2[i7];
                if (c0375i9 != null) {
                    codedOutputByteBufferNano.writeMessage(10, c0375i9);
                }
                i7++;
            }
        }
        String[] strArr = this.f11555e;
        if (strArr != null && strArr.length > 0) {
            int i8 = 0;
            while (true) {
                String[] strArr2 = this.f11555e;
                if (i8 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i8];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(11, str);
                }
                i8++;
            }
        }
        byte[][] bArr = this.f11556f;
        if (bArr != null && bArr.length > 0) {
            while (true) {
                byte[][] bArr2 = this.f11556f;
                if (i4 >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i4];
                if (bArr3 != null) {
                    codedOutputByteBufferNano.writeBytes(12, bArr3);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
