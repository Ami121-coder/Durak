package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class S5 extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static volatile S5[] f10549d;
    public C0191b6 a;

    /* renamed from: b, reason: collision with root package name */
    public C0191b6[] f10550b;

    /* renamed from: c, reason: collision with root package name */
    public String f10551c;

    public S5() {
        a();
    }

    public static S5 a(byte[] bArr) {
        return (S5) MessageNano.mergeFrom(new S5(), bArr);
    }

    public static S5 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new S5().mergeFrom(codedInputByteBufferNano);
    }

    public static S5[] b() {
        if (f10549d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10549d == null) {
                        f10549d = new S5[0];
                    }
                } finally {
                }
            }
        }
        return f10549d;
    }

    public final S5 a() {
        this.a = null;
        this.f10550b = C0191b6.b();
        this.f10551c = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final S5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new C0191b6();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (readTag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0191b6[] c0191b6Arr = this.f10550b;
                int length = c0191b6Arr == null ? 0 : c0191b6Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0191b6[] c0191b6Arr2 = new C0191b6[i4];
                if (length != 0) {
                    System.arraycopy(c0191b6Arr, 0, c0191b6Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0191b6 c0191b6 = new C0191b6();
                    c0191b6Arr2[length] = c0191b6;
                    codedInputByteBufferNano.readMessage(c0191b6);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0191b6 c0191b62 = new C0191b6();
                c0191b6Arr2[length] = c0191b62;
                codedInputByteBufferNano.readMessage(c0191b62);
                this.f10550b = c0191b6Arr2;
            } else if (readTag == 26) {
                this.f10551c = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0191b6 c0191b6 = this.a;
        if (c0191b6 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0191b6);
        }
        C0191b6[] c0191b6Arr = this.f10550b;
        if (c0191b6Arr != null && c0191b6Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0191b6[] c0191b6Arr2 = this.f10550b;
                if (i4 >= c0191b6Arr2.length) {
                    break;
                }
                C0191b6 c0191b62 = c0191b6Arr2[i4];
                if (c0191b62 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c0191b62) + computeSerializedSize;
                }
                i4++;
            }
        }
        return !this.f10551c.equals("") ? computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(3, this.f10551c) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0191b6 c0191b6 = this.a;
        if (c0191b6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0191b6);
        }
        C0191b6[] c0191b6Arr = this.f10550b;
        if (c0191b6Arr != null && c0191b6Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0191b6[] c0191b6Arr2 = this.f10550b;
                if (i4 >= c0191b6Arr2.length) {
                    break;
                }
                C0191b6 c0191b62 = c0191b6Arr2[i4];
                if (c0191b62 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0191b62);
                }
                i4++;
            }
        }
        if (!this.f10551c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f10551c);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
