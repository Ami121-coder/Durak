package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import java.io.File;

/* loaded from: classes.dex */
abstract class a {

    /* renamed from: androidx.profileinstaller.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0064a {
        static File a(Context context) {
            return context.getCodeCacheDir();
        }
    }

    /* loaded from: classes.dex */
    private static class b {
        static Context a(Context context) {
            return d3.a.a(context);
        }
    }

    static boolean a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z4 = true;
        for (File file2 : listFiles) {
            z4 = a(file2) && z4;
        }
        return z4;
    }

    static void b(Context context, ProfileInstallReceiver$a profileInstallReceiver$a) {
        int i4 = Build.VERSION.SDK_INT;
        if (a(i4 >= 34 ? b.a(context).getCacheDir() : i4 >= 24 ? C0064a.a(b.a(context)) : i4 == 23 ? C0064a.a(context) : context.getCacheDir())) {
            profileInstallReceiver$a.a(14, null);
        } else {
            profileInstallReceiver$a.a(15, null);
        }
    }
}
