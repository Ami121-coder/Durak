package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class FieldType {
    public static final FieldType A;
    public static final FieldType B;
    public static final FieldType C;
    public static final FieldType D;
    public static final FieldType E;
    public static final FieldType F;
    public static final FieldType G;
    public static final FieldType H;
    public static final FieldType I;
    public static final FieldType J;
    public static final FieldType K;
    public static final FieldType L;
    public static final FieldType M;
    public static final FieldType N;
    public static final FieldType O;
    public static final FieldType P;
    public static final FieldType Q;
    public static final FieldType R;
    public static final FieldType S;
    public static final FieldType T;
    public static final FieldType U;
    public static final FieldType V;
    public static final FieldType W;
    public static final FieldType X;
    public static final FieldType Y;
    public static final FieldType Z;

    /* renamed from: a0, reason: collision with root package name */
    private static final FieldType[] f4896a0;

    /* renamed from: b, reason: collision with root package name */
    public static final FieldType f4897b;

    /* renamed from: b0, reason: collision with root package name */
    private static final Type[] f4898b0;

    /* renamed from: c, reason: collision with root package name */
    public static final FieldType f4899c;

    /* renamed from: c0, reason: collision with root package name */
    private static final /* synthetic */ FieldType[] f4900c0;

    /* renamed from: d, reason: collision with root package name */
    public static final FieldType f4901d;

    /* renamed from: e, reason: collision with root package name */
    public static final FieldType f4902e;

    /* renamed from: f, reason: collision with root package name */
    public static final FieldType f4903f;

    /* renamed from: g, reason: collision with root package name */
    public static final FieldType f4904g;

    /* renamed from: h, reason: collision with root package name */
    public static final FieldType f4905h;

    /* renamed from: i, reason: collision with root package name */
    public static final FieldType f4906i;

    /* renamed from: j, reason: collision with root package name */
    public static final FieldType f4907j;

    /* renamed from: k, reason: collision with root package name */
    public static final FieldType f4908k;

    /* renamed from: l, reason: collision with root package name */
    public static final FieldType f4909l;

    /* renamed from: m, reason: collision with root package name */
    public static final FieldType f4910m;

    /* renamed from: n, reason: collision with root package name */
    public static final FieldType f4911n;

    /* renamed from: o, reason: collision with root package name */
    public static final FieldType f4912o;

    /* renamed from: p, reason: collision with root package name */
    public static final FieldType f4913p;

    /* renamed from: q, reason: collision with root package name */
    public static final FieldType f4914q;

    /* renamed from: r, reason: collision with root package name */
    public static final FieldType f4915r;

    /* renamed from: s, reason: collision with root package name */
    public static final FieldType f4916s;

    /* renamed from: t, reason: collision with root package name */
    public static final FieldType f4917t;

    /* renamed from: u, reason: collision with root package name */
    public static final FieldType f4918u;

    /* renamed from: v, reason: collision with root package name */
    public static final FieldType f4919v;

    /* renamed from: w, reason: collision with root package name */
    public static final FieldType f4920w;

    /* renamed from: x, reason: collision with root package name */
    public static final FieldType f4921x;

    /* renamed from: y, reason: collision with root package name */
    public static final FieldType f4922y;

    /* renamed from: z, reason: collision with root package name */
    public static final FieldType f4923z;
    private final Collection collection;
    private final Class<?> elementType;
    private final int id;
    private final JavaType javaType;
    private final boolean primitiveScalar;

    /* loaded from: classes.dex */
    enum Collection {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        Collection(boolean z4) {
            this.isList = z4;
        }
    }

    /* loaded from: classes.dex */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f4929b;

        static {
            int[] iArr = new int[JavaType.values().length];
            f4929b = iArr;
            try {
                iArr[JavaType.f4948i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4929b[JavaType.f4950k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4929b[JavaType.f4947h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Collection.values().length];
            a = iArr2;
            try {
                iArr2[Collection.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[Collection.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[Collection.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        Collection collection = Collection.SCALAR;
        JavaType javaType = JavaType.f4945f;
        FieldType fieldType = new FieldType("DOUBLE", 0, 0, collection, javaType);
        f4897b = fieldType;
        JavaType javaType2 = JavaType.f4944e;
        FieldType fieldType2 = new FieldType("FLOAT", 1, 1, collection, javaType2);
        f4899c = fieldType2;
        JavaType javaType3 = JavaType.f4943d;
        FieldType fieldType3 = new FieldType("INT64", 2, 2, collection, javaType3);
        f4901d = fieldType3;
        FieldType fieldType4 = new FieldType("UINT64", 3, 3, collection, javaType3);
        f4902e = fieldType4;
        JavaType javaType4 = JavaType.f4942c;
        FieldType fieldType5 = new FieldType("INT32", 4, 4, collection, javaType4);
        f4903f = fieldType5;
        FieldType fieldType6 = new FieldType("FIXED64", 5, 5, collection, javaType3);
        f4904g = fieldType6;
        FieldType fieldType7 = new FieldType("FIXED32", 6, 6, collection, javaType4);
        f4905h = fieldType7;
        JavaType javaType5 = JavaType.f4946g;
        FieldType fieldType8 = new FieldType("BOOL", 7, 7, collection, javaType5);
        f4906i = fieldType8;
        JavaType javaType6 = JavaType.f4947h;
        FieldType fieldType9 = new FieldType("STRING", 8, 8, collection, javaType6);
        f4907j = fieldType9;
        JavaType javaType7 = JavaType.f4950k;
        FieldType fieldType10 = new FieldType("MESSAGE", 9, 9, collection, javaType7);
        f4908k = fieldType10;
        JavaType javaType8 = JavaType.f4948i;
        FieldType fieldType11 = new FieldType("BYTES", 10, 10, collection, javaType8);
        f4909l = fieldType11;
        FieldType fieldType12 = new FieldType("UINT32", 11, 11, collection, javaType4);
        f4910m = fieldType12;
        JavaType javaType9 = JavaType.f4949j;
        FieldType fieldType13 = new FieldType("ENUM", 12, 12, collection, javaType9);
        f4911n = fieldType13;
        FieldType fieldType14 = new FieldType("SFIXED32", 13, 13, collection, javaType4);
        f4912o = fieldType14;
        FieldType fieldType15 = new FieldType("SFIXED64", 14, 14, collection, javaType3);
        f4913p = fieldType15;
        FieldType fieldType16 = new FieldType("SINT32", 15, 15, collection, javaType4);
        f4914q = fieldType16;
        FieldType fieldType17 = new FieldType("SINT64", 16, 16, collection, javaType3);
        f4915r = fieldType17;
        FieldType fieldType18 = new FieldType("GROUP", 17, 17, collection, javaType7);
        f4916s = fieldType18;
        Collection collection2 = Collection.VECTOR;
        FieldType fieldType19 = new FieldType("DOUBLE_LIST", 18, 18, collection2, javaType);
        f4917t = fieldType19;
        FieldType fieldType20 = new FieldType("FLOAT_LIST", 19, 19, collection2, javaType2);
        f4918u = fieldType20;
        FieldType fieldType21 = new FieldType("INT64_LIST", 20, 20, collection2, javaType3);
        f4919v = fieldType21;
        FieldType fieldType22 = new FieldType("UINT64_LIST", 21, 21, collection2, javaType3);
        f4920w = fieldType22;
        FieldType fieldType23 = new FieldType("INT32_LIST", 22, 22, collection2, javaType4);
        f4921x = fieldType23;
        FieldType fieldType24 = new FieldType("FIXED64_LIST", 23, 23, collection2, javaType3);
        f4922y = fieldType24;
        FieldType fieldType25 = new FieldType("FIXED32_LIST", 24, 24, collection2, javaType4);
        f4923z = fieldType25;
        FieldType fieldType26 = new FieldType("BOOL_LIST", 25, 25, collection2, javaType5);
        A = fieldType26;
        FieldType fieldType27 = new FieldType("STRING_LIST", 26, 26, collection2, javaType6);
        B = fieldType27;
        FieldType fieldType28 = new FieldType("MESSAGE_LIST", 27, 27, collection2, javaType7);
        C = fieldType28;
        FieldType fieldType29 = new FieldType("BYTES_LIST", 28, 28, collection2, javaType8);
        D = fieldType29;
        FieldType fieldType30 = new FieldType("UINT32_LIST", 29, 29, collection2, javaType4);
        E = fieldType30;
        FieldType fieldType31 = new FieldType("ENUM_LIST", 30, 30, collection2, javaType9);
        F = fieldType31;
        FieldType fieldType32 = new FieldType("SFIXED32_LIST", 31, 31, collection2, javaType4);
        G = fieldType32;
        FieldType fieldType33 = new FieldType("SFIXED64_LIST", 32, 32, collection2, javaType3);
        H = fieldType33;
        FieldType fieldType34 = new FieldType("SINT32_LIST", 33, 33, collection2, javaType4);
        I = fieldType34;
        FieldType fieldType35 = new FieldType("SINT64_LIST", 34, 34, collection2, javaType3);
        J = fieldType35;
        Collection collection3 = Collection.PACKED_VECTOR;
        FieldType fieldType36 = new FieldType("DOUBLE_LIST_PACKED", 35, 35, collection3, javaType);
        K = fieldType36;
        FieldType fieldType37 = new FieldType("FLOAT_LIST_PACKED", 36, 36, collection3, javaType2);
        L = fieldType37;
        FieldType fieldType38 = new FieldType("INT64_LIST_PACKED", 37, 37, collection3, javaType3);
        M = fieldType38;
        FieldType fieldType39 = new FieldType("UINT64_LIST_PACKED", 38, 38, collection3, javaType3);
        N = fieldType39;
        FieldType fieldType40 = new FieldType("INT32_LIST_PACKED", 39, 39, collection3, javaType4);
        O = fieldType40;
        FieldType fieldType41 = new FieldType("FIXED64_LIST_PACKED", 40, 40, collection3, javaType3);
        P = fieldType41;
        FieldType fieldType42 = new FieldType("FIXED32_LIST_PACKED", 41, 41, collection3, javaType4);
        Q = fieldType42;
        FieldType fieldType43 = new FieldType("BOOL_LIST_PACKED", 42, 42, collection3, javaType5);
        R = fieldType43;
        FieldType fieldType44 = new FieldType("UINT32_LIST_PACKED", 43, 43, collection3, javaType4);
        S = fieldType44;
        FieldType fieldType45 = new FieldType("ENUM_LIST_PACKED", 44, 44, collection3, javaType9);
        T = fieldType45;
        FieldType fieldType46 = new FieldType("SFIXED32_LIST_PACKED", 45, 45, collection3, javaType4);
        U = fieldType46;
        FieldType fieldType47 = new FieldType("SFIXED64_LIST_PACKED", 46, 46, collection3, javaType3);
        V = fieldType47;
        FieldType fieldType48 = new FieldType("SINT32_LIST_PACKED", 47, 47, collection3, javaType4);
        W = fieldType48;
        FieldType fieldType49 = new FieldType("SINT64_LIST_PACKED", 48, 48, collection3, javaType3);
        X = fieldType49;
        FieldType fieldType50 = new FieldType("GROUP_LIST", 49, 49, collection2, javaType7);
        Y = fieldType50;
        FieldType fieldType51 = new FieldType("MAP", 50, 50, Collection.MAP, JavaType.f4941b);
        Z = fieldType51;
        f4900c0 = new FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14, fieldType15, fieldType16, fieldType17, fieldType18, fieldType19, fieldType20, fieldType21, fieldType22, fieldType23, fieldType24, fieldType25, fieldType26, fieldType27, fieldType28, fieldType29, fieldType30, fieldType31, fieldType32, fieldType33, fieldType34, fieldType35, fieldType36, fieldType37, fieldType38, fieldType39, fieldType40, fieldType41, fieldType42, fieldType43, fieldType44, fieldType45, fieldType46, fieldType47, fieldType48, fieldType49, fieldType50, fieldType51};
        f4898b0 = new Type[0];
        FieldType[] values = values();
        f4896a0 = new FieldType[values.length];
        for (FieldType fieldType52 : values) {
            f4896a0[fieldType52.id] = fieldType52;
        }
    }

    private FieldType(String str, int i4, int i5, Collection collection, JavaType javaType) {
        int i6;
        this.id = i5;
        this.collection = collection;
        this.javaType = javaType;
        int i7 = a.a[collection.ordinal()];
        if (i7 == 1) {
            this.elementType = javaType.a();
        } else if (i7 != 2) {
            this.elementType = null;
        } else {
            this.elementType = javaType.a();
        }
        this.primitiveScalar = (collection != Collection.SCALAR || (i6 = a.f4929b[javaType.ordinal()]) == 1 || i6 == 2 || i6 == 3) ? false : true;
    }

    public static FieldType valueOf(String str) {
        return (FieldType) Enum.valueOf(FieldType.class, str);
    }

    public static FieldType[] values() {
        return (FieldType[]) f4900c0.clone();
    }

    public int a() {
        return this.id;
    }
}
