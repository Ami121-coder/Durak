package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.s, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0614s extends MessageNano {

    /* renamed from: l, reason: collision with root package name */
    public static final int f11919l = 0;

    /* renamed from: m, reason: collision with root package name */
    public static final int f11920m = 1;

    /* renamed from: n, reason: collision with root package name */
    public static final int f11921n = 2;

    /* renamed from: o, reason: collision with root package name */
    public static final int f11922o = 3;

    /* renamed from: p, reason: collision with root package name */
    public static final int f11923p = 4;

    /* renamed from: q, reason: collision with root package name */
    public static final int f11924q = 5;

    /* renamed from: r, reason: collision with root package name */
    public static final int f11925r = 6;

    /* renamed from: s, reason: collision with root package name */
    public static final int f11926s = 7;

    /* renamed from: t, reason: collision with root package name */
    public static volatile C0614s[] f11927t;

    /* renamed from: u, reason: collision with root package name */
    public static byte[] f11928u;

    /* renamed from: v, reason: collision with root package name */
    public static volatile boolean f11929v;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public r f11930b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f11931c;

    /* renamed from: d, reason: collision with root package name */
    public int f11932d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f11933e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f11934f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f11935g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f11936h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f11937i;

    /* renamed from: j, reason: collision with root package name */
    public byte[] f11938j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f11939k;

    public C0614s() {
        if (!f11929v) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (!f11929v) {
                        f11928u = InternalNano.bytesDefaultValue(Application.s("ﴋ"));
                        f11929v = true;
                    }
                } finally {
                }
            }
        }
        a();
    }

    public static C0614s a(byte[] bArr) {
        return (C0614s) MessageNano.mergeFrom(new C0614s(), bArr);
    }

    public static C0614s b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0614s().mergeFrom(codedInputByteBufferNano);
    }

    public static C0614s[] b() {
        if (f11927t == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11927t == null) {
                        f11927t = new C0614s[0];
                    }
                } finally {
                }
            }
        }
        return f11927t;
    }

    public final C0614s a() {
        this.a = (byte[]) f11928u.clone();
        this.f11930b = null;
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f11931c = bArr;
        this.f11932d = 0;
        this.f11933e = bArr;
        this.f11934f = bArr;
        this.f11935g = bArr;
        this.f11936h = bArr;
        this.f11937i = bArr;
        this.f11938j = bArr;
        this.f11939k = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0614s mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    this.a = codedInputByteBufferNano.readBytes();
                    break;
                case 18:
                    if (this.f11930b == null) {
                        this.f11930b = new r();
                    }
                    codedInputByteBufferNano.readMessage(this.f11930b);
                    break;
                case 26:
                    this.f11931c = codedInputByteBufferNano.readBytes();
                    break;
                case 32:
                    int readInt32 = codedInputByteBufferNano.readInt32();
                    switch (readInt32) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            this.f11932d = readInt32;
                            break;
                    }
                case 42:
                    this.f11933e = codedInputByteBufferNano.readBytes();
                    break;
                case 50:
                    this.f11934f = codedInputByteBufferNano.readBytes();
                    break;
                case 58:
                    this.f11935g = codedInputByteBufferNano.readBytes();
                    break;
                case 66:
                    this.f11936h = codedInputByteBufferNano.readBytes();
                    break;
                case 74:
                    this.f11937i = codedInputByteBufferNano.readBytes();
                    break;
                case 82:
                    this.f11938j = codedInputByteBufferNano.readBytes();
                    break;
                case 90:
                    this.f11939k = codedInputByteBufferNano.readBytes();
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
        if (!Arrays.equals(this.a, f11928u)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        r rVar = this.f11930b;
        if (rVar != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, rVar);
        }
        byte[] bArr = this.f11931c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(3, this.f11931c);
        }
        int i4 = this.f11932d;
        if (i4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i4);
        }
        if (!Arrays.equals(this.f11933e, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(5, this.f11933e);
        }
        if (!Arrays.equals(this.f11934f, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(6, this.f11934f);
        }
        if (!Arrays.equals(this.f11935g, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(7, this.f11935g);
        }
        if (!Arrays.equals(this.f11936h, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(8, this.f11936h);
        }
        if (!Arrays.equals(this.f11937i, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.f11937i);
        }
        if (!Arrays.equals(this.f11938j, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(10, this.f11938j);
        }
        return !Arrays.equals(this.f11939k, bArr2) ? computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(11, this.f11939k) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!Arrays.equals(this.a, f11928u)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        r rVar = this.f11930b;
        if (rVar != null) {
            codedOutputByteBufferNano.writeMessage(2, rVar);
        }
        byte[] bArr = this.f11931c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(3, this.f11931c);
        }
        int i4 = this.f11932d;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i4);
        }
        if (!Arrays.equals(this.f11933e, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f11933e);
        }
        if (!Arrays.equals(this.f11934f, bArr2)) {
            codedOutputByteBufferNano.writeBytes(6, this.f11934f);
        }
        if (!Arrays.equals(this.f11935g, bArr2)) {
            codedOutputByteBufferNano.writeBytes(7, this.f11935g);
        }
        if (!Arrays.equals(this.f11936h, bArr2)) {
            codedOutputByteBufferNano.writeBytes(8, this.f11936h);
        }
        if (!Arrays.equals(this.f11937i, bArr2)) {
            codedOutputByteBufferNano.writeBytes(9, this.f11937i);
        }
        if (!Arrays.equals(this.f11938j, bArr2)) {
            codedOutputByteBufferNano.writeBytes(10, this.f11938j);
        }
        if (!Arrays.equals(this.f11939k, bArr2)) {
            codedOutputByteBufferNano.writeBytes(11, this.f11939k);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
