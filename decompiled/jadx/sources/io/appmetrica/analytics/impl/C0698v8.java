package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.v8, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0698v8 extends MessageNano {

    /* renamed from: g, reason: collision with root package name */
    public static final int f12055g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static final int f12056h = 1;

    /* renamed from: i, reason: collision with root package name */
    public static final int f12057i = 2;

    /* renamed from: j, reason: collision with root package name */
    public static final int f12058j = 3;

    /* renamed from: k, reason: collision with root package name */
    public static final int f12059k = 4;

    /* renamed from: l, reason: collision with root package name */
    public static final int f12060l = 5;

    /* renamed from: m, reason: collision with root package name */
    public static final int f12061m = 6;

    /* renamed from: n, reason: collision with root package name */
    public static final int f12062n = 7;

    /* renamed from: o, reason: collision with root package name */
    public static volatile C0698v8[] f12063o;
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public C0673u8 f12064b;

    /* renamed from: c, reason: collision with root package name */
    public C0623s8 f12065c;

    /* renamed from: d, reason: collision with root package name */
    public C0648t8 f12066d;

    /* renamed from: e, reason: collision with root package name */
    public C0270e8 f12067e;

    /* renamed from: f, reason: collision with root package name */
    public C0424k8 f12068f;

    public C0698v8() {
        a();
    }

    public static C0698v8 a(byte[] bArr) {
        return (C0698v8) MessageNano.mergeFrom(new C0698v8(), bArr);
    }

    public static C0698v8 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0698v8().mergeFrom(codedInputByteBufferNano);
    }

    public static C0698v8[] b() {
        if (f12063o == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12063o == null) {
                        f12063o = new C0698v8[0];
                    }
                } finally {
                }
            }
        }
        return f12063o;
    }

    public final C0698v8 a() {
        this.a = 0;
        this.f12064b = null;
        this.f12065c = null;
        this.f12066d = null;
        this.f12067e = null;
        this.f12068f = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0698v8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                int readInt32 = codedInputByteBufferNano.readInt32();
                switch (readInt32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        this.a = readInt32;
                        break;
                }
            } else if (readTag == 18) {
                if (this.f12064b == null) {
                    this.f12064b = new C0673u8();
                }
                codedInputByteBufferNano.readMessage(this.f12064b);
            } else if (readTag == 26) {
                if (this.f12065c == null) {
                    this.f12065c = new C0623s8();
                }
                codedInputByteBufferNano.readMessage(this.f12065c);
            } else if (readTag == 34) {
                if (this.f12066d == null) {
                    this.f12066d = new C0648t8();
                }
                codedInputByteBufferNano.readMessage(this.f12066d);
            } else if (readTag == 42) {
                if (this.f12067e == null) {
                    this.f12067e = new C0270e8();
                }
                codedInputByteBufferNano.readMessage(this.f12067e);
            } else if (readTag == 50) {
                if (this.f12068f == null) {
                    this.f12068f = new C0424k8();
                }
                codedInputByteBufferNano.readMessage(this.f12068f);
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i4 = this.a;
        if (i4 != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i4);
        }
        C0673u8 c0673u8 = this.f12064b;
        if (c0673u8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c0673u8);
        }
        C0623s8 c0623s8 = this.f12065c;
        if (c0623s8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c0623s8);
        }
        C0648t8 c0648t8 = this.f12066d;
        if (c0648t8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c0648t8);
        }
        C0270e8 c0270e8 = this.f12067e;
        if (c0270e8 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c0270e8);
        }
        C0424k8 c0424k8 = this.f12068f;
        return c0424k8 != null ? computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(6, c0424k8) : computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        int i4 = this.a;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i4);
        }
        C0673u8 c0673u8 = this.f12064b;
        if (c0673u8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0673u8);
        }
        C0623s8 c0623s8 = this.f12065c;
        if (c0623s8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c0623s8);
        }
        C0648t8 c0648t8 = this.f12066d;
        if (c0648t8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c0648t8);
        }
        C0270e8 c0270e8 = this.f12067e;
        if (c0270e8 != null) {
            codedOutputByteBufferNano.writeMessage(5, c0270e8);
        }
        C0424k8 c0424k8 = this.f12068f;
        if (c0424k8 != null) {
            codedOutputByteBufferNano.writeMessage(6, c0424k8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
