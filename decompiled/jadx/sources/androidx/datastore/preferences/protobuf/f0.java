package androidx.datastore.preferences.protobuf;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class f0 {
    private static final d0 a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final d0 f5006b = new e0();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d0 a() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d0 b() {
        return f5006b;
    }

    private static d0 c() {
        if (s0.f5085d) {
            return null;
        }
        try {
            return (d0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
