package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.m8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0474m8 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0474m8[] f11661c;
    public C0449l8[] a;

    /* renamed from: b, reason: collision with root package name */
    public int f11662b;

    public C0474m8() {
        a();
    }

    public static C0474m8 a(byte[] bArr) {
        return (C0474m8) MessageNano.mergeFrom(new C0474m8(), bArr);
    }

    public static C0474m8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0474m8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0474m8[] b() {
        if (f11661c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11661c == null) {
                        f11661c = new C0474m8[0];
                    }
                } finally {
                }
            }
        }
        return f11661c;
    }

    public final C0474m8 a() {
        this.a = C0449l8.b();
        this.f11662b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0474m8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C0449l8[] c0449l8Arr = this.a;
                int length = c0449l8Arr == null ? 0 : c0449l8Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0449l8[] c0449l8Arr2 = new C0449l8[i4];
                if (length != 0) {
                    System.arraycopy(c0449l8Arr, 0, c0449l8Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0449l8 c0449l8 = new C0449l8();
                    c0449l8Arr2[length] = c0449l8;
                    codedInputByteBufferNano.readMessage(c0449l8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0449l8 c0449l82 = new C0449l8();
                c0449l8Arr2[length] = c0449l82;
                codedInputByteBufferNano.readMessage(c0449l82);
                this.a = c0449l8Arr2;
            } else if (readTag == 16) {
                this.f11662b = codedInputByteBufferNano.readUInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0449l8[] c0449l8Arr = this.a;
        if (c0449l8Arr != null && c0449l8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0449l8[] c0449l8Arr2 = this.a;
                if (i4 >= c0449l8Arr2.length) {
                    break;
                }
                C0449l8 c0449l8 = c0449l8Arr2[i4];
                if (c0449l8 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0449l8) + computeSerializedSize;
                }
                i4++;
            }
        }
        int i5 = this.f11662b;
        return i5 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(2, i5) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0449l8[] c0449l8Arr = this.a;
        if (c0449l8Arr != null && c0449l8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0449l8[] c0449l8Arr2 = this.a;
                if (i4 >= c0449l8Arr2.length) {
                    break;
                }
                C0449l8 c0449l8 = c0449l8Arr2[i4];
                if (c0449l8 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0449l8);
                }
                i4++;
            }
        }
        int i5 = this.f11662b;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeUInt32(2, i5);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
