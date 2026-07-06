package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.b6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0191b6 extends MessageNano {

    /* renamed from: g, reason: collision with root package name */
    public static volatile C0191b6[] f10968g;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public int f10969b;

    /* renamed from: c, reason: collision with root package name */
    public long f10970c;

    /* renamed from: d, reason: collision with root package name */
    public String f10971d;

    /* renamed from: e, reason: collision with root package name */
    public int f10972e;

    /* renamed from: f, reason: collision with root package name */
    public C0165a6[] f10973f;

    public C0191b6() {
        a();
    }

    public static C0191b6 a(byte[] bArr) {
        return (C0191b6) MessageNano.mergeFrom(new C0191b6(), bArr);
    }

    public static C0191b6 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0191b6().mergeFrom(codedInputByteBufferNano);
    }

    public static C0191b6[] b() {
        if (f10968g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f10968g == null) {
                        f10968g = new C0191b6[0];
                    }
                } finally {
                }
            }
        }
        return f10968g;
    }

    public final C0191b6 a() {
        this.a = "";
        this.f10969b = 0;
        this.f10970c = 0L;
        this.f10971d = "";
        this.f10972e = 0;
        this.f10973f = C0165a6.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0191b6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.a = codedInputByteBufferNano.readString();
            } else if (readTag == 16) {
                this.f10969b = codedInputByteBufferNano.readSInt32();
            } else if (readTag == 24) {
                this.f10970c = codedInputByteBufferNano.readSInt64();
            } else if (readTag == 34) {
                this.f10971d = codedInputByteBufferNano.readString();
            } else if (readTag == 40) {
                this.f10972e = codedInputByteBufferNano.readUInt32();
            } else if (readTag == 50) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 50);
                C0165a6[] c0165a6Arr = this.f10973f;
                int length = c0165a6Arr == null ? 0 : c0165a6Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0165a6[] c0165a6Arr2 = new C0165a6[i4];
                if (length != 0) {
                    System.arraycopy(c0165a6Arr, 0, c0165a6Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0165a6 c0165a6 = new C0165a6();
                    c0165a6Arr2[length] = c0165a6;
                    codedInputByteBufferNano.readMessage(c0165a6);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0165a6 c0165a62 = new C0165a6();
                c0165a6Arr2[length] = c0165a62;
                codedInputByteBufferNano.readMessage(c0165a62);
                this.f10973f = c0165a6Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSInt64Size = CodedOutputByteBufferNano.computeSInt64Size(3, this.f10970c) + CodedOutputByteBufferNano.computeSInt32Size(2, this.f10969b) + CodedOutputByteBufferNano.computeStringSize(1, this.a) + super.computeSerializedSize();
        if (!this.f10971d.equals("")) {
            computeSInt64Size += CodedOutputByteBufferNano.computeStringSize(4, this.f10971d);
        }
        int i4 = this.f10972e;
        if (i4 != 0) {
            computeSInt64Size += CodedOutputByteBufferNano.computeUInt32Size(5, i4);
        }
        C0165a6[] c0165a6Arr = this.f10973f;
        if (c0165a6Arr != null && c0165a6Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C0165a6[] c0165a6Arr2 = this.f10973f;
                if (i5 >= c0165a6Arr2.length) {
                    break;
                }
                C0165a6 c0165a6 = c0165a6Arr2[i5];
                if (c0165a6 != null) {
                    computeSInt64Size = CodedOutputByteBufferNano.computeMessageSize(6, c0165a6) + computeSInt64Size;
                }
                i5++;
            }
        }
        return computeSInt64Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeString(1, this.a);
        codedOutputByteBufferNano.writeSInt32(2, this.f10969b);
        codedOutputByteBufferNano.writeSInt64(3, this.f10970c);
        if (!this.f10971d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f10971d);
        }
        int i4 = this.f10972e;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i4);
        }
        C0165a6[] c0165a6Arr = this.f10973f;
        if (c0165a6Arr != null && c0165a6Arr.length > 0) {
            int i5 = 0;
            while (true) {
                C0165a6[] c0165a6Arr2 = this.f10973f;
                if (i5 >= c0165a6Arr2.length) {
                    break;
                }
                C0165a6 c0165a6 = c0165a6Arr2[i5];
                if (c0165a6 != null) {
                    codedOutputByteBufferNano.writeMessage(6, c0165a6);
                }
                i5++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
