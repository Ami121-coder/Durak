package io.appmetrica.analytics.impl;

import com.badlogic.gdx.Input;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.c9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0220c9 extends MessageNano {

    /* renamed from: n, reason: collision with root package name */
    public static volatile C0220c9[] f11030n;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public String f11031b;

    /* renamed from: c, reason: collision with root package name */
    public String f11032c;

    /* renamed from: d, reason: collision with root package name */
    public int f11033d;

    /* renamed from: e, reason: collision with root package name */
    public String f11034e;

    /* renamed from: f, reason: collision with root package name */
    public String f11035f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11036g;

    /* renamed from: h, reason: collision with root package name */
    public int f11037h;

    /* renamed from: i, reason: collision with root package name */
    public String f11038i;

    /* renamed from: j, reason: collision with root package name */
    public String f11039j;

    /* renamed from: k, reason: collision with root package name */
    public int f11040k;

    /* renamed from: l, reason: collision with root package name */
    public C0194b9[] f11041l;

    /* renamed from: m, reason: collision with root package name */
    public String f11042m;

    public C0220c9() {
        a();
    }

    public static C0220c9 a(byte[] bArr) {
        return (C0220c9) MessageNano.mergeFrom(new C0220c9(), bArr);
    }

    public static C0220c9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0220c9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0220c9[] b() {
        if (f11030n == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11030n == null) {
                        f11030n = new C0220c9[0];
                    }
                } finally {
                }
            }
        }
        return f11030n;
    }

    public final C0220c9 a() {
        this.a = "";
        this.f11031b = "";
        this.f11032c = "";
        this.f11033d = 0;
        this.f11034e = "";
        this.f11035f = "";
        this.f11036g = false;
        this.f11037h = 0;
        this.f11038i = "";
        this.f11039j = "";
        this.f11040k = 0;
        this.f11041l = C0194b9.b();
        this.f11042m = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0220c9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    this.a = codedInputByteBufferNano.readString();
                    break;
                case 18:
                    this.f11031b = codedInputByteBufferNano.readString();
                    break;
                case 34:
                    this.f11032c = codedInputByteBufferNano.readString();
                    break;
                case 40:
                    this.f11033d = codedInputByteBufferNano.readUInt32();
                    break;
                case 82:
                    this.f11034e = codedInputByteBufferNano.readString();
                    break;
                case 122:
                    this.f11035f = codedInputByteBufferNano.readString();
                    break;
                case Input.Keys.F6 /* 136 */:
                    this.f11036g = codedInputByteBufferNano.readBool();
                    break;
                case Input.Keys.NUMPAD_0 /* 144 */:
                    this.f11037h = codedInputByteBufferNano.readUInt32();
                    break;
                case Input.Keys.NUMPAD_DIVIDE /* 154 */:
                    this.f11038i = codedInputByteBufferNano.readString();
                    break;
                case 170:
                    this.f11039j = codedInputByteBufferNano.readString();
                    break;
                case 176:
                    this.f11040k = codedInputByteBufferNano.readUInt32();
                    break;
                case Input.Keys.F16 /* 186 */:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, Input.Keys.F16);
                    C0194b9[] c0194b9Arr = this.f11041l;
                    int length = c0194b9Arr == null ? 0 : c0194b9Arr.length;
                    int i4 = repeatedFieldArrayLength + length;
                    C0194b9[] c0194b9Arr2 = new C0194b9[i4];
                    if (length != 0) {
                        System.arraycopy(c0194b9Arr, 0, c0194b9Arr2, 0, length);
                    }
                    while (length < i4 - 1) {
                        C0194b9 c0194b9 = new C0194b9();
                        c0194b9Arr2[length] = c0194b9;
                        codedInputByteBufferNano.readMessage(c0194b9);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    C0194b9 c0194b92 = new C0194b9();
                    c0194b9Arr2[length] = c0194b92;
                    codedInputByteBufferNano.readMessage(c0194b92);
                    this.f11041l = c0194b9Arr2;
                    break;
                case Input.Keys.F24 /* 194 */:
                    this.f11042m = codedInputByteBufferNano.readString();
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
        if (!this.a.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.a);
        }
        if (!this.f11031b.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f11031b);
        }
        if (!this.f11032c.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.f11032c);
        }
        int i4 = this.f11033d;
        if (i4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(5, i4);
        }
        if (!this.f11034e.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(10, this.f11034e);
        }
        if (!this.f11035f.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(15, this.f11035f);
        }
        boolean z4 = this.f11036g;
        if (z4) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(17, z4);
        }
        int i5 = this.f11037h;
        if (i5 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(18, i5);
        }
        if (!this.f11038i.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(19, this.f11038i);
        }
        if (!this.f11039j.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(21, this.f11039j);
        }
        int i6 = this.f11040k;
        if (i6 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(22, i6);
        }
        C0194b9[] c0194b9Arr = this.f11041l;
        if (c0194b9Arr != null && c0194b9Arr.length > 0) {
            int i7 = 0;
            while (true) {
                C0194b9[] c0194b9Arr2 = this.f11041l;
                if (i7 >= c0194b9Arr2.length) {
                    break;
                }
                C0194b9 c0194b9 = c0194b9Arr2[i7];
                if (c0194b9 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(23, c0194b9) + computeSerializedSize;
                }
                i7++;
            }
        }
        return !this.f11042m.equals("") ? computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(24, this.f11042m) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        if (!this.f11031b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f11031b);
        }
        if (!this.f11032c.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f11032c);
        }
        int i4 = this.f11033d;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i4);
        }
        if (!this.f11034e.equals("")) {
            codedOutputByteBufferNano.writeString(10, this.f11034e);
        }
        if (!this.f11035f.equals("")) {
            codedOutputByteBufferNano.writeString(15, this.f11035f);
        }
        boolean z4 = this.f11036g;
        if (z4) {
            codedOutputByteBufferNano.writeBool(17, z4);
        }
        int i5 = this.f11037h;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeUInt32(18, i5);
        }
        if (!this.f11038i.equals("")) {
            codedOutputByteBufferNano.writeString(19, this.f11038i);
        }
        if (!this.f11039j.equals("")) {
            codedOutputByteBufferNano.writeString(21, this.f11039j);
        }
        int i6 = this.f11040k;
        if (i6 != 0) {
            codedOutputByteBufferNano.writeUInt32(22, i6);
        }
        C0194b9[] c0194b9Arr = this.f11041l;
        if (c0194b9Arr != null && c0194b9Arr.length > 0) {
            int i7 = 0;
            while (true) {
                C0194b9[] c0194b9Arr2 = this.f11041l;
                if (i7 >= c0194b9Arr2.length) {
                    break;
                }
                C0194b9 c0194b9 = c0194b9Arr2[i7];
                if (c0194b9 != null) {
                    codedOutputByteBufferNano.writeMessage(23, c0194b9);
                }
                i7++;
            }
        }
        if (!this.f11042m.equals("")) {
            codedOutputByteBufferNano.writeString(24, this.f11042m);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
