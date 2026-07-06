package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.r8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0598r8 extends MessageNano {

    /* renamed from: e, reason: collision with root package name */
    public static volatile C0598r8[] f11905e;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public C0322g8 f11906b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f11907c;

    /* renamed from: d, reason: collision with root package name */
    public C0474m8 f11908d;

    public C0598r8() {
        a();
    }

    public static C0598r8 a(byte[] bArr) {
        return (C0598r8) MessageNano.mergeFrom(new C0598r8(), bArr);
    }

    public static C0598r8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0598r8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0598r8[] b() {
        if (f11905e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11905e == null) {
                        f11905e = new C0598r8[0];
                    }
                } finally {
                }
            }
        }
        return f11905e;
    }

    public final C0598r8 a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.a = bArr;
        this.f11906b = null;
        this.f11907c = bArr;
        this.f11908d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0598r8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 18) {
                if (this.f11906b == null) {
                    this.f11906b = new C0322g8();
                }
                codedInputByteBufferNano.readMessage(this.f11906b);
            } else if (readTag == 26) {
                this.f11907c = codedInputByteBufferNano.readBytes();
            } else if (readTag == 34) {
                if (this.f11908d == null) {
                    this.f11908d = new C0474m8();
                }
                codedInputByteBufferNano.readMessage(this.f11908d);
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
        C0322g8 c0322g8 = this.f11906b;
        if (c0322g8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0322g8);
        }
        if (!Arrays.equals(this.f11907c, bArr2)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(3, this.f11907c);
        }
        C0474m8 c0474m8 = this.f11908d;
        return c0474m8 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, c0474m8) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        byte[] bArr = this.a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        C0322g8 c0322g8 = this.f11906b;
        if (c0322g8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0322g8);
        }
        if (!Arrays.equals(this.f11907c, bArr2)) {
            codedOutputByteBufferNano.writeBytes(3, this.f11907c);
        }
        C0474m8 c0474m8 = this.f11908d;
        if (c0474m8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0474m8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
