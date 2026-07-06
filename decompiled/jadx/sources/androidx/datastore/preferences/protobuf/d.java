package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
abstract class d {
    private static boolean a;

    /* renamed from: b, reason: collision with root package name */
    private static final Class f4999b = a("libcore.io.Memory");

    /* renamed from: c, reason: collision with root package name */
    private static final boolean f5000c;

    static {
        f5000c = (a || a("org.robolectric.Robolectric") == null) ? false : true;
    }

    private static Class a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Class b() {
        return f4999b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        return a || !(f4999b == null || f5000c);
    }
}
