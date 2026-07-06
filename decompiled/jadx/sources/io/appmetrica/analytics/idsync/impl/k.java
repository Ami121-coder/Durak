package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class k extends MessageNano {

    /* renamed from: j, reason: collision with root package name */
    public static volatile k[] f9872j;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public j f9873b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f9874c;

    /* renamed from: d, reason: collision with root package name */
    public i[] f9875d;

    /* renamed from: e, reason: collision with root package name */
    public long f9876e;

    /* renamed from: f, reason: collision with root package name */
    public long f9877f;

    /* renamed from: g, reason: collision with root package name */
    public int[] f9878g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f9879h;

    /* renamed from: i, reason: collision with root package name */
    public String f9880i;

    public k() {
        a();
    }

    public static k a(byte[] bArr) {
        return (k) MessageNano.mergeFrom(new k(), bArr);
    }

    public static k b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new k().mergeFrom(codedInputByteBufferNano);
    }

    public static k[] b() {
        if (f9872j == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9872j == null) {
                        f9872j = new k[0];
                    }
                } finally {
                }
            }
        }
        return f9872j;
    }

    public final k a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f9873b = null;
        this.f9874c = bArr;
        this.f9875d = i.b();
        this.f9876e = 86400000L;
        this.f9877f = 3600000L;
        this.f9878g = WireFormatNano.EMPTY_INT_ARRAY;
        this.f9879h = true;
        this.f9880i = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final k mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    this.a = codedInputByteBufferNano.readBytes();
                    break;
                case 18:
                    if (this.f9873b == null) {
                        this.f9873b = new j();
                    }
                    codedInputByteBufferNano.readMessage(this.f9873b);
                    break;
                case 26:
                    this.f9874c = codedInputByteBufferNano.readBytes();
                    break;
                case 34:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 34);
                    i[] iVarArr = this.f9875d;
                    int length = iVarArr == null ? 0 : iVarArr.length;
                    int i4 = repeatedFieldArrayLength + length;
                    i[] iVarArr2 = new i[i4];
                    if (length != 0) {
                        System.arraycopy(iVarArr, 0, iVarArr2, 0, length);
                    }
                    while (length < i4 - 1) {
                        i iVar = new i();
                        iVarArr2[length] = iVar;
                        codedInputByteBufferNano.readMessage(iVar);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    i iVar2 = new i();
                    iVarArr2[length] = iVar2;
                    codedInputByteBufferNano.readMessage(iVar2);
                    this.f9875d = iVarArr2;
                    break;
                case 40:
                    this.f9876e = codedInputByteBufferNano.readUInt64();
                    break;
                case 48:
                    this.f9877f = codedInputByteBufferNano.readUInt64();
                    break;
                case 56:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 56);
                    int[] iArr = this.f9878g;
                    int length2 = iArr == null ? 0 : iArr.length;
                    int i5 = repeatedFieldArrayLength2 + length2;
                    int[] iArr2 = new int[i5];
                    if (length2 != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length2);
                    }
                    while (length2 < i5 - 1) {
                        iArr2[length2] = codedInputByteBufferNano.readUInt32();
                        codedInputByteBufferNano.readTag();
                        length2++;
                    }
                    iArr2[length2] = codedInputByteBufferNano.readUInt32();
                    this.f9878g = iArr2;
                    break;
                case 58:
                    int pushLimit = codedInputByteBufferNano.pushLimit(codedInputByteBufferNano.readRawVarint32());
                    int position = codedInputByteBufferNano.getPosition();
                    int i6 = 0;
                    while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                        codedInputByteBufferNano.readUInt32();
                        i6++;
                    }
                    codedInputByteBufferNano.rewindToPosition(position);
                    int[] iArr3 = this.f9878g;
                    int length3 = iArr3 == null ? 0 : iArr3.length;
                    int i7 = i6 + length3;
                    int[] iArr4 = new int[i7];
                    if (length3 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length3);
                    }
                    while (length3 < i7) {
                        iArr4[length3] = codedInputByteBufferNano.readUInt32();
                        length3++;
                    }
                    this.f9878g = iArr4;
                    codedInputByteBufferNano.popLimit(pushLimit);
                    break;
                case 64:
                    this.f9879h = codedInputByteBufferNano.readBool();
                    break;
                case 74:
                    this.f9880i = codedInputByteBufferNano.readString();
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
        int[] iArr;
        int computeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        j jVar = this.f9873b;
        if (jVar != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, jVar);
        }
        if (!Arrays.equals(this.f9874c, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(3, this.f9874c);
        }
        i[] iVarArr = this.f9875d;
        int i4 = 0;
        if (iVarArr != null && iVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                i[] iVarArr2 = this.f9875d;
                if (i5 >= iVarArr2.length) {
                    break;
                }
                i iVar = iVarArr2[i5];
                if (iVar != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(4, iVar) + computeSerializedSize;
                }
                i5++;
            }
        }
        long j2 = this.f9876e;
        if (j2 != 86400000) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(5, j2);
        }
        long j4 = this.f9877f;
        if (j4 != 3600000) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(6, j4);
        }
        int[] iArr2 = this.f9878g;
        if (iArr2 != null && iArr2.length > 0) {
            int i6 = 0;
            while (true) {
                iArr = this.f9878g;
                if (i4 >= iArr.length) {
                    break;
                }
                i6 += CodedOutputByteBufferNano.computeUInt32SizeNoTag(iArr[i4]);
                i4++;
            }
            computeSerializedSize = computeSerializedSize + i6 + iArr.length;
        }
        boolean z4 = this.f9879h;
        if (!z4) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(8, z4);
        }
        return !this.f9880i.equals("") ? computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(9, this.f9880i) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        j jVar = this.f9873b;
        if (jVar != null) {
            codedOutputByteBufferNano.writeMessage(2, jVar);
        }
        if (!Arrays.equals(this.f9874c, bArr2)) {
            codedOutputByteBufferNano.writeBytes(3, this.f9874c);
        }
        i[] iVarArr = this.f9875d;
        int i4 = 0;
        if (iVarArr != null && iVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                i[] iVarArr2 = this.f9875d;
                if (i5 >= iVarArr2.length) {
                    break;
                }
                i iVar = iVarArr2[i5];
                if (iVar != null) {
                    codedOutputByteBufferNano.writeMessage(4, iVar);
                }
                i5++;
            }
        }
        long j2 = this.f9876e;
        if (j2 != 86400000) {
            codedOutputByteBufferNano.writeUInt64(5, j2);
        }
        long j4 = this.f9877f;
        if (j4 != 3600000) {
            codedOutputByteBufferNano.writeUInt64(6, j4);
        }
        int[] iArr = this.f9878g;
        if (iArr != null && iArr.length > 0) {
            while (true) {
                int[] iArr2 = this.f9878g;
                if (i4 >= iArr2.length) {
                    break;
                }
                codedOutputByteBufferNano.writeUInt32(7, iArr2[i4]);
                i4++;
            }
        }
        boolean z4 = this.f9879h;
        if (!z4) {
            codedOutputByteBufferNano.writeBool(8, z4);
        }
        if (!this.f9880i.equals("")) {
            codedOutputByteBufferNano.writeString(9, this.f9880i);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
