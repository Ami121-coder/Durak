package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class z extends MessageNano {

    /* renamed from: l, reason: collision with root package name */
    public static final int f9613l = 0;

    /* renamed from: m, reason: collision with root package name */
    public static final int f9614m = 1;

    /* renamed from: n, reason: collision with root package name */
    public static final int f9615n = 2;

    /* renamed from: o, reason: collision with root package name */
    public static final int f9616o = 1;

    /* renamed from: p, reason: collision with root package name */
    public static final int f9617p = 2;

    /* renamed from: q, reason: collision with root package name */
    public static volatile z[] f9618q;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f9619b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f9620c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f9621d;

    /* renamed from: e, reason: collision with root package name */
    public u f9622e;

    /* renamed from: f, reason: collision with root package name */
    public long f9623f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9624g;

    /* renamed from: h, reason: collision with root package name */
    public int f9625h;

    /* renamed from: i, reason: collision with root package name */
    public int f9626i;

    /* renamed from: j, reason: collision with root package name */
    public y f9627j;

    /* renamed from: k, reason: collision with root package name */
    public x f9628k;

    public z() {
        a();
    }

    public static z a(byte[] bArr) {
        return (z) MessageNano.mergeFrom(new z(), bArr);
    }

    public static z b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new z().mergeFrom(codedInputByteBufferNano);
    }

    public static z[] b() {
        if (f9618q == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9618q == null) {
                        f9618q = new z[0];
                    }
                } finally {
                }
            }
        }
        return f9618q;
    }

    public final z a() {
        this.a = 1;
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f9619b = bArr;
        this.f9620c = bArr;
        this.f9621d = bArr;
        this.f9622e = null;
        this.f9623f = 0L;
        this.f9624g = false;
        this.f9625h = 0;
        this.f9626i = 1;
        this.f9627j = null;
        this.f9628k = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final z mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 8:
                    this.a = codedInputByteBufferNano.readUInt32();
                    break;
                case 26:
                    this.f9619b = codedInputByteBufferNano.readBytes();
                    break;
                case 34:
                    this.f9620c = codedInputByteBufferNano.readBytes();
                    break;
                case 42:
                    this.f9621d = codedInputByteBufferNano.readBytes();
                    break;
                case 50:
                    if (this.f9622e == null) {
                        this.f9622e = new u();
                    }
                    codedInputByteBufferNano.readMessage(this.f9622e);
                    break;
                case 56:
                    this.f9623f = codedInputByteBufferNano.readInt64();
                    break;
                case 64:
                    this.f9624g = codedInputByteBufferNano.readBool();
                    break;
                case 72:
                    int readInt32 = codedInputByteBufferNano.readInt32();
                    if (readInt32 != 0 && readInt32 != 1 && readInt32 != 2) {
                        break;
                    } else {
                        this.f9625h = readInt32;
                        break;
                    }
                case 80:
                    int readInt322 = codedInputByteBufferNano.readInt32();
                    if (readInt322 != 1 && readInt322 != 2) {
                        break;
                    } else {
                        this.f9626i = readInt322;
                        break;
                    }
                case 90:
                    if (this.f9627j == null) {
                        this.f9627j = new y();
                    }
                    codedInputByteBufferNano.readMessage(this.f9627j);
                    break;
                case 98:
                    if (this.f9628k == null) {
                        this.f9628k = new x();
                    }
                    codedInputByteBufferNano.readMessage(this.f9628k);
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
        int computeBytesSize = CodedOutputByteBufferNano.computeBytesSize(3, this.f9619b) + computeSerializedSize;
        byte[] bArr = this.f9620c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            computeBytesSize += CodedOutputByteBufferNano.computeBytesSize(4, this.f9620c);
        }
        if (!Arrays.equals(this.f9621d, bArr2)) {
            computeBytesSize += CodedOutputByteBufferNano.computeBytesSize(5, this.f9621d);
        }
        u uVar = this.f9622e;
        if (uVar != null) {
            computeBytesSize += CodedOutputByteBufferNano.computeMessageSize(6, uVar);
        }
        long j2 = this.f9623f;
        if (j2 != 0) {
            computeBytesSize += CodedOutputByteBufferNano.computeInt64Size(7, j2);
        }
        boolean z4 = this.f9624g;
        if (z4) {
            computeBytesSize += CodedOutputByteBufferNano.computeBoolSize(8, z4);
        }
        int i5 = this.f9625h;
        if (i5 != 0) {
            computeBytesSize += CodedOutputByteBufferNano.computeInt32Size(9, i5);
        }
        int i6 = this.f9626i;
        if (i6 != 1) {
            computeBytesSize += CodedOutputByteBufferNano.computeInt32Size(10, i6);
        }
        y yVar = this.f9627j;
        if (yVar != null) {
            computeBytesSize += CodedOutputByteBufferNano.computeMessageSize(11, yVar);
        }
        x xVar = this.f9628k;
        return xVar != null ? computeBytesSize + CodedOutputByteBufferNano.computeMessageSize(12, xVar) : computeBytesSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 1) {
            codedOutputByteBufferNano.writeUInt32(1, i4);
        }
        codedOutputByteBufferNano.writeBytes(3, this.f9619b);
        byte[] bArr = this.f9620c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(4, this.f9620c);
        }
        if (!Arrays.equals(this.f9621d, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f9621d);
        }
        u uVar = this.f9622e;
        if (uVar != null) {
            codedOutputByteBufferNano.writeMessage(6, uVar);
        }
        long j2 = this.f9623f;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeInt64(7, j2);
        }
        boolean z4 = this.f9624g;
        if (z4) {
            codedOutputByteBufferNano.writeBool(8, z4);
        }
        int i5 = this.f9625h;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeInt32(9, i5);
        }
        int i6 = this.f9626i;
        if (i6 != 1) {
            codedOutputByteBufferNano.writeInt32(10, i6);
        }
        y yVar = this.f9627j;
        if (yVar != null) {
            codedOutputByteBufferNano.writeMessage(11, yVar);
        }
        x xVar = this.f9628k;
        if (xVar != null) {
            codedOutputByteBufferNano.writeMessage(12, xVar);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
