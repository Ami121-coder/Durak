package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import q.e;
import q.f;

/* loaded from: classes.dex */
abstract class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Notification a(Context context, NotificationManager notificationManager, Notification notification, String str, String str2) {
        q.c.a(notificationManager, f.a(str, str2, 3));
        if (q.b.a(q.a.a(notificationManager, str)) == 0) {
            return null;
        }
        Notification.Builder a = q.d.a(context, notification);
        e.a(a, str);
        return a.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(NotificationManager notificationManager, String str) {
        NotificationChannel a = q.a.a(notificationManager, str);
        return a == null || q.b.a(a) != 0;
    }
}
