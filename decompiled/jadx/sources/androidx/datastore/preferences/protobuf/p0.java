package androidx.datastore.preferences.protobuf;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class p0 {
    private static final n0 a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final n0 f5079b = new o0();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n0 a() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n0 b() {
        return f5079b;
    }

    private static n0 c() {
        if (s0.f5085d) {
            return null;
        }
        try {
            return (n0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
