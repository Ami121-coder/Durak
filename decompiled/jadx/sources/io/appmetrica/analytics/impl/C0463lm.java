package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.lm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0463lm extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static volatile C0463lm[] f11635c;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public C0438km f11636b;

    public C0463lm() {
        a();
    }

    public static C0463lm a(byte[] bArr) {
        return (C0463lm) MessageNano.mergeFrom(new C0463lm(), bArr);
    }

    public static C0463lm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0463lm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0463lm[] b() {
        if (f11635c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11635c == null) {
                        f11635c = new C0463lm[0];
                    }
                } finally {
                }
            }
        }
        return f11635c;
    }

    public final C0463lm a() {
        this.a = "";
        this.f11636b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0463lm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 18) {
                if (this.f11636b == null) {
                    this.f11636b = new C0438km();
                }
                codedInputByteBufferNano.readMessage(this.f11636b);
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
        C0438km c0438km = this.f11636b;
        return c0438km != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(2, c0438km) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        C0438km c0438km = this.f11636b;
        if (c0438km != null) {
            codedOutputByteBufferNano.writeMessage(2, c0438km);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
