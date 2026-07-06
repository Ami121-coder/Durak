package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.j9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0400j9 extends MessageNano {

    /* renamed from: e, reason: collision with root package name */
    public static volatile C0400j9[] f11495e;
    public long a;

    /* renamed from: b, reason: collision with root package name */
    public int f11496b;

    /* renamed from: c, reason: collision with root package name */
    public long f11497c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11498d;

    public C0400j9() {
        a();
    }

    public static C0400j9 a(byte[] bArr) {
        return (C0400j9) MessageNano.mergeFrom(new C0400j9(), bArr);
    }

    public static C0400j9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0400j9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0400j9[] b() {
        if (f11495e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11495e == null) {
                        f11495e = new C0400j9[0];
                    }
                } finally {
                }
            }
        }
        return f11495e;
    }

    public final C0400j9 a() {
        this.a = 0L;
        this.f11496b = 0;
        this.f11497c = 0L;
        this.f11498d = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0400j9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 16) {
                this.f11496b = codedInputByteBufferNano.readSInt32();
            } else if (readTag == 24) {
                this.f11497c = codedInputByteBufferNano.readInt64();
            } else if (readTag == 32) {
                this.f11498d = codedInputByteBufferNano.readBool();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSInt32Size = CodedOutputByteBufferNano.computeSInt32Size(2, this.f11496b) + CodedOutputByteBufferNano.computeUInt64Size(1, this.a) + super.computeSerializedSize();
        long j2 = this.f11497c;
        if (j2 != 0) {
            computeSInt32Size += CodedOutputByteBufferNano.computeInt64Size(3, j2);
        }
        boolean z4 = this.f11498d;
        return z4 ? computeSInt32Size + CodedOutputByteBufferNano.computeBoolSize(4, z4) : computeSInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeUInt64(1, this.a);
        codedOutputByteBufferNano.writeSInt32(2, this.f11496b);
        long j2 = this.f11497c;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeInt64(3, j2);
        }
        boolean z4 = this.f11498d;
        if (z4) {
            codedOutputByteBufferNano.writeBool(4, z4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
