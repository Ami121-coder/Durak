package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.qm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0588qm extends MessageNano {

    /* renamed from: g, reason: collision with root package name */
    public static volatile C0588qm[] f11892g;
    public boolean a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11893b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11894c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11895d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11896e;

    /* renamed from: f, reason: collision with root package name */
    public int f11897f;

    public C0588qm() {
        a();
    }

    public static C0588qm a(byte[] bArr) {
        return (C0588qm) MessageNano.mergeFrom(new C0588qm(), bArr);
    }

    public static C0588qm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0588qm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0588qm[] b() {
        if (f11892g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11892g == null) {
                        f11892g = new C0588qm[0];
                    }
                } finally {
                }
            }
        }
        return f11892g;
    }

    public final C0588qm a() {
        this.a = false;
        this.f11893b = false;
        this.f11894c = false;
        this.f11895d = false;
        this.f11896e = false;
        this.f11897f = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0588qm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readBool();
            } else if (readTag == 16) {
                this.f11893b = codedInputByteBufferNano.readBool();
            } else if (readTag == 24) {
                this.f11894c = codedInputByteBufferNano.readBool();
            } else if (readTag == 32) {
                this.f11895d = codedInputByteBufferNano.readBool();
            } else if (readTag == 40) {
                this.f11896e = codedInputByteBufferNano.readBool();
            } else if (readTag == 48) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == -1 || readInt32 == 0 || readInt32 == 1) {
                    this.f11897f = readInt32;
                }
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeBoolSize = CodedOutputByteBufferNano.computeBoolSize(4, this.f11895d) + CodedOutputByteBufferNano.computeBoolSize(3, this.f11894c) + CodedOutputByteBufferNano.computeBoolSize(2, this.f11893b) + CodedOutputByteBufferNano.computeBoolSize(1, this.a) + super.computeSerializedSize();
        boolean z4 = this.f11896e;
        if (z4) {
            computeBoolSize += CodedOutputByteBufferNano.computeBoolSize(5, z4);
        }
        int i4 = this.f11897f;
        return i4 != -1 ? computeBoolSize + CodedOutputByteBufferNano.computeInt32Size(6, i4) : computeBoolSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeBool(1, this.a);
        codedOutputByteBufferNano.writeBool(2, this.f11893b);
        codedOutputByteBufferNano.writeBool(3, this.f11894c);
        codedOutputByteBufferNano.writeBool(4, this.f11895d);
        boolean z4 = this.f11896e;
        if (z4) {
            codedOutputByteBufferNano.writeBool(5, z4);
        }
        int i4 = this.f11897f;
        if (i4 != -1) {
            codedOutputByteBufferNano.writeInt32(6, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
