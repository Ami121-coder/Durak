package androidx.datastore.preferences.protobuf;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class z {
    private static final x a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final x f5101b = new y();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static x a() {
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static x b() {
        return f5101b;
    }

    private static x c() {
        if (s0.f5085d) {
            return null;
        }
        try {
            return (x) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
