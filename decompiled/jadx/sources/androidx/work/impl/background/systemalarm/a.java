package androidx.work.impl.background.systemalarm;

import a4.f;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.k;
import s3.j;
import z3.g;
import z3.h;

/* loaded from: classes.dex */
abstract class a {
    private static final String a = k.f("Alarms");

    public static void a(Context context, j jVar, String str) {
        h y4 = jVar.o().y();
        g b2 = y4.b(str);
        if (b2 != null) {
            b(context, str, b2.f15009b);
            k.c().a(a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            y4.d(str);
        }
    }

    private static void b(Context context, String str, int i4) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i4, b.b(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        k.c().a(a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i4)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void c(Context context, j jVar, String str, long j2) {
        WorkDatabase o2 = jVar.o();
        h y4 = o2.y();
        g b2 = y4.b(str);
        if (b2 != null) {
            b(context, str, b2.f15009b);
            d(context, str, b2.f15009b, j2);
        } else {
            int b5 = new f(o2).b();
            y4.a(new g(str, b5));
            d(context, str, b5, j2);
        }
    }

    private static void d(Context context, String str, int i4, long j2) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i4, b.b(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j2, service);
        }
    }
}
