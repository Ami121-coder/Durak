package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;

/* loaded from: classes.dex */
public abstract class l {

    /* loaded from: classes.dex */
    static class a {
        static LocaleList a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        static LocaleList b(Object obj) {
            return ((LocaleManager) obj).getSystemLocales();
        }
    }

    public static androidx.core.os.i a(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return androidx.core.os.i.c(e.b(context));
        }
        Object b2 = b(context);
        return b2 != null ? androidx.core.os.i.j(a.a(b2)) : androidx.core.os.i.e();
    }

    private static Object b(Context context) {
        return context.getSystemService("locale");
    }
}
