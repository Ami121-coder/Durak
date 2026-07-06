package v0;

import java.util.HashSet;

/* loaded from: classes.dex */
public abstract class s {
    private static final HashSet a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    private static String f14106b = "media3.common";

    public static synchronized void a(String str) {
        synchronized (s.class) {
            if (a.add(str)) {
                f14106b += ", " + str;
            }
        }
    }

    public static synchronized String b() {
        String str;
        synchronized (s.class) {
            str = f14106b;
        }
        return str;
    }
}
