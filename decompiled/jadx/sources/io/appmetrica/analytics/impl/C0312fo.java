package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.fo, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0312fo extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0312fo[] f11316c;
    public boolean a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11317b;

    public C0312fo() {
        a();
    }

    public static C0312fo a(byte[] bArr) {
        return (C0312fo) MessageNano.mergeFrom(new C0312fo(), bArr);
    }

    public static C0312fo b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0312fo().mergeFrom(codedInputByteBufferNano);
    }

    public static C0312fo[] b() {
        if (f11316c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11316c == null) {
                        f11316c = new C0312fo[0];
                    }
                } finally {
                }
            }
        }
        return f11316c;
    }

    public final C0312fo a() {
        this.a = false;
        this.f11317b = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0312fo mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readBool();
            } else if (readTag == 16) {
                this.f11317b = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        boolean z4 = this.a;
        if (z4) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z4);
        }
        boolean z5 = this.f11317b;
        return z5 ? computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(2, z5) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        boolean z4 = this.a;
        if (z4) {
            codedOutputByteBufferNano.writeBool(1, z4);
        }
        boolean z5 = this.f11317b;
        if (z5) {
            codedOutputByteBufferNano.writeBool(2, z5);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
