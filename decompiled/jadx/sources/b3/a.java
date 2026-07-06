package b3;

import android.os.Build;
import f.c;

/* loaded from: classes.dex */
public final class a {
    public static final a a = new a();

    /* renamed from: b3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0089a {
        public static final C0089a a = new C0089a();

        private C0089a() {
        }

        public final int a() {
            return c.a(1000000);
        }
    }

    private a() {
    }

    public final int a() {
        if (Build.VERSION.SDK_INT >= 30) {
            return C0089a.a.a();
        }
        return 0;
    }
}
