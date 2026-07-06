package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.y3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0768y3 extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static final int f12202c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f12203d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f12204e = 2;

    /* renamed from: f, reason: collision with root package name */
    public static final int f12205f = 3;

    /* renamed from: g, reason: collision with root package name */
    public static volatile C0768y3[] f12206g;
    public C0693v3 a;

    /* renamed from: b, reason: collision with root package name */
    public C0693v3[] f12207b;

    public C0768y3() {
        a();
    }

    public static C0768y3 a(byte[] bArr) {
        return (C0768y3) MessageNano.mergeFrom(new C0768y3(), bArr);
    }

    public static C0768y3 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0768y3().mergeFrom(codedInputByteBufferNano);
    }

    public static C0768y3[] b() {
        if (f12206g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12206g == null) {
                        f12206g = new C0768y3[0];
                    }
                } finally {
                }
            }
        }
        return f12206g;
    }

    public final C0768y3 a() {
        this.a = null;
        this.f12207b = C0693v3.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0768y3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new C0693v3();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (readTag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0693v3[] c0693v3Arr = this.f12207b;
                int length = c0693v3Arr == null ? 0 : c0693v3Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0693v3[] c0693v3Arr2 = new C0693v3[i4];
                if (length != 0) {
                    System.arraycopy(c0693v3Arr, 0, c0693v3Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0693v3 c0693v3 = new C0693v3();
                    c0693v3Arr2[length] = c0693v3;
                    codedInputByteBufferNano.readMessage(c0693v3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0693v3 c0693v32 = new C0693v3();
                c0693v3Arr2[length] = c0693v32;
                codedInputByteBufferNano.readMessage(c0693v32);
                this.f12207b = c0693v3Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0693v3 c0693v3 = this.a;
        if (c0693v3 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0693v3);
        }
        C0693v3[] c0693v3Arr = this.f12207b;
        if (c0693v3Arr != null && c0693v3Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0693v3[] c0693v3Arr2 = this.f12207b;
                if (i4 >= c0693v3Arr2.length) {
                    break;
                }
                C0693v3 c0693v32 = c0693v3Arr2[i4];
                if (c0693v32 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c0693v32) + computeSerializedSize;
                }
                i4++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0693v3 c0693v3 = this.a;
        if (c0693v3 != null) {
            codedOutputByteBufferNano.writeMessage(1, c0693v3);
        }
        C0693v3[] c0693v3Arr = this.f12207b;
        if (c0693v3Arr != null && c0693v3Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0693v3[] c0693v3Arr2 = this.f12207b;
                if (i4 >= c0693v3Arr2.length) {
                    break;
                }
                C0693v3 c0693v32 = c0693v3Arr2[i4];
                if (c0693v32 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0693v32);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
