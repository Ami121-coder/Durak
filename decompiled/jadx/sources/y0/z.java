package y0;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;

/* loaded from: classes.dex */
public abstract class z {
    public static void a(Context context, String str, int i4, int i5, int i6) {
        if (n0.a >= 26) {
            NotificationManager notificationManager = (NotificationManager) a.e((NotificationManager) context.getSystemService("notification"));
            y.a();
            NotificationChannel a = q.f.a(str, context.getString(i4), i6);
            if (i5 != 0) {
                x.a(a, context.getString(i5));
            }
            q.c.a(notificationManager, a);
        }
    }
}
