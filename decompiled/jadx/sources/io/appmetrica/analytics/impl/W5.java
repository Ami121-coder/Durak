package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class W5 extends MessageNano {

    /* renamed from: k, reason: collision with root package name */
    public static final int f10750k = 0;

    /* renamed from: l, reason: collision with root package name */
    public static final int f10751l = 1;

    /* renamed from: m, reason: collision with root package name */
    public static volatile W5[] f10752m;

    /* renamed from: n, reason: collision with root package name */
    public static byte[] f10753n;

    /* renamed from: o, reason: collision with root package name */
    public static volatile boolean f10754o;
    public C0217c6 a;

    /* renamed from: b, reason: collision with root package name */
    public S5 f10755b;

    /* renamed from: c, reason: collision with root package name */
    public String f10756c;

    /* renamed from: d, reason: collision with root package name */
    public int f10757d;

    /* renamed from: e, reason: collision with root package name */
    public C0165a6[] f10758e;

    /* renamed from: f, reason: collision with root package name */
    public int f10759f;

    /* renamed from: g, reason: collision with root package name */
    public V5 f10760g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f10761h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f10762i;

    /* renamed from: j, reason: collision with root package name */
    public U5[] f10763j;

    public W5() {
        if (!f10754o) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (!f10754o) {
                        f10753n = InternalNano.bytesDefaultValue(Application.s("晴"));
                        f10754o = true;
                    }
                } finally {
                }
            }
        }
        a();
    }

    public static W5 a(byte[] bArr) {
        return (W5) MessageNano.mergeFrom(new W5(), bArr);
    }

    public static W5 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new W5().mergeFrom(codedInputByteBufferNano);
    }

    public static W5[] b() {
        if (f10752m == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10752m == null) {
                        f10752m = new W5[0];
                    }
                } finally {
                }
            }
        }
        return f10752m;
    }

    public final W5 a() {
        this.a = null;
        this.f10755b = null;
        this.f10756c = "";
        this.f10757d = -1;
        this.f10758e = C0165a6.b();
        this.f10759f = 0;
        this.f10760g = null;
        this.f10761h = (byte[]) f10753n.clone();
        this.f10762i = WireFormatNano.EMPTY_BYTES;
        this.f10763j = U5.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final W5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    if (this.a == null) {
                        this.a = new C0217c6();
                    }
                    codedInputByteBufferNano.readMessage(this.a);
                    break;
                case 18:
                    if (this.f10755b == null) {
                        this.f10755b = new S5();
                    }
                    codedInputByteBufferNano.readMessage(this.f10755b);
                    break;
                case 26:
                    this.f10756c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    int readInt32 = codedInputByteBufferNano.readInt32();
                    if (readInt32 != -1 && readInt32 != 0 && readInt32 != 1) {
                        break;
                    } else {
                        this.f10757d = readInt32;
                        break;
                    }
                case 42:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                    C0165a6[] c0165a6Arr = this.f10758e;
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
                    this.f10758e = c0165a6Arr2;
                    break;
                case 48:
                    int readInt322 = codedInputByteBufferNano.readInt32();
                    if (readInt322 != 0 && readInt322 != 1) {
                        break;
                    } else {
                        this.f10759f = readInt322;
                        break;
                    }
                case 58:
                    if (this.f10760g == null) {
                        this.f10760g = new V5();
                    }
                    codedInputByteBufferNano.readMessage(this.f10760g);
                    break;
                case 66:
                    this.f10761h = codedInputByteBufferNano.readBytes();
                    break;
                case 74:
                    this.f10762i = codedInputByteBufferNano.readBytes();
                    break;
                case 82:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 82);
                    U5[] u5Arr = this.f10763j;
                    int length2 = u5Arr == null ? 0 : u5Arr.length;
                    int i5 = repeatedFieldArrayLength2 + length2;
                    U5[] u5Arr2 = new U5[i5];
                    if (length2 != 0) {
                        System.arraycopy(u5Arr, 0, u5Arr2, 0, length2);
                    }
                    while (length2 < i5 - 1) {
                        U5 u5 = new U5();
                        u5Arr2[length2] = u5;
                        codedInputByteBufferNano.readMessage(u5);
                        codedInputByteBufferNano.readTag();
                        length2++;
                    }
                    U5 u52 = new U5();
                    u5Arr2[length2] = u52;
                    codedInputByteBufferNano.readMessage(u52);
                    this.f10763j = u5Arr2;
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                    break;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0217c6 c0217c6 = this.a;
        if (c0217c6 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0217c6);
        }
        S5 s5 = this.f10755b;
        if (s5 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, s5);
        }
        if (!this.f10756c.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f10756c);
        }
        int i4 = this.f10757d;
        if (i4 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
        }
        C0165a6[] c0165a6Arr = this.f10758e;
        int i5 = 0;
        if (c0165a6Arr != null && c0165a6Arr.length > 0) {
            int i6 = 0;
            while (true) {
                C0165a6[] c0165a6Arr2 = this.f10758e;
                if (i6 >= c0165a6Arr2.length) {
                    break;
                }
                C0165a6 c0165a6 = c0165a6Arr2[i6];
                if (c0165a6 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(5, c0165a6) + computeSerializedSize;
                }
                i6++;
            }
        }
        int i7 = this.f10759f;
        if (i7 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i7);
        }
        V5 v5 = this.f10760g;
        if (v5 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, v5);
        }
        if (!Arrays.equals(this.f10761h, f10753n)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(8, this.f10761h);
        }
        if (!Arrays.equals(this.f10762i, WireFormatNano.EMPTY_BYTES)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.f10762i);
        }
        U5[] u5Arr = this.f10763j;
        if (u5Arr != null && u5Arr.length > 0) {
            while (true) {
                U5[] u5Arr2 = this.f10763j;
                if (i5 >= u5Arr2.length) {
                    break;
                }
                U5 u5 = u5Arr2[i5];
                if (u5 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(10, u5) + computeSerializedSize;
                }
                i5++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0217c6 c0217c6 = this.a;
        if (c0217c6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0217c6);
        }
        S5 s5 = this.f10755b;
        if (s5 != null) {
            codedOutputByteBufferNano.writeMessage(2, s5);
        }
        if (!this.f10756c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f10756c);
        }
        int i4 = this.f10757d;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeInt32(4, i4);
        }
        C0165a6[] c0165a6Arr = this.f10758e;
        int i5 = 0;
        if (c0165a6Arr != null && c0165a6Arr.length > 0) {
            int i6 = 0;
            while (true) {
                C0165a6[] c0165a6Arr2 = this.f10758e;
                if (i6 >= c0165a6Arr2.length) {
                    break;
                }
                C0165a6 c0165a6 = c0165a6Arr2[i6];
                if (c0165a6 != null) {
                    codedOutputByteBufferNano.writeMessage(5, c0165a6);
                }
                i6++;
            }
        }
        int i7 = this.f10759f;
        if (i7 != 0) {
            codedOutputByteBufferNano.writeInt32(6, i7);
        }
        V5 v5 = this.f10760g;
        if (v5 != null) {
            codedOutputByteBufferNano.writeMessage(7, v5);
        }
        if (!Arrays.equals(this.f10761h, f10753n)) {
            codedOutputByteBufferNano.writeBytes(8, this.f10761h);
        }
        if (!Arrays.equals(this.f10762i, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(9, this.f10762i);
        }
        U5[] u5Arr = this.f10763j;
        if (u5Arr != null && u5Arr.length > 0) {
            while (true) {
                U5[] u5Arr2 = this.f10763j;
                if (i5 >= u5Arr2.length) {
                    break;
                }
                U5 u5 = u5Arr2[i5];
                if (u5 != null) {
                    codedOutputByteBufferNano.writeMessage(10, u5);
                }
                i5++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
