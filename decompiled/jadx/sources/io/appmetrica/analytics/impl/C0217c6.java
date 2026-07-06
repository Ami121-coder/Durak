package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.c6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0217c6 extends MessageNano {

    /* renamed from: f, reason: collision with root package name */
    public static volatile C0217c6[] f11024f;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public String f11025b;

    /* renamed from: c, reason: collision with root package name */
    public C0165a6[] f11026c;

    /* renamed from: d, reason: collision with root package name */
    public C0217c6 f11027d;

    /* renamed from: e, reason: collision with root package name */
    public C0217c6[] f11028e;

    public C0217c6() {
        a();
    }

    public static C0217c6 a(byte[] bArr) {
        return (C0217c6) MessageNano.mergeFrom(new C0217c6(), bArr);
    }

    public static C0217c6 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0217c6().mergeFrom(codedInputByteBufferNano);
    }

    public static C0217c6[] b() {
        if (f11024f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11024f == null) {
                        f11024f = new C0217c6[0];
                    }
                } finally {
                }
            }
        }
        return f11024f;
    }

    public final C0217c6 a() {
        this.a = "";
        this.f11025b = "";
        this.f11026c = C0165a6.b();
        this.f11027d = null;
        this.f11028e = b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0217c6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 18) {
                this.f11025b = codedInputByteBufferNano.readString();
            } else if (readTag == 26) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C0165a6[] c0165a6Arr = this.f11026c;
                int length = c0165a6Arr == null ? 0 : c0165a6Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0165a6[] c0165a6Arr2 = new C0165a6[i4];
                if (length != 0) {
                    System.arraycopy(c0165a6Arr, 0, c0165a6Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0165a6 c0165a6 = new C0165a6();
                    c0165a6Arr2[length] = c0165a6;
                    codedInputByteBufferNano.readMessage(c0165a6);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0165a6 c0165a62 = new C0165a6();
                c0165a6Arr2[length] = c0165a62;
                codedInputByteBufferNano.readMessage(c0165a62);
                this.f11026c = c0165a6Arr2;
            } else if (readTag == 34) {
                if (this.f11027d == null) {
                    this.f11027d = new C0217c6();
                }
                codedInputByteBufferNano.readMessage(this.f11027d);
            } else if (readTag == 42) {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                C0217c6[] c0217c6Arr = this.f11028e;
                int length2 = c0217c6Arr == null ? 0 : c0217c6Arr.length;
                int i5 = repeatedFieldArrayLength2 + length2;
                C0217c6[] c0217c6Arr2 = new C0217c6[i5];
                if (length2 != 0) {
                    System.arraycopy(c0217c6Arr, 0, c0217c6Arr2, 0, length2);
                }
                while (length2 < i5 - 1) {
                    C0217c6 c0217c6 = new C0217c6();
                    c0217c6Arr2[length2] = c0217c6;
                    codedInputByteBufferNano.readMessage(c0217c6);
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                C0217c6 c0217c62 = new C0217c6();
                c0217c6Arr2[length2] = c0217c62;
                codedInputByteBufferNano.readMessage(c0217c62);
                this.f11028e = c0217c6Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeStringSize = CodedOutputByteBufferNano.computeStringSize(1, this.a) + super.computeSerializedSize();
        if (!this.f11025b.equals("")) {
            computeStringSize += CodedOutputByteBufferNano.computeStringSize(2, this.f11025b);
        }
        C0165a6[] c0165a6Arr = this.f11026c;
        int i4 = 0;
        if (c0165a6Arr != null && c0165a6Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C0165a6[] c0165a6Arr2 = this.f11026c;
                if (i5 >= c0165a6Arr2.length) {
                    break;
                }
                C0165a6 c0165a6 = c0165a6Arr2[i5];
                if (c0165a6 != null) {
                    computeStringSize = CodedOutputByteBufferNano.computeMessageSize(3, c0165a6) + computeStringSize;
                }
                i5++;
            }
        }
        C0217c6 c0217c6 = this.f11027d;
        if (c0217c6 != null) {
            computeStringSize += CodedOutputByteBufferNano.computeMessageSize(4, c0217c6);
        }
        C0217c6[] c0217c6Arr = this.f11028e;
        if (c0217c6Arr != null && c0217c6Arr.length > 0) {
            while (true) {
                C0217c6[] c0217c6Arr2 = this.f11028e;
                if (i4 >= c0217c6Arr2.length) {
                    break;
                }
                C0217c6 c0217c62 = c0217c6Arr2[i4];
                if (c0217c62 != null) {
                    computeStringSize = CodedOutputByteBufferNano.computeMessageSize(5, c0217c62) + computeStringSize;
                }
                i4++;
            }
        }
        return computeStringSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeString(1, this.a);
        if (!this.f11025b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f11025b);
        }
        C0165a6[] c0165a6Arr = this.f11026c;
        int i4 = 0;
        if (c0165a6Arr != null && c0165a6Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C0165a6[] c0165a6Arr2 = this.f11026c;
                if (i5 >= c0165a6Arr2.length) {
                    break;
                }
                C0165a6 c0165a6 = c0165a6Arr2[i5];
                if (c0165a6 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c0165a6);
                }
                i5++;
            }
        }
        C0217c6 c0217c6 = this.f11027d;
        if (c0217c6 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0217c6);
        }
        C0217c6[] c0217c6Arr = this.f11028e;
        if (c0217c6Arr != null && c0217c6Arr.length > 0) {
            while (true) {
                C0217c6[] c0217c6Arr2 = this.f11028e;
                if (i4 >= c0217c6Arr2.length) {
                    break;
                }
                C0217c6 c0217c62 = c0217c6Arr2[i4];
                if (c0217c62 != null) {
                    codedOutputByteBufferNano.writeMessage(5, c0217c62);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
