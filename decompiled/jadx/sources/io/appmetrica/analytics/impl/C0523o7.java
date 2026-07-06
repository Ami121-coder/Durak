package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.o7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0523o7 extends MessageNano {

    /* renamed from: k, reason: collision with root package name */
    public static volatile C0523o7[] f11743k;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public double f11744b;

    /* renamed from: c, reason: collision with root package name */
    public double f11745c;

    /* renamed from: d, reason: collision with root package name */
    public int f11746d;

    /* renamed from: e, reason: collision with root package name */
    public int f11747e;

    /* renamed from: f, reason: collision with root package name */
    public int f11748f;

    /* renamed from: g, reason: collision with root package name */
    public int f11749g;

    /* renamed from: h, reason: collision with root package name */
    public long f11750h;

    /* renamed from: i, reason: collision with root package name */
    public String f11751i;

    /* renamed from: j, reason: collision with root package name */
    public String f11752j;

    public C0523o7() {
        a();
    }

    public static C0523o7 a(byte[] bArr) {
        return (C0523o7) MessageNano.mergeFrom(new C0523o7(), bArr);
    }

    public static C0523o7 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0523o7().mergeFrom(codedInputByteBufferNano);
    }

    public static C0523o7[] b() {
        if (f11743k == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11743k == null) {
                        f11743k = new C0523o7[0];
                    }
                } finally {
                }
            }
        }
        return f11743k;
    }

    public final C0523o7 a() {
        this.a = -1;
        this.f11744b = -1.0d;
        this.f11745c = -1.0d;
        this.f11746d = -1;
        this.f11747e = -1;
        this.f11748f = -1;
        this.f11749g = -1;
        this.f11750h = -1L;
        this.f11751i = "";
        this.f11752j = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0523o7 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 8:
                    int readInt32 = codedInputByteBufferNano.readInt32();
                    if (readInt32 != -1 && readInt32 != 0 && readInt32 != 1) {
                        break;
                    } else {
                        this.a = readInt32;
                        break;
                    }
                case 17:
                    this.f11744b = codedInputByteBufferNano.readDouble();
                    break;
                case 25:
                    this.f11745c = codedInputByteBufferNano.readDouble();
                    break;
                case 32:
                    this.f11746d = codedInputByteBufferNano.readInt32();
                    break;
                case 40:
                    this.f11747e = codedInputByteBufferNano.readInt32();
                    break;
                case 48:
                    this.f11748f = codedInputByteBufferNano.readInt32();
                    break;
                case 56:
                    this.f11749g = codedInputByteBufferNano.readInt32();
                    break;
                case 64:
                    this.f11750h = codedInputByteBufferNano.readInt64();
                    break;
                case 74:
                    this.f11751i = codedInputByteBufferNano.readString();
                    break;
                case 82:
                    this.f11752j = codedInputByteBufferNano.readString();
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
        if (Double.doubleToLongBits(this.f11744b) != Double.doubleToLongBits(-1.0d)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(2, this.f11744b);
        }
        if (Double.doubleToLongBits(this.f11745c) != Double.doubleToLongBits(-1.0d)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(3, this.f11745c);
        }
        int i5 = this.f11746d;
        if (i5 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i5);
        }
        int i6 = this.f11747e;
        if (i6 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i6);
        }
        int i7 = this.f11748f;
        if (i7 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i7);
        }
        int i8 = this.f11749g;
        if (i8 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i8);
        }
        long j2 = this.f11750h;
        if (j2 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(8, j2);
        }
        if (!this.f11751i.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(9, this.f11751i);
        }
        return !this.f11752j.equals("") ? computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(10, this.f11752j) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeInt32(1, i4);
        }
        if (Double.doubleToLongBits(this.f11744b) != Double.doubleToLongBits(-1.0d)) {
            codedOutputByteBufferNano.writeDouble(2, this.f11744b);
        }
        if (Double.doubleToLongBits(this.f11745c) != Double.doubleToLongBits(-1.0d)) {
            codedOutputByteBufferNano.writeDouble(3, this.f11745c);
        }
        int i5 = this.f11746d;
        if (i5 != -1) {
            codedOutputByteBufferNano.writeInt32(4, i5);
        }
        int i6 = this.f11747e;
        if (i6 != -1) {
            codedOutputByteBufferNano.writeInt32(5, i6);
        }
        int i7 = this.f11748f;
        if (i7 != -1) {
            codedOutputByteBufferNano.writeInt32(6, i7);
        }
        int i8 = this.f11749g;
        if (i8 != -1) {
            codedOutputByteBufferNano.writeInt32(7, i8);
        }
        long j2 = this.f11750h;
        if (j2 != -1) {
            codedOutputByteBufferNano.writeInt64(8, j2);
        }
        if (!this.f11751i.equals("")) {
            codedOutputByteBufferNano.writeString(9, this.f11751i);
        }
        if (!this.f11752j.equals("")) {
            codedOutputByteBufferNano.writeString(10, this.f11752j);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
