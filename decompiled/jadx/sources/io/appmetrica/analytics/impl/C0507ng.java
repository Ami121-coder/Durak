package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.ng, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0507ng extends MessageNano {

    /* renamed from: e, reason: collision with root package name */
    public static final int f11724e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static final int f11725f = 1;

    /* renamed from: g, reason: collision with root package name */
    public static final int f11726g = 2;

    /* renamed from: h, reason: collision with root package name */
    public static volatile C0507ng[] f11727h;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public long f11728b;

    /* renamed from: c, reason: collision with root package name */
    public long f11729c;

    /* renamed from: d, reason: collision with root package name */
    public int f11730d;

    public C0507ng() {
        a();
    }

    public static C0507ng a(byte[] bArr) {
        return (C0507ng) MessageNano.mergeFrom(new C0507ng(), bArr);
    }

    public static C0507ng b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0507ng().mergeFrom(codedInputByteBufferNano);
    }

    public static C0507ng[] b() {
        if (f11727h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11727h == null) {
                        f11727h = new C0507ng[0];
                    }
                } finally {
                }
            }
        }
        return f11727h;
    }

    public final C0507ng a() {
        this.a = "";
        this.f11728b = 0L;
        this.f11729c = 0L;
        this.f11730d = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0507ng mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 16) {
                this.f11728b = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 24) {
                this.f11729c = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 32) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                    this.f11730d = readInt32;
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
        long j2 = this.f11728b;
        if (j2 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(2, j2);
        }
        long j4 = this.f11729c;
        if (j4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(3, j4);
        }
        int i4 = this.f11730d;
        return i4 != 0 ? computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(4, i4) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        long j2 = this.f11728b;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j2);
        }
        long j4 = this.f11729c;
        if (j4 != 0) {
            codedOutputByteBufferNano.writeUInt64(3, j4);
        }
        int i4 = this.f11730d;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i4);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
