package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.o8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0524o8 extends MessageNano {

    /* renamed from: h, reason: collision with root package name */
    public static volatile C0524o8[] f11753h;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f11754b;

    /* renamed from: c, reason: collision with root package name */
    public C0322g8 f11755c;

    /* renamed from: d, reason: collision with root package name */
    public C0474m8 f11756d;

    /* renamed from: e, reason: collision with root package name */
    public C0499n8 f11757e;

    /* renamed from: f, reason: collision with root package name */
    public C0499n8 f11758f;

    /* renamed from: g, reason: collision with root package name */
    public C0549p8[] f11759g;

    public C0524o8() {
        a();
    }

    public static C0524o8 a(byte[] bArr) {
        return (C0524o8) MessageNano.mergeFrom(new C0524o8(), bArr);
    }

    public static C0524o8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0524o8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0524o8[] b() {
        if (f11753h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11753h == null) {
                        f11753h = new C0524o8[0];
                    }
                } finally {
                }
            }
        }
        return f11753h;
    }

    public final C0524o8 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f11754b = bArr;
        this.f11755c = null;
        this.f11756d = null;
        this.f11757e = null;
        this.f11758f = null;
        this.f11759g = C0549p8.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0524o8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 18) {
                this.f11754b = codedInputByteBufferNano.readBytes();
            } else if (readTag == 26) {
                if (this.f11755c == null) {
                    this.f11755c = new C0322g8();
                }
                codedInputByteBufferNano.readMessage(this.f11755c);
            } else if (readTag == 34) {
                if (this.f11756d == null) {
                    this.f11756d = new C0474m8();
                }
                codedInputByteBufferNano.readMessage(this.f11756d);
            } else if (readTag == 42) {
                if (this.f11757e == null) {
                    this.f11757e = new C0499n8();
                }
                codedInputByteBufferNano.readMessage(this.f11757e);
            } else if (readTag == 50) {
                if (this.f11758f == null) {
                    this.f11758f = new C0499n8();
                }
                codedInputByteBufferNano.readMessage(this.f11758f);
            } else if (readTag == 58) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                C0549p8[] c0549p8Arr = this.f11759g;
                int length = c0549p8Arr == null ? 0 : c0549p8Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0549p8[] c0549p8Arr2 = new C0549p8[i4];
                if (length != 0) {
                    System.arraycopy(c0549p8Arr, 0, c0549p8Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0549p8 c0549p8 = new C0549p8();
                    c0549p8Arr2[length] = c0549p8;
                    codedInputByteBufferNano.readMessage(c0549p8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0549p8 c0549p82 = new C0549p8();
                c0549p8Arr2[length] = c0549p82;
                codedInputByteBufferNano.readMessage(c0549p82);
                this.f11759g = c0549p8Arr2;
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
        if (!Arrays.equals(this.f11754b, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.f11754b);
        }
        C0322g8 c0322g8 = this.f11755c;
        if (c0322g8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0322g8);
        }
        C0474m8 c0474m8 = this.f11756d;
        if (c0474m8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c0474m8);
        }
        C0499n8 c0499n8 = this.f11757e;
        if (c0499n8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c0499n8);
        }
        C0499n8 c0499n82 = this.f11758f;
        if (c0499n82 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, c0499n82);
        }
        C0549p8[] c0549p8Arr = this.f11759g;
        if (c0549p8Arr != null && c0549p8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0549p8[] c0549p8Arr2 = this.f11759g;
                if (i4 >= c0549p8Arr2.length) {
                    break;
                }
                C0549p8 c0549p8 = c0549p8Arr2[i4];
                if (c0549p8 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(7, c0549p8) + computeSerializedSize;
                }
                i4++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        if (!Arrays.equals(this.f11754b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f11754b);
        }
        C0322g8 c0322g8 = this.f11755c;
        if (c0322g8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0322g8);
        }
        C0474m8 c0474m8 = this.f11756d;
        if (c0474m8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0474m8);
        }
        C0499n8 c0499n8 = this.f11757e;
        if (c0499n8 != null) {
            codedOutputByteBufferNano.writeMessage(5, c0499n8);
        }
        C0499n8 c0499n82 = this.f11758f;
        if (c0499n82 != null) {
            codedOutputByteBufferNano.writeMessage(6, c0499n82);
        }
        C0549p8[] c0549p8Arr = this.f11759g;
        if (c0549p8Arr != null && c0549p8Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0549p8[] c0549p8Arr2 = this.f11759g;
                if (i4 >= c0549p8Arr2.length) {
                    break;
                }
                C0549p8 c0549p8 = c0549p8Arr2[i4];
                if (c0549p8 != null) {
                    codedOutputByteBufferNano.writeMessage(7, c0549p8);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
