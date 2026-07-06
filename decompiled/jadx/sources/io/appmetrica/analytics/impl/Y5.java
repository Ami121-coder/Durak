package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class Y5 extends MessageNano {

    /* renamed from: l, reason: collision with root package name */
    public static final int f10832l = 0;

    /* renamed from: m, reason: collision with root package name */
    public static final int f10833m = 1;

    /* renamed from: n, reason: collision with root package name */
    public static volatile Y5[] f10834n;

    /* renamed from: o, reason: collision with root package name */
    public static byte[] f10835o;

    /* renamed from: p, reason: collision with root package name */
    public static volatile boolean f10836p;
    public C0217c6 a;

    /* renamed from: b, reason: collision with root package name */
    public S5 f10837b;

    /* renamed from: c, reason: collision with root package name */
    public String f10838c;

    /* renamed from: d, reason: collision with root package name */
    public int f10839d;

    /* renamed from: e, reason: collision with root package name */
    public C0165a6[] f10840e;

    /* renamed from: f, reason: collision with root package name */
    public String f10841f;

    /* renamed from: g, reason: collision with root package name */
    public int f10842g;

    /* renamed from: h, reason: collision with root package name */
    public X5 f10843h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f10844i;

    /* renamed from: j, reason: collision with root package name */
    public byte[] f10845j;

    /* renamed from: k, reason: collision with root package name */
    public U5[] f10846k;

    public Y5() {
        if (!f10836p) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (!f10836p) {
                        f10835o = InternalNano.bytesDefaultValue(Application.s("徭"));
                        f10836p = true;
                    }
                } finally {
                }
            }
        }
        a();
    }

    public static Y5 a(byte[] bArr) {
        return (Y5) MessageNano.mergeFrom(new Y5(), bArr);
    }

    public static Y5 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Y5().mergeFrom(codedInputByteBufferNano);
    }

    public static Y5[] b() {
        if (f10834n == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10834n == null) {
                        f10834n = new Y5[0];
                    }
                } finally {
                }
            }
        }
        return f10834n;
    }

    public final Y5 a() {
        this.a = null;
        this.f10837b = null;
        this.f10838c = "";
        this.f10839d = -1;
        this.f10840e = C0165a6.b();
        this.f10841f = "";
        this.f10842g = 0;
        this.f10843h = null;
        this.f10844i = (byte[]) f10835o.clone();
        this.f10845j = WireFormatNano.EMPTY_BYTES;
        this.f10846k = U5.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Y5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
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
                    if (this.f10837b == null) {
                        this.f10837b = new S5();
                    }
                    codedInputByteBufferNano.readMessage(this.f10837b);
                    break;
                case 26:
                    this.f10838c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    int readInt32 = codedInputByteBufferNano.readInt32();
                    if (readInt32 != -1 && readInt32 != 0 && readInt32 != 1) {
                        break;
                    } else {
                        this.f10839d = readInt32;
                        break;
                    }
                case 42:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                    C0165a6[] c0165a6Arr = this.f10840e;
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
                    this.f10840e = c0165a6Arr2;
                    break;
                case 50:
                    this.f10841f = codedInputByteBufferNano.readString();
                    break;
                case 56:
                    int readInt322 = codedInputByteBufferNano.readInt32();
                    if (readInt322 != 0 && readInt322 != 1) {
                        break;
                    } else {
                        this.f10842g = readInt322;
                        break;
                    }
                case 66:
                    if (this.f10843h == null) {
                        this.f10843h = new X5();
                    }
                    codedInputByteBufferNano.readMessage(this.f10843h);
                    break;
                case 74:
                    this.f10844i = codedInputByteBufferNano.readBytes();
                    break;
                case 82:
                    this.f10845j = codedInputByteBufferNano.readBytes();
                    break;
                case 90:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 90);
                    U5[] u5Arr = this.f10846k;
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
                    this.f10846k = u5Arr2;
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
        S5 s5 = this.f10837b;
        if (s5 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, s5);
        }
        if (!this.f10838c.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f10838c);
        }
        int i4 = this.f10839d;
        if (i4 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
        }
        C0165a6[] c0165a6Arr = this.f10840e;
        int i5 = 0;
        if (c0165a6Arr != null && c0165a6Arr.length > 0) {
            int i6 = 0;
            while (true) {
                C0165a6[] c0165a6Arr2 = this.f10840e;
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
        if (!this.f10841f.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.f10841f);
        }
        int i7 = this.f10842g;
        if (i7 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i7);
        }
        X5 x5 = this.f10843h;
        if (x5 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(8, x5);
        }
        if (!Arrays.equals(this.f10844i, f10835o)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.f10844i);
        }
        if (!Arrays.equals(this.f10845j, WireFormatNano.EMPTY_BYTES)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(10, this.f10845j);
        }
        U5[] u5Arr = this.f10846k;
        if (u5Arr != null && u5Arr.length > 0) {
            while (true) {
                U5[] u5Arr2 = this.f10846k;
                if (i5 >= u5Arr2.length) {
                    break;
                }
                U5 u5 = u5Arr2[i5];
                if (u5 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(11, u5) + computeSerializedSize;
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
        S5 s5 = this.f10837b;
        if (s5 != null) {
            codedOutputByteBufferNano.writeMessage(2, s5);
        }
        if (!this.f10838c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f10838c);
        }
        int i4 = this.f10839d;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeInt32(4, i4);
        }
        C0165a6[] c0165a6Arr = this.f10840e;
        int i5 = 0;
        if (c0165a6Arr != null && c0165a6Arr.length > 0) {
            int i6 = 0;
            while (true) {
                C0165a6[] c0165a6Arr2 = this.f10840e;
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
        if (!this.f10841f.equals("")) {
            codedOutputByteBufferNano.writeString(6, this.f10841f);
        }
        int i7 = this.f10842g;
        if (i7 != 0) {
            codedOutputByteBufferNano.writeInt32(7, i7);
        }
        X5 x5 = this.f10843h;
        if (x5 != null) {
            codedOutputByteBufferNano.writeMessage(8, x5);
        }
        if (!Arrays.equals(this.f10844i, f10835o)) {
            codedOutputByteBufferNano.writeBytes(9, this.f10844i);
        }
        if (!Arrays.equals(this.f10845j, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(10, this.f10845j);
        }
        U5[] u5Arr = this.f10846k;
        if (u5Arr != null && u5Arr.length > 0) {
            while (true) {
                U5[] u5Arr2 = this.f10846k;
                if (i5 >= u5Arr2.length) {
                    break;
                }
                U5 u5 = u5Arr2[i5];
                if (u5 != null) {
                    codedOutputByteBufferNano.writeMessage(11, u5);
                }
                i5++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
