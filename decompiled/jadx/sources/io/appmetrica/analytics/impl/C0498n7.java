package io.appmetrica.analytics.impl;

import com.badlogic.gdx.Input;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.n7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0498n7 extends MessageNano {

    /* renamed from: s, reason: collision with root package name */
    public static volatile C0498n7[] f11693s;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public String f11694b;

    /* renamed from: c, reason: collision with root package name */
    public String f11695c;

    /* renamed from: d, reason: collision with root package name */
    public long f11696d;

    /* renamed from: e, reason: collision with root package name */
    public C0523o7 f11697e;

    /* renamed from: f, reason: collision with root package name */
    public String f11698f;

    /* renamed from: g, reason: collision with root package name */
    public String f11699g;

    /* renamed from: h, reason: collision with root package name */
    public long f11700h;

    /* renamed from: i, reason: collision with root package name */
    public int f11701i;

    /* renamed from: j, reason: collision with root package name */
    public int f11702j;

    /* renamed from: k, reason: collision with root package name */
    public String f11703k;

    /* renamed from: l, reason: collision with root package name */
    public int f11704l;

    /* renamed from: m, reason: collision with root package name */
    public String f11705m;

    /* renamed from: n, reason: collision with root package name */
    public int f11706n;

    /* renamed from: o, reason: collision with root package name */
    public int f11707o;

    /* renamed from: p, reason: collision with root package name */
    public int f11708p;

    /* renamed from: q, reason: collision with root package name */
    public int f11709q;

    /* renamed from: r, reason: collision with root package name */
    public byte[] f11710r;

    public C0498n7() {
        a();
    }

    public static C0498n7 a(byte[] bArr) {
        return (C0498n7) MessageNano.mergeFrom(new C0498n7(), bArr);
    }

    public static C0498n7 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0498n7().mergeFrom(codedInputByteBufferNano);
    }

    public static C0498n7[] b() {
        if (f11693s == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11693s == null) {
                        f11693s = new C0498n7[0];
                    }
                } finally {
                }
            }
        }
        return f11693s;
    }

    public final C0498n7 a() {
        this.a = -1;
        this.f11694b = "";
        this.f11695c = "";
        this.f11696d = -1L;
        this.f11697e = null;
        this.f11698f = "";
        this.f11699g = "";
        this.f11700h = -1L;
        this.f11701i = -1;
        this.f11702j = -1;
        this.f11703k = "";
        this.f11704l = -1;
        this.f11705m = "";
        this.f11706n = -1;
        this.f11707o = -1;
        this.f11708p = -1;
        this.f11709q = -1;
        this.f11710r = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0498n7 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 8:
                    this.a = codedInputByteBufferNano.readInt32();
                    break;
                case 18:
                    this.f11694b = codedInputByteBufferNano.readString();
                    break;
                case 26:
                    this.f11695c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    this.f11696d = codedInputByteBufferNano.readInt64();
                    break;
                case 42:
                    if (this.f11697e == null) {
                        this.f11697e = new C0523o7();
                    }
                    codedInputByteBufferNano.readMessage(this.f11697e);
                    break;
                case 50:
                    this.f11698f = codedInputByteBufferNano.readString();
                    break;
                case 58:
                    this.f11699g = codedInputByteBufferNano.readString();
                    break;
                case 64:
                    this.f11700h = codedInputByteBufferNano.readInt64();
                    break;
                case 72:
                    this.f11701i = codedInputByteBufferNano.readInt32();
                    break;
                case 80:
                    this.f11702j = codedInputByteBufferNano.readInt32();
                    break;
                case 90:
                    this.f11703k = codedInputByteBufferNano.readString();
                    break;
                case 96:
                    this.f11704l = codedInputByteBufferNano.readInt32();
                    break;
                case 106:
                    this.f11705m = codedInputByteBufferNano.readString();
                    break;
                case 112:
                    this.f11706n = codedInputByteBufferNano.readInt32();
                    break;
                case 120:
                    this.f11707o = codedInputByteBufferNano.readInt32();
                    break;
                case 128:
                    int readInt32 = codedInputByteBufferNano.readInt32();
                    if (readInt32 != -1 && readInt32 != 0 && readInt32 != 1) {
                        break;
                    } else {
                        this.f11708p = readInt32;
                        break;
                    }
                case Input.Keys.F6 /* 136 */:
                    this.f11709q = codedInputByteBufferNano.readInt32();
                    break;
                case Input.Keys.NUMPAD_2 /* 146 */:
                    this.f11710r = codedInputByteBufferNano.readBytes();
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
        int i4 = this.a;
        if (i4 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i4);
        }
        if (!this.f11694b.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f11694b);
        }
        if (!this.f11695c.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f11695c);
        }
        long j2 = this.f11696d;
        if (j2 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, j2);
        }
        C0523o7 c0523o7 = this.f11697e;
        if (c0523o7 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c0523o7);
        }
        if (!this.f11698f.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.f11698f);
        }
        if (!this.f11699g.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, this.f11699g);
        }
        long j4 = this.f11700h;
        if (j4 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(8, j4);
        }
        int i5 = this.f11701i;
        if (i5 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(9, i5);
        }
        int i6 = this.f11702j;
        if (i6 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, i6);
        }
        if (!this.f11703k.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(11, this.f11703k);
        }
        int i7 = this.f11704l;
        if (i7 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(12, i7);
        }
        if (!this.f11705m.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(13, this.f11705m);
        }
        int i8 = this.f11706n;
        if (i8 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(14, i8);
        }
        int i9 = this.f11707o;
        if (i9 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(15, i9);
        }
        int i10 = this.f11708p;
        if (i10 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(16, i10);
        }
        int i11 = this.f11709q;
        if (i11 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(17, i11);
        }
        return !Arrays.equals(this.f11710r, WireFormatNano.EMPTY_BYTES) ? computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(18, this.f11710r) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeInt32(1, i4);
        }
        if (!this.f11694b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f11694b);
        }
        if (!this.f11695c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f11695c);
        }
        long j2 = this.f11696d;
        if (j2 != -1) {
            codedOutputByteBufferNano.writeInt64(4, j2);
        }
        C0523o7 c0523o7 = this.f11697e;
        if (c0523o7 != null) {
            codedOutputByteBufferNano.writeMessage(5, c0523o7);
        }
        if (!this.f11698f.equals("")) {
            codedOutputByteBufferNano.writeString(6, this.f11698f);
        }
        if (!this.f11699g.equals("")) {
            codedOutputByteBufferNano.writeString(7, this.f11699g);
        }
        long j4 = this.f11700h;
        if (j4 != -1) {
            codedOutputByteBufferNano.writeInt64(8, j4);
        }
        int i5 = this.f11701i;
        if (i5 != -1) {
            codedOutputByteBufferNano.writeInt32(9, i5);
        }
        int i6 = this.f11702j;
        if (i6 != -1) {
            codedOutputByteBufferNano.writeInt32(10, i6);
        }
        if (!this.f11703k.equals("")) {
            codedOutputByteBufferNano.writeString(11, this.f11703k);
        }
        int i7 = this.f11704l;
        if (i7 != -1) {
            codedOutputByteBufferNano.writeInt32(12, i7);
        }
        if (!this.f11705m.equals("")) {
            codedOutputByteBufferNano.writeString(13, this.f11705m);
        }
        int i8 = this.f11706n;
        if (i8 != -1) {
            codedOutputByteBufferNano.writeInt32(14, i8);
        }
        int i9 = this.f11707o;
        if (i9 != -1) {
            codedOutputByteBufferNano.writeInt32(15, i9);
        }
        int i10 = this.f11708p;
        if (i10 != -1) {
            codedOutputByteBufferNano.writeInt32(16, i10);
        }
        int i11 = this.f11709q;
        if (i11 != -1) {
            codedOutputByteBufferNano.writeInt32(17, i11);
        }
        if (!Arrays.equals(this.f11710r, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(18, this.f11710r);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
