package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.i8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0374i8 extends MessageNano {

    /* renamed from: f, reason: collision with root package name */
    public static volatile C0374i8[] f11419f;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f11420b;

    /* renamed from: c, reason: collision with root package name */
    public C0474m8 f11421c;

    /* renamed from: d, reason: collision with root package name */
    public C0399j8[] f11422d;

    /* renamed from: e, reason: collision with root package name */
    public int f11423e;

    public C0374i8() {
        a();
    }

    public static C0374i8 a(byte[] bArr) {
        return (C0374i8) MessageNano.mergeFrom(new C0374i8(), bArr);
    }

    public static C0374i8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0374i8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0374i8[] b() {
        if (f11419f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11419f == null) {
                        f11419f = new C0374i8[0];
                    }
                } finally {
                }
            }
        }
        return f11419f;
    }

    public final C0374i8 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f11420b = bArr;
        this.f11421c = null;
        this.f11422d = C0399j8.b();
        this.f11423e = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0374i8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 18) {
                this.f11420b = codedInputByteBufferNano.readBytes();
            } else if (readTag == 26) {
                if (this.f11421c == null) {
                    this.f11421c = new C0474m8();
                }
                codedInputByteBufferNano.readMessage(this.f11421c);
            } else if (readTag == 34) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 34);
                C0399j8[] c0399j8Arr = this.f11422d;
                int length = c0399j8Arr == null ? 0 : c0399j8Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0399j8[] c0399j8Arr2 = new C0399j8[i4];
                if (length != 0) {
                    System.arraycopy(c0399j8Arr, 0, c0399j8Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0399j8 c0399j8 = new C0399j8();
                    c0399j8Arr2[length] = c0399j8;
                    codedInputByteBufferNano.readMessage(c0399j8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0399j8 c0399j82 = new C0399j8();
                c0399j8Arr2[length] = c0399j82;
                codedInputByteBufferNano.readMessage(c0399j82);
                this.f11422d = c0399j8Arr2;
            } else if (readTag == 40) {
                this.f11423e = codedInputByteBufferNano.readUInt32();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        if (!Arrays.equals(this.f11420b, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.f11420b);
        }
        C0474m8 c0474m8 = this.f11421c;
        if (c0474m8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0474m8);
        }
        C0399j8[] c0399j8Arr = this.f11422d;
        if (c0399j8Arr != null && c0399j8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0399j8[] c0399j8Arr2 = this.f11422d;
                if (i4 >= c0399j8Arr2.length) {
                    break;
                }
                C0399j8 c0399j8 = c0399j8Arr2[i4];
                if (c0399j8 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(4, c0399j8) + computeSerializedSize;
                }
                i4++;
            }
        }
        int i5 = this.f11423e;
        return i5 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeUInt32Size(5, i5) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        if (!Arrays.equals(this.f11420b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f11420b);
        }
        C0474m8 c0474m8 = this.f11421c;
        if (c0474m8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0474m8);
        }
        C0399j8[] c0399j8Arr = this.f11422d;
        if (c0399j8Arr != null && c0399j8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0399j8[] c0399j8Arr2 = this.f11422d;
                if (i4 >= c0399j8Arr2.length) {
                    break;
                }
                C0399j8 c0399j8 = c0399j8Arr2[i4];
                if (c0399j8 != null) {
                    codedOutputByteBufferNano.writeMessage(4, c0399j8);
                }
                i4++;
            }
        }
        int i5 = this.f11423e;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i5);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
