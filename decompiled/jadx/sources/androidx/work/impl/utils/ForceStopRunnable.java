package androidx.work.impl.utils;

import a4.c;
import a4.d;
import a4.e;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.os.a;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.k;
import java.util.List;
import java.util.concurrent.TimeUnit;
import s3.f;
import s3.h;
import s3.j;
import u3.l;
import z3.n;
import z3.p;
import z3.q;

/* loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    private static final String f8622e = k.f("ForceStopRunnable");

    /* renamed from: f, reason: collision with root package name */
    private static final long f8623f = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: b, reason: collision with root package name */
    private final Context f8624b;

    /* renamed from: c, reason: collision with root package name */
    private final j f8625c;

    /* renamed from: d, reason: collision with root package name */
    private int f8626d = 0;

    public ForceStopRunnable(Context context, j jVar) {
        this.f8624b = context.getApplicationContext();
        this.f8625c = jVar;
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i4) {
        return PendingIntent.getBroadcast(context, -1, c(context), i4);
    }

    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent d3 = d(context, a.b() ? 167772160 : 134217728);
        long currentTimeMillis = System.currentTimeMillis() + f8623f;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, d3);
        }
    }

    public boolean a() {
        boolean i4 = l.i(this.f8624b, this.f8625c);
        WorkDatabase o2 = this.f8625c.o();
        q B = o2.B();
        n A = o2.A();
        o2.c();
        try {
            List<p> p4 = B.p();
            boolean z4 = (p4 == null || p4.isEmpty()) ? false : true;
            if (z4) {
                for (p pVar : p4) {
                    B.b(WorkInfo$State.ENQUEUED, pVar.a);
                    B.l(pVar.a, -1L);
                }
            }
            A.b();
            o2.r();
            o2.g();
            return z4 || i4;
        } catch (Throwable th) {
            o2.g();
            throw th;
        }
    }

    public void b() {
        boolean a = a();
        if (h()) {
            k.c().a(f8622e, "Rescheduling Workers.", new Throwable[0]);
            this.f8625c.s();
            this.f8625c.l().c(false);
        } else if (e()) {
            k.c().a(f8622e, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f8625c.s();
        } else if (a) {
            k.c().a(f8622e, "Found unfinished work, scheduling it.", new Throwable[0]);
            f.b(this.f8625c.i(), this.f8625c.o(), this.f8625c.n());
        }
    }

    public boolean e() {
        try {
            PendingIntent d3 = d(this.f8624b, a.b() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (d3 != null) {
                    d3.cancel();
                }
                List a = c.a((ActivityManager) this.f8624b.getSystemService("activity"), (String) null, 0, 0);
                if (a != null && !a.isEmpty()) {
                    for (int i4 = 0; i4 < a.size(); i4++) {
                        if (e.a(d.a(a.get(i4))) == 10) {
                            return true;
                        }
                    }
                }
            } else if (d3 == null) {
                g(this.f8624b);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e4) {
            e = e4;
            k.c().h(f8622e, "Ignoring exception", e);
            return true;
        } catch (SecurityException e5) {
            e = e5;
            k.c().h(f8622e, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        androidx.work.a i4 = this.f8625c.i();
        if (TextUtils.isEmpty(i4.c())) {
            k.c().a(f8622e, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean b2 = a4.j.b(this.f8624b, i4);
        k.c().a(f8622e, String.format("Is default app process = %s", Boolean.valueOf(b2)), new Throwable[0]);
        return b2;
    }

    boolean h() {
        return this.f8625c.l().a();
    }

    public void i(long j2) {
        try {
            Thread.sleep(j2);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i4;
        try {
            if (!f()) {
                return;
            }
            while (true) {
                h.e(this.f8624b);
                k.c().a(f8622e, "Performing cleanup operations.", new Throwable[0]);
                try {
                    b();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e4) {
                    i4 = this.f8626d + 1;
                    this.f8626d = i4;
                    if (i4 >= 3) {
                        k.c().b(f8622e, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e4);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e4);
                        this.f8625c.i().d();
                        throw illegalStateException;
                    }
                    k.c().a(f8622e, String.format("Retrying after %s", Long.valueOf(i4 * 300)), e4);
                    i(this.f8626d * 300);
                }
                k.c().a(f8622e, String.format("Retrying after %s", Long.valueOf(i4 * 300)), e4);
                i(this.f8626d * 300);
            }
        } finally {
            this.f8625c.r();
        }
    }
}
