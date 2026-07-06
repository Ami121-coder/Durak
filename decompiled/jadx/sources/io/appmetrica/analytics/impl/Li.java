package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class Li extends MessageNano {

    /* renamed from: l, reason: collision with root package name */
    public static final int f10318l = 0;

    /* renamed from: m, reason: collision with root package name */
    public static final int f10319m = 1;

    /* renamed from: n, reason: collision with root package name */
    public static final int f10320n = 2;

    /* renamed from: o, reason: collision with root package name */
    public static final int f10321o = 1;

    /* renamed from: p, reason: collision with root package name */
    public static final int f10322p = 2;

    /* renamed from: q, reason: collision with root package name */
    public static volatile Li[] f10323q;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f10324b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f10325c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f10326d;

    /* renamed from: e, reason: collision with root package name */
    public Gi f10327e;

    /* renamed from: f, reason: collision with root package name */
    public long f10328f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10329g;

    /* renamed from: h, reason: collision with root package name */
    public int f10330h;

    /* renamed from: i, reason: collision with root package name */
    public int f10331i;

    /* renamed from: j, reason: collision with root package name */
    public Ki f10332j;

    /* renamed from: k, reason: collision with root package name */
    public Ji f10333k;

    public Li() {
        a();
    }

    public static Li a(byte[] bArr) {
        return (Li) MessageNano.mergeFrom(new Li(), bArr);
    }

    public static Li b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Li().mergeFrom(codedInputByteBufferNano);
    }

    public static Li[] b() {
        if (f10323q == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10323q == null) {
                        f10323q = new Li[0];
                    }
                } finally {
                }
            }
        }
        return f10323q;
    }

    public final Li a() {
        this.a = 1;
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f10324b = bArr;
        this.f10325c = bArr;
        this.f10326d = bArr;
        this.f10327e = null;
        this.f10328f = 0L;
        this.f10329g = false;
        this.f10330h = 0;
        this.f10331i = 1;
        this.f10332j = null;
        this.f10333k = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Li mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 8:
                    this.a = codedInputByteBufferNano.readUInt32();
                    break;
                case 26:
                    this.f10324b = codedInputByteBufferNano.readBytes();
                    break;
                case 34:
                    this.f10325c = codedInputByteBufferNano.readBytes();
                    break;
                case 42:
                    this.f10326d = codedInputByteBufferNano.readBytes();
                    break;
                case 50:
                    if (this.f10327e == null) {
                        this.f10327e = new Gi();
                    }
                    codedInputByteBufferNano.readMessage(this.f10327e);
                    break;
                case 56:
                    this.f10328f = codedInputByteBufferNano.readInt64();
                    break;
                case 64:
                    this.f10329g = codedInputByteBufferNano.readBool();
                    break;
                case 72:
                    int readInt32 = codedInputByteBufferNano.readInt32();
                    if (readInt32 != 0 && readInt32 != 1 && readInt32 != 2) {
                        break;
                    } else {
                        this.f10330h = readInt32;
                        break;
                    }
                case 80:
                    int readInt322 = codedInputByteBufferNano.readInt32();
                    if (readInt322 != 1 && readInt322 != 2) {
                        break;
                    } else {
                        this.f10331i = readInt322;
                        break;
                    }
                case 90:
                    if (this.f10332j == null) {
                        this.f10332j = new Ki();
                    }
                    codedInputByteBufferNano.readMessage(this.f10332j);
                    break;
                case 98:
                    if (this.f10333k == null) {
                        this.f10333k = new Ji();
                    }
                    codedInputByteBufferNano.readMessage(this.f10333k);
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
        if (i4 != 1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i4);
        }
        int computeBytesSize = CodedOutputByteBufferNano.computeBytesSize(3, this.f10324b) + computeSerializedSize;
        byte[] bArr = this.f10325c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            computeBytesSize += CodedOutputByteBufferNano.computeBytesSize(4, this.f10325c);
        }
        if (!Arrays.equals(this.f10326d, bArr2)) {
            computeBytesSize += CodedOutputByteBufferNano.computeBytesSize(5, this.f10326d);
        }
        Gi gi = this.f10327e;
        if (gi != null) {
            computeBytesSize += CodedOutputByteBufferNano.computeMessageSize(6, gi);
        }
        long j2 = this.f10328f;
        if (j2 != 0) {
            computeBytesSize += CodedOutputByteBufferNano.computeInt64Size(7, j2);
        }
        boolean z4 = this.f10329g;
        if (z4) {
            computeBytesSize += CodedOutputByteBufferNano.computeBoolSize(8, z4);
        }
        int i5 = this.f10330h;
        if (i5 != 0) {
            computeBytesSize += CodedOutputByteBufferNano.computeInt32Size(9, i5);
        }
        int i6 = this.f10331i;
        if (i6 != 1) {
            computeBytesSize += CodedOutputByteBufferNano.computeInt32Size(10, i6);
        }
        Ki ki = this.f10332j;
        if (ki != null) {
            computeBytesSize += CodedOutputByteBufferNano.computeMessageSize(11, ki);
        }
        Ji ji = this.f10333k;
        return ji != null ? computeBytesSize + CodedOutputByteBufferNano.computeMessageSize(12, ji) : computeBytesSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 1) {
            codedOutputByteBufferNano.writeUInt32(1, i4);
        }
        codedOutputByteBufferNano.writeBytes(3, this.f10324b);
        byte[] bArr = this.f10325c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(4, this.f10325c);
        }
        if (!Arrays.equals(this.f10326d, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f10326d);
        }
        Gi gi = this.f10327e;
        if (gi != null) {
            codedOutputByteBufferNano.writeMessage(6, gi);
        }
        long j2 = this.f10328f;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeInt64(7, j2);
        }
        boolean z4 = this.f10329g;
        if (z4) {
            codedOutputByteBufferNano.writeBool(8, z4);
        }
        int i5 = this.f10330h;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeInt32(9, i5);
        }
        int i6 = this.f10331i;
        if (i6 != 1) {
            codedOutputByteBufferNano.writeInt32(10, i6);
        }
        Ki ki = this.f10332j;
        if (ki != null) {
            codedOutputByteBufferNano.writeMessage(11, ki);
        }
        Ji ji = this.f10333k;
        if (ji != null) {
            codedOutputByteBufferNano.writeMessage(12, ji);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
