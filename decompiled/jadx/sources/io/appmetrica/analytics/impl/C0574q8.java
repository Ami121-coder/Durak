package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.q8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0574q8 extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static volatile C0574q8[] f11861d;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f11862b;

    /* renamed from: c, reason: collision with root package name */
    public C0598r8 f11863c;

    public C0574q8() {
        a();
    }

    public static C0574q8 a(byte[] bArr) {
        return (C0574q8) MessageNano.mergeFrom(new C0574q8(), bArr);
    }

    public static C0574q8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0574q8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0574q8[] b() {
        if (f11861d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11861d == null) {
                        f11861d = new C0574q8[0];
                    }
                } finally {
                }
            }
        }
        return f11861d;
    }

    public final C0574q8 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f11862b = bArr;
        this.f11863c = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0574q8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 18) {
                this.f11862b = codedInputByteBufferNano.readBytes();
            } else if (readTag == 26) {
                if (this.f11863c == null) {
                    this.f11863c = new C0598r8();
                }
                codedInputByteBufferNano.readMessage(this.f11863c);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        if (!Arrays.equals(this.f11862b, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.f11862b);
        }
        C0598r8 c0598r8 = this.f11863c;
        return c0598r8 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(3, c0598r8) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        if (!Arrays.equals(this.f11862b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f11862b);
        }
        C0598r8 c0598r8 = this.f11863c;
        if (c0598r8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0598r8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
