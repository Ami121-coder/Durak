package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.h9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0349h9 extends MessageNano {

    /* renamed from: d, reason: collision with root package name */
    public static final int f11351d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static final int f11352e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static final int f11353f = 2;

    /* renamed from: g, reason: collision with root package name */
    public static final int f11354g = 3;

    /* renamed from: h, reason: collision with root package name */
    public static final int f11355h = 4;

    /* renamed from: i, reason: collision with root package name */
    public static final int f11356i = 5;

    /* renamed from: j, reason: collision with root package name */
    public static final int f11357j = 6;

    /* renamed from: k, reason: collision with root package name */
    public static final int f11358k = 7;

    /* renamed from: l, reason: collision with root package name */
    public static final int f11359l = 8;

    /* renamed from: m, reason: collision with root package name */
    public static final int f11360m = 9;

    /* renamed from: n, reason: collision with root package name */
    public static final int f11361n = 10;

    /* renamed from: o, reason: collision with root package name */
    public static final int f11362o = 11;

    /* renamed from: p, reason: collision with root package name */
    public static final int f11363p = 12;

    /* renamed from: q, reason: collision with root package name */
    public static volatile C0349h9[] f11364q;
    public long a;

    /* renamed from: b, reason: collision with root package name */
    public C0323g9 f11365b;

    /* renamed from: c, reason: collision with root package name */
    public C0297f9[] f11366c;

    public C0349h9() {
        a();
    }

    public static C0349h9 a(byte[] bArr) {
        return (C0349h9) MessageNano.mergeFrom(new C0349h9(), bArr);
    }

    public static C0349h9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0349h9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0349h9[] b() {
        if (f11364q == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11364q == null) {
                        f11364q = new C0349h9[0];
                    }
                } finally {
                }
            }
        }
        return f11364q;
    }

    public final C0349h9 a() {
        this.a = 0L;
        this.f11365b = null;
        this.f11366c = C0297f9.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0349h9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.a = codedInputByteBufferNano.readUInt64();
            } else if (readTag == 18) {
                if (this.f11365b == null) {
                    this.f11365b = new C0323g9();
                }
                codedInputByteBufferNano.readMessage(this.f11365b);
            } else if (readTag == 26) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C0297f9[] c0297f9Arr = this.f11366c;
                int length = c0297f9Arr == null ? 0 : c0297f9Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0297f9[] c0297f9Arr2 = new C0297f9[i4];
                if (length != 0) {
                    System.arraycopy(c0297f9Arr, 0, c0297f9Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0297f9 c0297f9 = new C0297f9();
                    c0297f9Arr2[length] = c0297f9;
                    codedInputByteBufferNano.readMessage(c0297f9);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0297f9 c0297f92 = new C0297f9();
                c0297f9Arr2[length] = c0297f92;
                codedInputByteBufferNano.readMessage(c0297f92);
                this.f11366c = c0297f9Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeUInt64Size = CodedOutputByteBufferNano.computeUInt64Size(1, this.a) + super.computeSerializedSize();
        C0323g9 c0323g9 = this.f11365b;
        if (c0323g9 != null) {
            computeUInt64Size += CodedOutputByteBufferNano.computeMessageSize(2, c0323g9);
        }
        C0297f9[] c0297f9Arr = this.f11366c;
        if (c0297f9Arr != null && c0297f9Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0297f9[] c0297f9Arr2 = this.f11366c;
                if (i4 >= c0297f9Arr2.length) {
                    break;
                }
                C0297f9 c0297f9 = c0297f9Arr2[i4];
                if (c0297f9 != null) {
                    computeUInt64Size = CodedOutputByteBufferNano.computeMessageSize(3, c0297f9) + computeUInt64Size;
                }
                i4++;
            }
        }
        return computeUInt64Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeUInt64(1, this.a);
        C0323g9 c0323g9 = this.f11365b;
        if (c0323g9 != null) {
            codedOutputByteBufferNano.writeMessage(2, c0323g9);
        }
        C0297f9[] c0297f9Arr = this.f11366c;
        if (c0297f9Arr != null && c0297f9Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0297f9[] c0297f9Arr2 = this.f11366c;
                if (i4 >= c0297f9Arr2.length) {
                    break;
                }
                C0297f9 c0297f9 = c0297f9Arr2[i4];
                if (c0297f9 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c0297f9);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
