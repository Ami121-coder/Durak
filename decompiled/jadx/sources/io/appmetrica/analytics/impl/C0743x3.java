package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.x3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0743x3 extends MessageNano {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0743x3[] f12154b;
    public C0718w3[] a;

    public C0743x3() {
        a();
    }

    public static C0743x3 a(byte[] bArr) {
        return (C0743x3) MessageNano.mergeFrom(new C0743x3(), bArr);
    }

    public static C0743x3 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0743x3().mergeFrom(codedInputByteBufferNano);
    }

    public static C0743x3[] b() {
        if (f12154b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f12154b == null) {
                        f12154b = new C0743x3[0];
                    }
                } finally {
                }
            }
        }
        return f12154b;
    }

    public final C0743x3 a() {
        this.a = C0718w3.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0743x3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C0718w3[] c0718w3Arr = this.a;
                int length = c0718w3Arr == null ? 0 : c0718w3Arr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0718w3[] c0718w3Arr2 = new C0718w3[i4];
                if (length != 0) {
                    System.arraycopy(c0718w3Arr, 0, c0718w3Arr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0718w3 c0718w3 = new C0718w3();
                    c0718w3Arr2[length] = c0718w3;
                    codedInputByteBufferNano.readMessage(c0718w3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0718w3 c0718w32 = new C0718w3();
                c0718w3Arr2[length] = c0718w32;
                codedInputByteBufferNano.readMessage(c0718w32);
                this.a = c0718w3Arr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0718w3[] c0718w3Arr = this.a;
        if (c0718w3Arr != null && c0718w3Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0718w3[] c0718w3Arr2 = this.a;
                if (i4 >= c0718w3Arr2.length) {
                    break;
                }
                C0718w3 c0718w3 = c0718w3Arr2[i4];
                if (c0718w3 != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c0718w3) + computeSerializedSize;
                }
                i4++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0718w3[] c0718w3Arr = this.a;
        if (c0718w3Arr != null && c0718w3Arr.length > 0) {
            int i4 = 0;
            while (true) {
                C0718w3[] c0718w3Arr2 = this.a;
                if (i4 >= c0718w3Arr2.length) {
                    break;
                }
                C0718w3 c0718w3 = c0718w3Arr2[i4];
                if (c0718w3 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c0718w3);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
