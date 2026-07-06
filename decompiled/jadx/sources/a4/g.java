package a4;

import android.content.ComponentName;
import android.content.Context;

/* loaded from: classes.dex */
public abstract class g {
    private static final String a = androidx.work.k.f("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z4) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z4 ? 1 : 2, 1);
            androidx.work.k.c().a(a, String.format("%s %s", cls.getName(), z4 ? "enabled" : "disabled"), new Throwable[0]);
        } catch (Exception e4) {
            androidx.work.k.c().a(a, String.format("%s could not be %s", cls.getName(), z4 ? "enabled" : "disabled"), e4);
        }
    }
}
