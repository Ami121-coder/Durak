package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.lf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0456lf extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static volatile C0456lf[] f11620d;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public String f11621b;

    /* renamed from: c, reason: collision with root package name */
    public int f11622c;

    public C0456lf() {
        a();
    }

    public static C0456lf a(byte[] bArr) {
        return (C0456lf) MessageNano.mergeFrom(new C0456lf(), bArr);
    }

    public static C0456lf b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0456lf().mergeFrom(codedInputByteBufferNano);
    }

    public static C0456lf[] b() {
        if (f11620d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11620d == null) {
                        f11620d = new C0456lf[0];
                    }
                } finally {
                }
            }
        }
        return f11620d;
    }

    public final C0456lf a() {
        this.a = "";
        this.f11621b = "";
        this.f11622c = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0456lf mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 18) {
                this.f11621b = codedInputByteBufferNano.readString();
            } else if (readTag == 24) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                    this.f11622c = readInt32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if (!this.a.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.a);
        }
        if (!this.f11621b.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f11621b);
        }
        return CodedOutputByteBufferNano.computeInt32Size(3, this.f11622c) + computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        if (!this.f11621b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f11621b);
        }
        codedOutputByteBufferNano.writeInt32(3, this.f11622c);
        super.writeTo(codedOutputByteBufferNano);
    }
}
