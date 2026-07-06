package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* loaded from: classes4.dex */
public final class Bb extends MessageNano {

    /* renamed from: f, reason: collision with root package name */
    public static volatile Bb[] f9991f;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public String f9992b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9993c;

    /* renamed from: d, reason: collision with root package name */
    public String f9994d;

    /* renamed from: e, reason: collision with root package name */
    public String f9995e;

    public Bb() {
        a();
    }

    public static Bb a(byte[] bArr) {
        return (Bb) MessageNano.mergeFrom(new Bb(), bArr);
    }

    public static Bb b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new Bb().mergeFrom(codedInputByteBufferNano);
    }

    public static Bb[] b() {
        if (f9991f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f9991f == null) {
                        f9991f = new Bb[0];
                    }
                } finally {
                }
            }
        }
        return f9991f;
    }

    public final Bb a() {
        this.a = "";
        this.f9992b = "";
        this.f9993c = false;
        this.f9994d = "";
        this.f9995e = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Bb mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 154) {
                this.f9992b = codedInputByteBufferNano.readString();
            } else if (readTag == 176) {
                this.f9993c = codedInputByteBufferNano.readBool();
            } else if (readTag == 202) {
                this.f9994d = codedInputByteBufferNano.readString();
            } else if (readTag == 210) {
                this.f9995e = codedInputByteBufferNano.readString();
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
        if (!this.f9992b.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(19, this.f9992b);
        }
        boolean z4 = this.f9993c;
        if (z4) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(22, z4);
        }
        if (!this.f9994d.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(25, this.f9994d);
        }
        return !this.f9995e.equals("") ? computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(26, this.f9995e) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        if (!this.f9992b.equals("")) {
            codedOutputByteBufferNano.writeString(19, this.f9992b);
        }
        boolean z4 = this.f9993c;
        if (z4) {
            codedOutputByteBufferNano.writeBool(22, z4);
        }
        if (!this.f9994d.equals("")) {
            codedOutputByteBufferNano.writeString(25, this.f9994d);
        }
        if (!this.f9995e.equals("")) {
            codedOutputByteBufferNano.writeString(26, this.f9995e);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
