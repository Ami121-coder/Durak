package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.go, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0338go extends MessageNano {

    /* renamed from: e, reason: collision with root package name */
    public static volatile C0338go[] f11338e;
    public byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public double f11339b;

    /* renamed from: c, reason: collision with root package name */
    public double f11340c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11341d;

    public C0338go() {
        a();
    }

    public static C0338go a(byte[] bArr) {
        return (C0338go) MessageNano.mergeFrom(new C0338go(), bArr);
    }

    public static C0338go b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0338go().mergeFrom(codedInputByteBufferNano);
    }

    public static C0338go[] b() {
        if (f11338e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11338e == null) {
                        f11338e = new C0338go[0];
                    }
                } finally {
                }
            }
        }
        return f11338e;
    }

    public final C0338go a() {
        this.a = WireFormatNano.EMPTY_BYTES;
        this.f11339b = 0.0d;
        this.f11340c = 0.0d;
        this.f11341d = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0338go mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readBytes();
            } else if (readTag == 17) {
                this.f11339b = codedInputByteBufferNano.readDouble();
            } else if (readTag == 25) {
                this.f11340c = codedInputByteBufferNano.readDouble();
            } else if (readTag == 32) {
                this.f11341d = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.a);
        }
        if (Double.doubleToLongBits(this.f11339b) != Double.doubleToLongBits(0.0d)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(2, this.f11339b);
        }
        if (Double.doubleToLongBits(this.f11340c) != Double.doubleToLongBits(0.0d)) {
            computeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(3, this.f11340c);
        }
        boolean z4 = this.f11341d;
        return z4 ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(4, z4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!Arrays.equals(this.a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.a);
        }
        if (Double.doubleToLongBits(this.f11339b) != Double.doubleToLongBits(0.0d)) {
            codedOutputByteBufferNano.writeDouble(2, this.f11339b);
        }
        if (Double.doubleToLongBits(this.f11340c) != Double.doubleToLongBits(0.0d)) {
            codedOutputByteBufferNano.writeDouble(3, this.f11340c);
        }
        boolean z4 = this.f11341d;
        if (z4) {
            codedOutputByteBufferNano.writeBool(4, z4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
