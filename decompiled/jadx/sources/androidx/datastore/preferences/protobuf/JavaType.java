package androidx.datastore.preferences.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class JavaType {

    /* renamed from: b, reason: collision with root package name */
    public static final JavaType f4941b;

    /* renamed from: c, reason: collision with root package name */
    public static final JavaType f4942c;

    /* renamed from: d, reason: collision with root package name */
    public static final JavaType f4943d;

    /* renamed from: e, reason: collision with root package name */
    public static final JavaType f4944e;

    /* renamed from: f, reason: collision with root package name */
    public static final JavaType f4945f;

    /* renamed from: g, reason: collision with root package name */
    public static final JavaType f4946g;

    /* renamed from: h, reason: collision with root package name */
    public static final JavaType f4947h;

    /* renamed from: i, reason: collision with root package name */
    public static final JavaType f4948i;

    /* renamed from: j, reason: collision with root package name */
    public static final JavaType f4949j;

    /* renamed from: k, reason: collision with root package name */
    public static final JavaType f4950k;

    /* renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ JavaType[] f4951l;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        JavaType javaType = new JavaType("VOID", 0, Void.class, Void.class, null);
        f4941b = javaType;
        Class cls = Integer.TYPE;
        JavaType javaType2 = new JavaType("INT", 1, cls, Integer.class, 0);
        f4942c = javaType2;
        JavaType javaType3 = new JavaType("LONG", 2, Long.TYPE, Long.class, 0L);
        f4943d = javaType3;
        JavaType javaType4 = new JavaType("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f4944e = javaType4;
        JavaType javaType5 = new JavaType("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f4945f = javaType5;
        JavaType javaType6 = new JavaType("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f4946g = javaType6;
        JavaType javaType7 = new JavaType("STRING", 6, String.class, String.class, "");
        f4947h = javaType7;
        JavaType javaType8 = new JavaType("BYTE_STRING", 7, ByteString.class, ByteString.class, ByteString.f4882b);
        f4948i = javaType8;
        JavaType javaType9 = new JavaType("ENUM", 8, cls, Integer.class, null);
        f4949j = javaType9;
        JavaType javaType10 = new JavaType("MESSAGE", 9, Object.class, Object.class, null);
        f4950k = javaType10;
        f4951l = new JavaType[]{javaType, javaType2, javaType3, javaType4, javaType5, javaType6, javaType7, javaType8, javaType9, javaType10};
    }

    private JavaType(String str, int i4, Class cls, Class cls2, Object obj) {
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = obj;
    }

    public static JavaType valueOf(String str) {
        return (JavaType) Enum.valueOf(JavaType.class, str);
    }

    public static JavaType[] values() {
        return (JavaType[]) f4951l.clone();
    }

    public Class a() {
        return this.boxedType;
    }
}
