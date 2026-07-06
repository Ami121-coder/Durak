package r3;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: c, reason: collision with root package name */
    private static final Set f13392c = new HashSet();
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13393b;

    /* loaded from: classes.dex */
    public static class a extends s {
        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str, String str2) {
            super(str, str2);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends s {
        /* JADX INFO: Access modifiers changed from: package-private */
        public b(String str, String str2) {
            super(str, str2);
        }
    }

    s(String str, String str2) {
        this.a = str;
        this.f13393b = str2;
        f13392c.add(this);
    }
}
