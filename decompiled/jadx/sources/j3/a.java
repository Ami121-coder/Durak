package j3;

/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: b, reason: collision with root package name */
    private final String f12535b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f12536c;

    public a(String str) {
        this(str, null);
    }

    public a(String str, Object[] objArr) {
        this.f12535b = str;
        this.f12536c = objArr;
    }

    private static void c(d dVar, int i4, Object obj) {
        if (obj == null) {
            dVar.T(i4);
            return;
        }
        if (obj instanceof byte[]) {
            dVar.N(i4, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            dVar.l(i4, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            dVar.l(i4, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            dVar.M(i4, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            dVar.M(i4, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            dVar.M(i4, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Byte) {
            dVar.M(i4, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof String) {
            dVar.F(i4, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            dVar.M(i4, ((Boolean) obj).booleanValue() ? 1L : 0L);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i4 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }

    public static void d(d dVar, Object[] objArr) {
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i4 = 0;
        while (i4 < length) {
            Object obj = objArr[i4];
            i4++;
            c(dVar, i4, obj);
        }
    }

    @Override // j3.e
    public void a(d dVar) {
        d(dVar, this.f12536c);
    }

    @Override // j3.e
    public String b() {
        return this.f12535b;
    }
}
