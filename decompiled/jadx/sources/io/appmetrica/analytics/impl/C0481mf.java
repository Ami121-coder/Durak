package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.mf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0481mf extends MessageNano {

    /* renamed from: c, reason: collision with root package name */
    public static final int f11667c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static final int f11668d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static final int f11669e = 2;

    /* renamed from: f, reason: collision with root package name */
    public static final int f11670f = 3;

    /* renamed from: g, reason: collision with root package name */
    public static volatile C0481mf[] f11671g;
    public C0431kf a;

    /* renamed from: b, reason: collision with root package name */
    public C0456lf[] f11672b;

    public C0481mf() {
        a();
    }

    public static C0481mf a(byte[] bArr) {
        return (C0481mf) MessageNano.mergeFrom(new C0481mf(), bArr);
    }

    public static C0481mf b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0481mf().mergeFrom(codedInputByteBufferNano);
    }

    public static C0481mf[] b() {
        if (f11671g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f11671g == null) {
                        f11671g = new C0481mf[0];
                    }
                } finally {
                }
            }
        }
        return f11671g;
    }

    public final C0481mf a() {
        this.a = null;
        this.f11672b = C0456lf.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0481mf mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.a == null) {
                    this.a = new C0431kf();
                }
                codedInputByteBufferNano.readMessage(this.a);
            } else if (readTag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C0456lf[] c0456lfArr = this.f11672b;
                int length = c0456lfArr == null ? 0 : c0456lfArr.length;
                int i4 = repeatedFieldArrayLength + length;
                C0456lf[] c0456lfArr2 = new C0456lf[i4];
                if (length != 0) {
                    System.arraycopy(c0456lfArr, 0, c0456lfArr2, 0, length);
                }
                while (length < i4 - 1) {
                    C0456lf c0456lf = new C0456lf();
                    c0456lfArr2[length] = c0456lf;
                    codedInputByteBufferNano.readMessage(c0456lf);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C0456lf c0456lf2 = new C0456lf();
                c0456lfArr2[length] = c0456lf2;
                codedInputByteBufferNano.readMessage(c0456lf2);
                this.f11672b = c0456lfArr2;
            } else if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                return this;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        C0431kf c0431kf = this.a;
        if (c0431kf != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c0431kf);
        }
        C0456lf[] c0456lfArr = this.f11672b;
        if (c0456lfArr != null && c0456lfArr.length > 0) {
            int i4 = 0;
            while (true) {
                C0456lf[] c0456lfArr2 = this.f11672b;
                if (i4 >= c0456lfArr2.length) {
                    break;
                }
                C0456lf c0456lf = c0456lfArr2[i4];
                if (c0456lf != null) {
                    computeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c0456lf) + computeSerializedSize;
                }
                i4++;
            }
        }
        return computeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        C0431kf c0431kf = this.a;
        if (c0431kf != null) {
            codedOutputByteBufferNano.writeMessage(1, c0431kf);
        }
        C0456lf[] c0456lfArr = this.f11672b;
        if (c0456lfArr != null && c0456lfArr.length > 0) {
            int i4 = 0;
            while (true) {
                C0456lf[] c0456lfArr2 = this.f11672b;
                if (i4 >= c0456lfArr2.length) {
                    break;
                }
                C0456lf c0456lf = c0456lfArr2[i4];
                if (c0456lf != null) {
                    codedOutputByteBufferNano.writeMessage(2, c0456lf);
                }
                i4++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
