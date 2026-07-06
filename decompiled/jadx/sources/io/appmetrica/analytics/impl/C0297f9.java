package io.appmetrica.analytics.impl;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.net.HttpStatus;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.f9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0297f9 extends MessageNano {
    public static final int A = 17;
    public static final int B = 18;
    public static final int C = 19;
    public static final int D = 20;
    public static final int E = 21;
    public static final int F = 25;
    public static final int G = 26;
    public static final int H = 27;
    public static final int I = 29;
    public static final int J = 35;
    public static final int K = 38;
    public static final int L = 40;
    public static final int M = 42;
    public static final int N = 0;
    public static final int O = 1;
    public static final int P = 2;
    public static final int Q = 0;
    public static final int R = 1;
    public static final int S = 2;
    public static volatile C0297f9[] T = null;

    /* renamed from: t, reason: collision with root package name */
    public static final int f11263t = 1;

    /* renamed from: u, reason: collision with root package name */
    public static final int f11264u = 2;

    /* renamed from: v, reason: collision with root package name */
    public static final int f11265v = 4;

    /* renamed from: w, reason: collision with root package name */
    public static final int f11266w = 5;

    /* renamed from: x, reason: collision with root package name */
    public static final int f11267x = 7;

    /* renamed from: y, reason: collision with root package name */
    public static final int f11268y = 13;

    /* renamed from: z, reason: collision with root package name */
    public static final int f11269z = 16;
    public long a;

    /* renamed from: b, reason: collision with root package name */
    public long f11270b;

    /* renamed from: c, reason: collision with root package name */
    public int f11271c;

    /* renamed from: d, reason: collision with root package name */
    public String f11272d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f11273e;

    /* renamed from: f, reason: collision with root package name */
    public C0168a9 f11274f;

    /* renamed from: g, reason: collision with root package name */
    public C0271e9 f11275g;

    /* renamed from: h, reason: collision with root package name */
    public String f11276h;

    /* renamed from: i, reason: collision with root package name */
    public int f11277i;

    /* renamed from: j, reason: collision with root package name */
    public int f11278j;

    /* renamed from: k, reason: collision with root package name */
    public int f11279k;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f11280l;

    /* renamed from: m, reason: collision with root package name */
    public int f11281m;

    /* renamed from: n, reason: collision with root package name */
    public long f11282n;

    /* renamed from: o, reason: collision with root package name */
    public long f11283o;

    /* renamed from: p, reason: collision with root package name */
    public int f11284p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f11285q;

    /* renamed from: r, reason: collision with root package name */
    public long f11286r;

    /* renamed from: s, reason: collision with root package name */
    public C0246d9[] f11287s;

    public C0297f9() {
        a();
    }

    public static C0297f9 a(byte[] bArr) {
        return (C0297f9) MessageNano.mergeFrom(new C0297f9(), bArr);
    }

    public static C0297f9 b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0297f9().mergeFrom(codedInputByteBufferNano);
    }

    public static C0297f9[] b() {
        if (T == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (T == null) {
                        T = new C0297f9[0];
                    }
                } finally {
                }
            }
        }
        return T;
    }

    public final C0297f9 a() {
        this.a = 0L;
        this.f11270b = 0L;
        this.f11271c = 0;
        this.f11272d = "";
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f11273e = bArr;
        this.f11274f = null;
        this.f11275g = null;
        this.f11276h = "";
        this.f11277i = 0;
        this.f11278j = 0;
        this.f11279k = -1;
        this.f11280l = bArr;
        this.f11281m = -1;
        this.f11282n = 0L;
        this.f11283o = 0L;
        this.f11284p = 0;
        this.f11285q = false;
        this.f11286r = 1L;
        this.f11287s = C0246d9.b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0297f9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 8:
                    this.a = codedInputByteBufferNano.readUInt64();
                    break;
                case 16:
                    this.f11270b = codedInputByteBufferNano.readUInt64();
                    break;
                case 24:
                    this.f11271c = codedInputByteBufferNano.readUInt32();
                    break;
                case 34:
                    this.f11272d = codedInputByteBufferNano.readString();
                    break;
                case 42:
                    this.f11273e = codedInputByteBufferNano.readBytes();
                    break;
                case 50:
                    if (this.f11274f == null) {
                        this.f11274f = new C0168a9();
                    }
                    codedInputByteBufferNano.readMessage(this.f11274f);
                    break;
                case 58:
                    if (this.f11275g == null) {
                        this.f11275g = new C0271e9();
                    }
                    codedInputByteBufferNano.readMessage(this.f11275g);
                    break;
                case 66:
                    this.f11276h = codedInputByteBufferNano.readString();
                    break;
                case 80:
                    this.f11277i = codedInputByteBufferNano.readUInt32();
                    break;
                case 96:
                    int readInt32 = codedInputByteBufferNano.readInt32();
                    if (readInt32 != 0 && readInt32 != 1 && readInt32 != 2) {
                        break;
                    } else {
                        this.f11278j = readInt32;
                        break;
                    }
                case 104:
                    int readInt322 = codedInputByteBufferNano.readInt32();
                    if (readInt322 != -1 && readInt322 != 0 && readInt322 != 1) {
                        break;
                    } else {
                        this.f11279k = readInt322;
                        break;
                    }
                case 114:
                    this.f11280l = codedInputByteBufferNano.readBytes();
                    break;
                case 120:
                    int readInt323 = codedInputByteBufferNano.readInt32();
                    if (readInt323 != -1 && readInt323 != 0 && readInt323 != 1) {
                        break;
                    } else {
                        this.f11281m = readInt323;
                        break;
                    }
                case 128:
                    this.f11282n = codedInputByteBufferNano.readUInt64();
                    break;
                case Input.Keys.F6 /* 136 */:
                    this.f11283o = codedInputByteBufferNano.readUInt64();
                    break;
                case 176:
                    int readInt324 = codedInputByteBufferNano.readInt32();
                    if (readInt324 != 0 && readInt324 != 1 && readInt324 != 2) {
                        break;
                    } else {
                        this.f11284p = readInt324;
                        break;
                    }
                case Input.Keys.F14 /* 184 */:
                    this.f11285q = codedInputByteBufferNano.readBool();
                    break;
                case Input.Keys.F22 /* 192 */:
                    this.f11286r = codedInputByteBufferNano.readUInt64();
                    break;
                case HttpStatus.SC_ACCEPTED /* 202 */:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, HttpStatus.SC_ACCEPTED);
                    C0246d9[] c0246d9Arr = this.f11287s;
                    int length = c0246d9Arr == null ? 0 : c0246d9Arr.length;
                    int i4 = repeatedFieldArrayLength + length;
                    C0246d9[] c0246d9Arr2 = new C0246d9[i4];
                    if (length != 0) {
                        System.arraycopy(c0246d9Arr, 0, c0246d9Arr2, 0, length);
                    }
                    while (length < i4 - 1) {
                        C0246d9 c0246d9 = new C0246d9();
                        c0246d9Arr2[length] = c0246d9;
                        codedInputByteBufferNano.readMessage(c0246d9);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    C0246d9 c0246d92 = new C0246d9();
                    c0246d9Arr2[length] = c0246d92;
                    codedInputByteBufferNano.readMessage(c0246d92);
                    this.f11287s = c0246d9Arr2;
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, readTag)) {
                        return this;
                    }
                    break;
            }
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int computeUInt32Size = CodedOutputByteBufferNano.computeUInt32Size(3, this.f11271c) + CodedOutputByteBufferNano.computeUInt64Size(2, this.f11270b) + CodedOutputByteBufferNano.computeUInt64Size(1, this.a) + super.computeSerializedSize();
        if (!this.f11272d.equals("")) {
            computeUInt32Size += CodedOutputByteBufferNano.computeStringSize(4, this.f11272d);
        }
        byte[] bArr = this.f11273e;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            computeUInt32Size += CodedOutputByteBufferNano.computeBytesSize(5, this.f11273e);
        }
        C0168a9 c0168a9 = this.f11274f;
        if (c0168a9 != null) {
            computeUInt32Size += CodedOutputByteBufferNano.computeMessageSize(6, c0168a9);
        }
        C0271e9 c0271e9 = this.f11275g;
        if (c0271e9 != null) {
            computeUInt32Size += CodedOutputByteBufferNano.computeMessageSize(7, c0271e9);
        }
        if (!this.f11276h.equals("")) {
            computeUInt32Size += CodedOutputByteBufferNano.computeStringSize(8, this.f11276h);
        }
        int i4 = this.f11277i;
        if (i4 != 0) {
            computeUInt32Size += CodedOutputByteBufferNano.computeUInt32Size(10, i4);
        }
        int i5 = this.f11278j;
        if (i5 != 0) {
            computeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(12, i5);
        }
        int i6 = this.f11279k;
        if (i6 != -1) {
            computeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(13, i6);
        }
        if (!Arrays.equals(this.f11280l, bArr2)) {
            computeUInt32Size += CodedOutputByteBufferNano.computeBytesSize(14, this.f11280l);
        }
        int i7 = this.f11281m;
        if (i7 != -1) {
            computeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(15, i7);
        }
        long j2 = this.f11282n;
        if (j2 != 0) {
            computeUInt32Size += CodedOutputByteBufferNano.computeUInt64Size(16, j2);
        }
        long j4 = this.f11283o;
        if (j4 != 0) {
            computeUInt32Size += CodedOutputByteBufferNano.computeUInt64Size(17, j4);
        }
        int i8 = this.f11284p;
        if (i8 != 0) {
            computeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(22, i8);
        }
        boolean z4 = this.f11285q;
        if (z4) {
            computeUInt32Size += CodedOutputByteBufferNano.computeBoolSize(23, z4);
        }
        long j5 = this.f11286r;
        if (j5 != 1) {
            computeUInt32Size += CodedOutputByteBufferNano.computeUInt64Size(24, j5);
        }
        C0246d9[] c0246d9Arr = this.f11287s;
        if (c0246d9Arr != null && c0246d9Arr.length > 0) {
            int i9 = 0;
            while (true) {
                C0246d9[] c0246d9Arr2 = this.f11287s;
                if (i9 >= c0246d9Arr2.length) {
                    break;
                }
                C0246d9 c0246d9 = c0246d9Arr2[i9];
                if (c0246d9 != null) {
                    computeUInt32Size = CodedOutputByteBufferNano.computeMessageSize(25, c0246d9) + computeUInt32Size;
                }
                i9++;
            }
        }
        return computeUInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        codedOutputByteBufferNano.writeUInt64(1, this.a);
        codedOutputByteBufferNano.writeUInt64(2, this.f11270b);
        codedOutputByteBufferNano.writeUInt32(3, this.f11271c);
        if (!this.f11272d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f11272d);
        }
        byte[] bArr = this.f11273e;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f11273e);
        }
        C0168a9 c0168a9 = this.f11274f;
        if (c0168a9 != null) {
            codedOutputByteBufferNano.writeMessage(6, c0168a9);
        }
        C0271e9 c0271e9 = this.f11275g;
        if (c0271e9 != null) {
            codedOutputByteBufferNano.writeMessage(7, c0271e9);
        }
        if (!this.f11276h.equals("")) {
            codedOutputByteBufferNano.writeString(8, this.f11276h);
        }
        int i4 = this.f11277i;
        if (i4 != 0) {
            codedOutputByteBufferNano.writeUInt32(10, i4);
        }
        int i5 = this.f11278j;
        if (i5 != 0) {
            codedOutputByteBufferNano.writeInt32(12, i5);
        }
        int i6 = this.f11279k;
        if (i6 != -1) {
            codedOutputByteBufferNano.writeInt32(13, i6);
        }
        if (!Arrays.equals(this.f11280l, bArr2)) {
            codedOutputByteBufferNano.writeBytes(14, this.f11280l);
        }
        int i7 = this.f11281m;
        if (i7 != -1) {
            codedOutputByteBufferNano.writeInt32(15, i7);
        }
        long j2 = this.f11282n;
        if (j2 != 0) {
            codedOutputByteBufferNano.writeUInt64(16, j2);
        }
        long j4 = this.f11283o;
        if (j4 != 0) {
            codedOutputByteBufferNano.writeUInt64(17, j4);
        }
        int i8 = this.f11284p;
        if (i8 != 0) {
            codedOutputByteBufferNano.writeInt32(22, i8);
        }
        boolean z4 = this.f11285q;
        if (z4) {
            codedOutputByteBufferNano.writeBool(23, z4);
        }
        long j5 = this.f11286r;
        if (j5 != 1) {
            codedOutputByteBufferNano.writeUInt64(24, j5);
        }
        C0246d9[] c0246d9Arr = this.f11287s;
        if (c0246d9Arr != null && c0246d9Arr.length > 0) {
            int i9 = 0;
            while (true) {
                C0246d9[] c0246d9Arr2 = this.f11287s;
                if (i9 >= c0246d9Arr2.length) {
                    break;
                }
                C0246d9 c0246d9 = c0246d9Arr2[i9];
                if (c0246d9 != null) {
                    codedOutputByteBufferNano.writeMessage(25, c0246d9);
                }
                i9++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
