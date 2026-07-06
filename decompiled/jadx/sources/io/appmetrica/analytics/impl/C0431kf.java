package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.kf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0431kf extends MessageNano {

    /* renamed from: f, reason: collision with root package name */
    public static volatile C0431kf[] f11568f;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public String f11569b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11570c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11571d;

    /* renamed from: e, reason: collision with root package name */
    public int f11572e;

    public C0431kf() {
        a();
    }

    public static C0431kf a(byte[] bArr) {
        return (C0431kf) MessageNano.mergeFrom(new C0431kf(), bArr);
    }

    public static C0431kf b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0431kf().mergeFrom(codedInputByteBufferNano);
    }

    public static C0431kf[] b() {
        if (f11568f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11568f == null) {
                        f11568f = new C0431kf[0];
                    }
                } finally {
                }
            }
        }
        return f11568f;
    }

    public final C0431kf a() {
        this.a = "";
        this.f11569b = "";
        this.f11570c = false;
        this.f11571d = false;
        this.f11572e = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0431kf mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 18) {
                this.f11569b = codedInputByteBufferNano.readString();
            } else if (readTag == 24) {
                this.f11570c = codedInputByteBufferNano.readBool();
            } else if (readTag == 32) {
                this.f11571d = codedInputByteBufferNano.readBool();
            } else if (readTag == 40) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                    this.f11572e = readInt32;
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
        if (!this.f11569b.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f11569b);
        }
        boolean z4 = this.f11570c;
        if (z4) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, z4);
        }
        boolean z5 = this.f11571d;
        if (z5) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(4, z5);
        }
        return CodedOutputByteBufferNano.computeInt32Size(5, this.f11572e) + computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        if (!this.f11569b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f11569b);
        }
        boolean z4 = this.f11570c;
        if (z4) {
            codedOutputByteBufferNano.writeBool(3, z4);
        }
        boolean z5 = this.f11571d;
        if (z5) {
            codedOutputByteBufferNano.writeBool(4, z5);
        }
        codedOutputByteBufferNano.writeInt32(5, this.f11572e);
        super.writeTo(codedOutputByteBufferNano);
    }
}
