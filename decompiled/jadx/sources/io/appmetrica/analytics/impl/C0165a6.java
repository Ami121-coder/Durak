package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.a6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0165a6 extends MessageNano {

    /* renamed from: g, reason: collision with root package name */
    public static volatile C0165a6[] f10903g;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public String f10904b;

    /* renamed from: c, reason: collision with root package name */
    public int f10905c;

    /* renamed from: d, reason: collision with root package name */
    public String f10906d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10907e;

    /* renamed from: f, reason: collision with root package name */
    public int f10908f;

    public C0165a6() {
        a();
    }

    public static C0165a6 a(byte[] bArr) {
        return (C0165a6) MessageNano.mergeFrom(new C0165a6(), bArr);
    }

    public static C0165a6 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0165a6().mergeFrom(codedInputByteBufferNano);
    }

    public static C0165a6[] b() {
        if (f10903g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10903g == null) {
                        f10903g = new C0165a6[0];
                    }
                } finally {
                }
            }
        }
        return f10903g;
    }

    public final C0165a6 a() {
        this.a = "";
        this.f10904b = "";
        this.f10905c = -1;
        this.f10906d = "";
        this.f10907e = false;
        this.f10908f = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0165a6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 18) {
                this.f10904b = codedInputByteBufferNano.readString();
            } else if (readTag == 24) {
                this.f10905c = codedInputByteBufferNano.readSInt32();
            } else if (readTag == 34) {
                this.f10906d = codedInputByteBufferNano.readString();
            } else if (readTag == 40) {
                this.f10907e = codedInputByteBufferNano.readBool();
            } else if (readTag == 48) {
                this.f10908f = codedInputByteBufferNano.readSInt32();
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
        if (!this.f10904b.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f10904b);
        }
        int i4 = this.f10905c;
        if (i4 != -1) {
            computeSerializedSize += CodedOutputByteBufferNano.computeSInt32Size(3, i4);
        }
        if (!this.f10906d.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.f10906d);
        }
        boolean z4 = this.f10907e;
        if (z4) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, z4);
        }
        int i5 = this.f10908f;
        return i5 != -1 ? computeSerializedSize + CodedOutputByteBufferNano.computeSInt32Size(6, i5) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        if (!this.f10904b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f10904b);
        }
        int i4 = this.f10905c;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeSInt32(3, i4);
        }
        if (!this.f10906d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f10906d);
        }
        boolean z4 = this.f10907e;
        if (z4) {
            codedOutputByteBufferNano.writeBool(5, z4);
        }
        int i5 = this.f10908f;
        if (i5 != -1) {
            codedOutputByteBufferNano.writeSInt32(6, i5);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
