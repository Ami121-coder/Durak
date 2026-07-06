package io.appmetrica.analytics.impl;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.net.HttpStatus;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;

/* renamed from: io.appmetrica.analytics.impl.vm, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0712vm extends MessageNano {
    public static final int D = -1;
    public static final int E = 0;
    public static final int F = 1;
    public static volatile C0712vm[] G;
    public C0662tm A;
    public C0612rm[] B;
    public C0563pm C;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public long f12089b;

    /* renamed from: c, reason: collision with root package name */
    public String[] f12090c;

    /* renamed from: d, reason: collision with root package name */
    public String f12091d;

    /* renamed from: e, reason: collision with root package name */
    public String f12092e;

    /* renamed from: f, reason: collision with root package name */
    public String[] f12093f;

    /* renamed from: g, reason: collision with root package name */
    public String[] f12094g;

    /* renamed from: h, reason: collision with root package name */
    public C0538om[] f12095h;

    /* renamed from: i, reason: collision with root package name */
    public C0588qm f12096i;

    /* renamed from: j, reason: collision with root package name */
    public String f12097j;

    /* renamed from: k, reason: collision with root package name */
    public String f12098k;

    /* renamed from: l, reason: collision with root package name */
    public String f12099l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12100m;

    /* renamed from: n, reason: collision with root package name */
    public String f12101n;

    /* renamed from: o, reason: collision with root package name */
    public String[] f12102o;

    /* renamed from: p, reason: collision with root package name */
    public C0687um f12103p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f12104q;

    /* renamed from: r, reason: collision with root package name */
    public String f12105r;

    /* renamed from: s, reason: collision with root package name */
    public long f12106s;

    /* renamed from: t, reason: collision with root package name */
    public long f12107t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f12108u;

    /* renamed from: v, reason: collision with root package name */
    public C0637sm f12109v;

    /* renamed from: w, reason: collision with root package name */
    public int f12110w;

    /* renamed from: x, reason: collision with root package name */
    public int f12111x;

    /* renamed from: y, reason: collision with root package name */
    public C0513nm f12112y;

    /* renamed from: z, reason: collision with root package name */
    public C0488mm f12113z;

    public C0712vm() {
        a();
    }

    public static C0712vm a(byte[] bArr) {
        return (C0712vm) MessageNano.mergeFrom(new C0712vm(), bArr);
    }

    public static C0712vm b(CodedInputByteBufferNano codedInputByteBufferNano) {
        return new C0712vm().mergeFrom(codedInputByteBufferNano);
    }

    public static C0712vm[] b() {
        if (G == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (G == null) {
                        G = new C0712vm[0];
                    }
                } finally {
                }
            }
        }
        return G;
    }

    public final C0712vm a() {
        this.a = "";
        this.f12089b = 0L;
        String[] strArr = WireFormatNano.EMPTY_STRING_ARRAY;
        this.f12090c = strArr;
        this.f12091d = "";
        this.f12092e = "";
        this.f12093f = strArr;
        this.f12094g = strArr;
        this.f12095h = C0538om.b();
        this.f12096i = null;
        this.f12097j = "";
        this.f12098k = "";
        this.f12099l = "";
        this.f12100m = false;
        this.f12101n = "";
        this.f12102o = strArr;
        this.f12103p = null;
        this.f12104q = false;
        this.f12105r = "";
        this.f12106s = 0L;
        this.f12107t = 0L;
        this.f12108u = false;
        this.f12109v = null;
        this.f12110w = 600;
        this.f12111x = 1;
        this.f12112y = null;
        this.f12113z = null;
        this.A = null;
        this.B = C0612rm.b();
        this.C = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0712vm mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) {
        while (true) {
            int readTag = codedInputByteBufferNano.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    this.a = codedInputByteBufferNano.readString();
                    break;
                case 16:
                    this.f12089b = codedInputByteBufferNano.readInt64();
                    break;
                case 26:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                    String[] strArr = this.f12090c;
                    int length = strArr == null ? 0 : strArr.length;
                    int i4 = repeatedFieldArrayLength + length;
                    String[] strArr2 = new String[i4];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i4 - 1) {
                        strArr2[length] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    strArr2[length] = codedInputByteBufferNano.readString();
                    this.f12090c = strArr2;
                    break;
                case 34:
                    this.f12091d = codedInputByteBufferNano.readString();
                    break;
                case 42:
                    this.f12092e = codedInputByteBufferNano.readString();
                    break;
                case 50:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 50);
                    String[] strArr3 = this.f12093f;
                    int length2 = strArr3 == null ? 0 : strArr3.length;
                    int i5 = repeatedFieldArrayLength2 + length2;
                    String[] strArr4 = new String[i5];
                    if (length2 != 0) {
                        System.arraycopy(strArr3, 0, strArr4, 0, length2);
                    }
                    while (length2 < i5 - 1) {
                        strArr4[length2] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length2++;
                    }
                    strArr4[length2] = codedInputByteBufferNano.readString();
                    this.f12093f = strArr4;
                    break;
                case 58:
                    int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                    String[] strArr5 = this.f12094g;
                    int length3 = strArr5 == null ? 0 : strArr5.length;
                    int i6 = repeatedFieldArrayLength3 + length3;
                    String[] strArr6 = new String[i6];
                    if (length3 != 0) {
                        System.arraycopy(strArr5, 0, strArr6, 0, length3);
                    }
                    while (length3 < i6 - 1) {
                        strArr6[length3] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length3++;
                    }
                    strArr6[length3] = codedInputByteBufferNano.readString();
                    this.f12094g = strArr6;
                    break;
                case 66:
                    int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 66);
                    C0538om[] c0538omArr = this.f12095h;
                    int length4 = c0538omArr == null ? 0 : c0538omArr.length;
                    int i7 = repeatedFieldArrayLength4 + length4;
                    C0538om[] c0538omArr2 = new C0538om[i7];
                    if (length4 != 0) {
                        System.arraycopy(c0538omArr, 0, c0538omArr2, 0, length4);
                    }
                    while (length4 < i7 - 1) {
                        C0538om c0538om = new C0538om();
                        c0538omArr2[length4] = c0538om;
                        codedInputByteBufferNano.readMessage(c0538om);
                        codedInputByteBufferNano.readTag();
                        length4++;
                    }
                    C0538om c0538om2 = new C0538om();
                    c0538omArr2[length4] = c0538om2;
                    codedInputByteBufferNano.readMessage(c0538om2);
                    this.f12095h = c0538omArr2;
                    break;
                case 74:
                    if (this.f12096i == null) {
                        this.f12096i = new C0588qm();
                    }
                    codedInputByteBufferNano.readMessage(this.f12096i);
                    break;
                case 82:
                    this.f12097j = codedInputByteBufferNano.readString();
                    break;
                case 90:
                    this.f12098k = codedInputByteBufferNano.readString();
                    break;
                case 98:
                    this.f12099l = codedInputByteBufferNano.readString();
                    break;
                case 104:
                    this.f12100m = codedInputByteBufferNano.readBool();
                    break;
                case 114:
                    this.f12101n = codedInputByteBufferNano.readString();
                    break;
                case 122:
                    int repeatedFieldArrayLength5 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 122);
                    String[] strArr7 = this.f12102o;
                    int length5 = strArr7 == null ? 0 : strArr7.length;
                    int i8 = repeatedFieldArrayLength5 + length5;
                    String[] strArr8 = new String[i8];
                    if (length5 != 0) {
                        System.arraycopy(strArr7, 0, strArr8, 0, length5);
                    }
                    while (length5 < i8 - 1) {
                        strArr8[length5] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length5++;
                    }
                    strArr8[length5] = codedInputByteBufferNano.readString();
                    this.f12102o = strArr8;
                    break;
                case Input.Keys.CONTROL_RIGHT /* 130 */:
                    if (this.f12103p == null) {
                        this.f12103p = new C0687um();
                    }
                    codedInputByteBufferNano.readMessage(this.f12103p);
                    break;
                case Input.Keys.F6 /* 136 */:
                    this.f12104q = codedInputByteBufferNano.readBool();
                    break;
                case Input.Keys.NUMPAD_LEFT_PAREN /* 162 */:
                    this.f12105r = codedInputByteBufferNano.readString();
                    break;
                case 168:
                    this.f12106s = codedInputByteBufferNano.readInt64();
                    break;
                case 176:
                    this.f12107t = codedInputByteBufferNano.readInt64();
                    break;
                case Input.Keys.F14 /* 184 */:
                    this.f12108u = codedInputByteBufferNano.readBool();
                    break;
                case Input.Keys.F24 /* 194 */:
                    if (this.f12109v == null) {
                        this.f12109v = new C0637sm();
                    }
                    codedInputByteBufferNano.readMessage(this.f12109v);
                    break;
                case HttpStatus.SC_OK /* 200 */:
                    this.f12110w = codedInputByteBufferNano.readInt32();
                    break;
                case 208:
                    this.f12111x = codedInputByteBufferNano.readInt32();
                    break;
                case 218:
                    if (this.f12112y == null) {
                        this.f12112y = new C0513nm();
                    }
                    codedInputByteBufferNano.readMessage(this.f12112y);
                    break;
                case 234:
                    if (this.f12113z == null) {
                        this.f12113z = new C0488mm();
                    }
                    codedInputByteBufferNano.readMessage(this.f12113z);
                    break;
                case 242:
                    if (this.A == null) {
                        this.A = new C0662tm();
                    }
                    codedInputByteBufferNano.readMessage(this.A);
                    break;
                case 250:
                    int repeatedFieldArrayLength6 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 250);
                    C0612rm[] c0612rmArr = this.B;
                    int length6 = c0612rmArr == null ? 0 : c0612rmArr.length;
                    int i9 = repeatedFieldArrayLength6 + length6;
                    C0612rm[] c0612rmArr2 = new C0612rm[i9];
                    if (length6 != 0) {
                        System.arraycopy(c0612rmArr, 0, c0612rmArr2, 0, length6);
                    }
                    while (length6 < i9 - 1) {
                        C0612rm c0612rm = new C0612rm();
                        c0612rmArr2[length6] = c0612rm;
                        codedInputByteBufferNano.readMessage(c0612rm);
                        codedInputByteBufferNano.readTag();
                        length6++;
                    }
                    C0612rm c0612rm2 = new C0612rm();
                    c0612rmArr2[length6] = c0612rm2;
                    codedInputByteBufferNano.readMessage(c0612rm2);
                    this.B = c0612rmArr2;
                    break;
                case 258:
                    if (this.C == null) {
                        this.C = new C0563pm();
                    }
                    codedInputByteBufferNano.readMessage(this.C);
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
        int computeSerializedSize = super.computeSerializedSize();
        if (!this.a.equals("")) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.a);
        }
        int computeInt64Size = CodedOutputByteBufferNano.computeInt64Size(2, this.f12089b) + computeSerializedSize;
        String[] strArr = this.f12090c;
        int i4 = 0;
        if (strArr != null && strArr.length > 0) {
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                String[] strArr2 = this.f12090c;
                if (i5 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i5];
                if (str != null) {
                    i7++;
                    i6 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                }
                i5++;
            }
            computeInt64Size = computeInt64Size + i6 + i7;
        }
        if (!this.f12091d.equals("")) {
            computeInt64Size += CodedOutputByteBufferNano.computeStringSize(4, this.f12091d);
        }
        if (!this.f12092e.equals("")) {
            computeInt64Size += CodedOutputByteBufferNano.computeStringSize(5, this.f12092e);
        }
        String[] strArr3 = this.f12093f;
        if (strArr3 != null && strArr3.length > 0) {
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                String[] strArr4 = this.f12093f;
                if (i8 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i8];
                if (str2 != null) {
                    i10++;
                    i9 += CodedOutputByteBufferNano.computeStringSizeNoTag(str2);
                }
                i8++;
            }
            computeInt64Size = computeInt64Size + i9 + i10;
        }
        String[] strArr5 = this.f12094g;
        if (strArr5 != null && strArr5.length > 0) {
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                String[] strArr6 = this.f12094g;
                if (i11 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i11];
                if (str3 != null) {
                    i13++;
                    i12 += CodedOutputByteBufferNano.computeStringSizeNoTag(str3);
                }
                i11++;
            }
            computeInt64Size = computeInt64Size + i12 + i13;
        }
        C0538om[] c0538omArr = this.f12095h;
        if (c0538omArr != null && c0538omArr.length > 0) {
            int i14 = 0;
            while (true) {
                C0538om[] c0538omArr2 = this.f12095h;
                if (i14 >= c0538omArr2.length) {
                    break;
                }
                C0538om c0538om = c0538omArr2[i14];
                if (c0538om != null) {
                    computeInt64Size = CodedOutputByteBufferNano.computeMessageSize(8, c0538om) + computeInt64Size;
                }
                i14++;
            }
        }
        C0588qm c0588qm = this.f12096i;
        if (c0588qm != null) {
            computeInt64Size += CodedOutputByteBufferNano.computeMessageSize(9, c0588qm);
        }
        if (!this.f12097j.equals("")) {
            computeInt64Size += CodedOutputByteBufferNano.computeStringSize(10, this.f12097j);
        }
        if (!this.f12098k.equals("")) {
            computeInt64Size += CodedOutputByteBufferNano.computeStringSize(11, this.f12098k);
        }
        if (!this.f12099l.equals("")) {
            computeInt64Size += CodedOutputByteBufferNano.computeStringSize(12, this.f12099l);
        }
        int computeBoolSize = CodedOutputByteBufferNano.computeBoolSize(13, this.f12100m) + computeInt64Size;
        if (!this.f12101n.equals("")) {
            computeBoolSize += CodedOutputByteBufferNano.computeStringSize(14, this.f12101n);
        }
        String[] strArr7 = this.f12102o;
        if (strArr7 != null && strArr7.length > 0) {
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                String[] strArr8 = this.f12102o;
                if (i15 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i15];
                if (str4 != null) {
                    i17++;
                    i16 += CodedOutputByteBufferNano.computeStringSizeNoTag(str4);
                }
                i15++;
            }
            computeBoolSize = computeBoolSize + i16 + i17;
        }
        C0687um c0687um = this.f12103p;
        if (c0687um != null) {
            computeBoolSize += CodedOutputByteBufferNano.computeMessageSize(16, c0687um);
        }
        boolean z4 = this.f12104q;
        if (z4) {
            computeBoolSize += CodedOutputByteBufferNano.computeBoolSize(17, z4);
        }
        if (!this.f12105r.equals("")) {
            computeBoolSize += CodedOutputByteBufferNano.computeStringSize(20, this.f12105r);
        }
        int computeInt64Size2 = CodedOutputByteBufferNano.computeInt64Size(22, this.f12107t) + CodedOutputByteBufferNano.computeInt64Size(21, this.f12106s) + computeBoolSize;
        boolean z5 = this.f12108u;
        if (z5) {
            computeInt64Size2 += CodedOutputByteBufferNano.computeBoolSize(23, z5);
        }
        C0637sm c0637sm = this.f12109v;
        if (c0637sm != null) {
            computeInt64Size2 += CodedOutputByteBufferNano.computeMessageSize(24, c0637sm);
        }
        int computeInt32Size = CodedOutputByteBufferNano.computeInt32Size(26, this.f12111x) + CodedOutputByteBufferNano.computeInt32Size(25, this.f12110w) + computeInt64Size2;
        C0513nm c0513nm = this.f12112y;
        if (c0513nm != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(27, c0513nm);
        }
        C0488mm c0488mm = this.f12113z;
        if (c0488mm != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(29, c0488mm);
        }
        C0662tm c0662tm = this.A;
        if (c0662tm != null) {
            computeInt32Size += CodedOutputByteBufferNano.computeMessageSize(30, c0662tm);
        }
        C0612rm[] c0612rmArr = this.B;
        if (c0612rmArr != null && c0612rmArr.length > 0) {
            while (true) {
                C0612rm[] c0612rmArr2 = this.B;
                if (i4 >= c0612rmArr2.length) {
                    break;
                }
                C0612rm c0612rm = c0612rmArr2[i4];
                if (c0612rm != null) {
                    computeInt32Size = CodedOutputByteBufferNano.computeMessageSize(31, c0612rm) + computeInt32Size;
                }
                i4++;
            }
        }
        C0563pm c0563pm = this.C;
        return c0563pm != null ? computeInt32Size + CodedOutputByteBufferNano.computeMessageSize(32, c0563pm) : computeInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) {
        if (!this.a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.a);
        }
        codedOutputByteBufferNano.writeInt64(2, this.f12089b);
        String[] strArr = this.f12090c;
        int i4 = 0;
        if (strArr != null && strArr.length > 0) {
            int i5 = 0;
            while (true) {
                String[] strArr2 = this.f12090c;
                if (i5 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i5];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(3, str);
                }
                i5++;
            }
        }
        if (!this.f12091d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f12091d);
        }
        if (!this.f12092e.equals("")) {
            codedOutputByteBufferNano.writeString(5, this.f12092e);
        }
        String[] strArr3 = this.f12093f;
        if (strArr3 != null && strArr3.length > 0) {
            int i6 = 0;
            while (true) {
                String[] strArr4 = this.f12093f;
                if (i6 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i6];
                if (str2 != null) {
                    codedOutputByteBufferNano.writeString(6, str2);
                }
                i6++;
            }
        }
        String[] strArr5 = this.f12094g;
        if (strArr5 != null && strArr5.length > 0) {
            int i7 = 0;
            while (true) {
                String[] strArr6 = this.f12094g;
                if (i7 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i7];
                if (str3 != null) {
                    codedOutputByteBufferNano.writeString(7, str3);
                }
                i7++;
            }
        }
        C0538om[] c0538omArr = this.f12095h;
        if (c0538omArr != null && c0538omArr.length > 0) {
            int i8 = 0;
            while (true) {
                C0538om[] c0538omArr2 = this.f12095h;
                if (i8 >= c0538omArr2.length) {
                    break;
                }
                C0538om c0538om = c0538omArr2[i8];
                if (c0538om != null) {
                    codedOutputByteBufferNano.writeMessage(8, c0538om);
                }
                i8++;
            }
        }
        C0588qm c0588qm = this.f12096i;
        if (c0588qm != null) {
            codedOutputByteBufferNano.writeMessage(9, c0588qm);
        }
        if (!this.f12097j.equals("")) {
            codedOutputByteBufferNano.writeString(10, this.f12097j);
        }
        if (!this.f12098k.equals("")) {
            codedOutputByteBufferNano.writeString(11, this.f12098k);
        }
        if (!this.f12099l.equals("")) {
            codedOutputByteBufferNano.writeString(12, this.f12099l);
        }
        codedOutputByteBufferNano.writeBool(13, this.f12100m);
        if (!this.f12101n.equals("")) {
            codedOutputByteBufferNano.writeString(14, this.f12101n);
        }
        String[] strArr7 = this.f12102o;
        if (strArr7 != null && strArr7.length > 0) {
            int i9 = 0;
            while (true) {
                String[] strArr8 = this.f12102o;
                if (i9 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i9];
                if (str4 != null) {
                    codedOutputByteBufferNano.writeString(15, str4);
                }
                i9++;
            }
        }
        C0687um c0687um = this.f12103p;
        if (c0687um != null) {
            codedOutputByteBufferNano.writeMessage(16, c0687um);
        }
        boolean z4 = this.f12104q;
        if (z4) {
            codedOutputByteBufferNano.writeBool(17, z4);
        }
        if (!this.f12105r.equals("")) {
            codedOutputByteBufferNano.writeString(20, this.f12105r);
        }
        codedOutputByteBufferNano.writeInt64(21, this.f12106s);
        codedOutputByteBufferNano.writeInt64(22, this.f12107t);
        boolean z5 = this.f12108u;
        if (z5) {
            codedOutputByteBufferNano.writeBool(23, z5);
        }
        C0637sm c0637sm = this.f12109v;
        if (c0637sm != null) {
            codedOutputByteBufferNano.writeMessage(24, c0637sm);
        }
        codedOutputByteBufferNano.writeInt32(25, this.f12110w);
        codedOutputByteBufferNano.writeInt32(26, this.f12111x);
        C0513nm c0513nm = this.f12112y;
        if (c0513nm != null) {
            codedOutputByteBufferNano.writeMessage(27, c0513nm);
        }
        C0488mm c0488mm = this.f12113z;
        if (c0488mm != null) {
            codedOutputByteBufferNano.writeMessage(29, c0488mm);
        }
        C0662tm c0662tm = this.A;
        if (c0662tm != null) {
            codedOutputByteBufferNano.writeMessage(30, c0662tm);
        }
        C0612rm[] c0612rmArr = this.B;
        if (c0612rmArr != null && c0612rmArr.length > 0) {
            while (true) {
                C0612rm[] c0612rmArr2 = this.B;
                if (i4 >= c0612rmArr2.length) {
                    break;
                }
                C0612rm c0612rm = c0612rmArr2[i4];
                if (c0612rm != null) {
                    codedOutputByteBufferNano.writeMessage(31, c0612rm);
                }
                i4++;
            }
        }
        C0563pm c0563pm = this.C;
        if (c0563pm != null) {
            codedOutputByteBufferNano.writeMessage(32, c0563pm);
        }
        super.writeTo(codedOutputByteBufferNano);
    }
}
