package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.core.app.f;

/* loaded from: classes.dex */
public abstract class d {
    public static int a(Context context, String str, int i4, int i5, String str2) {
        if (context.checkPermission(str, i4, i5) == -1) {
            return -1;
        }
        String c2 = f.c(str);
        if (c2 == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i5);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i5 || !d0.b.a(context.getPackageName(), str2)) ? f.b(context, c2, str2) : f.a(context, i5, c2, str2)) == 0 ? 0 : -2;
    }

    public static int b(Context context, String str) {
        return a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
