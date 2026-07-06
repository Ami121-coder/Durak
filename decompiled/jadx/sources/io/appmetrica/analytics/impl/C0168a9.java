package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.a9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0168a9 extends MessageNano {

    /* renamed from: j, reason: collision with root package name */
    public static final int f10911j = 0;

    /* renamed from: k, reason: collision with root package name */
    public static final int f10912k = 1;

    /* renamed from: l, reason: collision with root package name */
    public static final int f10913l = 2;

    /* renamed from: m, reason: collision with root package name */
    public static volatile C0168a9[] f10914m;
    public double a;

    /* renamed from: b, reason: collision with root package name */
    public double f10915b;

    /* renamed from: c, reason: collision with root package name */
    public long f10916c;

    /* renamed from: d, reason: collision with root package name */
    public int f10917d;

    /* renamed from: e, reason: collision with root package name */
    public int f10918e;

    /* renamed from: f, reason: collision with root package name */
    public int f10919f;

    /* renamed from: g, reason: collision with root package name */
    public int f10920g;

    /* renamed from: h, reason: collision with root package name */
    public int f10921h;

    /* renamed from: i, reason: collision with root package name */
    public String f10922i;

    public C0168a9() {
        a();
    }

    public static C0168a9 a(byte[] bArr) {
        return (C0168a9) MessageNano.mergeFrom(new C0168a9(), bArr);
    }

    public static C0168a9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0168a9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0168a9[] b() {
        if (f10914m == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10914m == null) {
                        f10914m = new C0168a9[0];
                    }
                } finally {
                }
            }
        }
        return f10914m;
    }

    public final C0168a9 a() {
        this.a = 0.0d;
        this.f10915b = 0.0d;
        this.f10916c = 0L;
        this.f10917d = 0;
        this.f10918e = 0;
        this.f10919f = 0;
        this.f10920g = 0;
        this.f10921h = 0;
        this.f10922i = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0168a9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 9) {
                this.a = codedInputByteBufferNano.readDouble();
            } else if (readTag == 17) {
                this.f10915b = codedInputByteBufferNano.readDouble();
            } else if (readTag == 24) {
                this.f10916c = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 32) {
                this.f10917d = codedInputByteBufferNano.readUInt32();
            } else if (readTag == 40) {
                this.f10918e = codedInputByteBufferNano.readUInt32();
            } else if (readTag == 48) {
                this.f10919f = codedInputByteBufferNano.readUInt32();
            } else if (readTag == 56) {
                this.f10920g = codedInputByteBufferNano.readInt32();
            } else if (readTag == 64) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2) {
                    this.f10921h = readInt32;
                }
            } else if (readTag == 74) {
                this.f10922i = codedInputByteBufferNano.readString();
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeDoubleSize = CodedOutputByteBufferNano.computeDoubleSize(2, this.f10915b) + CodedOutputByteBufferNano.computeDoubleSize(1, this.a) + super.computeSerializedSize();
        long j2 = this.f10916c;
        if (j2 != 0) {
            computeDoubleSize += CodedOutputByteBufferNano.computeUInt64Size(3, j2);
        }
        int i4 = this.f10917d;
        if (i4 != 0) {
            computeDoubleSize += CodedOutputByteBufferNano.computeUInt32Size(4, i4);
        }
        int i5 = this.f10918e;
        if (i5 != 0) {
            computeDoubleSize += CodedOutputByteBufferNano.computeUInt32Size(5, i5);
        }
        int i6 = this.f10919f;
        if (i6 != 0) {
            computeDoubleSize += CodedOutputByteBufferNano.computeUInt32Size(6, i6);
        }
        int i7 = this.f10920g;
        if (i7 != 0) {
            computeDoubleSize += CodedOutputByteBufferNano.computeInt32Size(7, i7);
        }
        int i8 = this.f10921h;
        if (i8 != 0) {
            computeDoubleSize += CodedOutputByteBufferNano.computeInt32Size(8, i8);
        }
        return !this.f10922i.equals("") ? computeDoubleSize + CodedOutputByteBufferNano.computeStringSize(9, this.f10922i) : computeDoubleSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeDouble(1, this.a);
        codedOutputByteBufferNano.writeDouble(2, this.f10915b);
        long j2 = this.f10916c;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeUInt64(3, j2);
        }
        int i4 = this.f10917d;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(4, i4);
        }
        int i5 = this.f10918e;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i5);
        }
        int i6 = this.f10919f;
        if (i6 != 0) {
            codedOutputByteBufferNano.writeUInt32(6, i6);
        }
        int i7 = this.f10920g;
        if (i7 != 0) {
            codedOutputByteBufferNano.writeInt32(7, i7);
        }
        int i8 = this.f10921h;
        if (i8 != 0) {
            codedOutputByteBufferNano.writeInt32(8, i8);
        }
        if (!this.f10922i.equals("")) {
            codedOutputByteBufferNano.writeString(9, this.f10922i);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
