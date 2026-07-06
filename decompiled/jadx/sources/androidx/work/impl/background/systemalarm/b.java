package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.e;
import androidx.work.k;
import java.util.HashMap;
import java.util.Map;
import z3.p;

/* loaded from: classes.dex */
public class b implements s3.b {

    /* renamed from: e, reason: collision with root package name */
    private static final String f8565e = k.f("CommandHandler");

    /* renamed from: b, reason: collision with root package name */
    private final Context f8566b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f8567c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Object f8568d = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context) {
        this.f8566b = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent c(Context context, String str, boolean z4) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z4);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent d(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent f(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    private void g(Intent intent, int i4, e eVar) {
        k.c().a(f8565e, String.format("Handling constraints changed %s", intent), new Throwable[0]);
        new c(this.f8566b, i4, eVar).a();
    }

    private void h(Intent intent, int i4, e eVar) {
        Bundle extras = intent.getExtras();
        synchronized (this.f8568d) {
            try {
                String string = extras.getString("KEY_WORKSPEC_ID");
                k c2 = k.c();
                String str = f8565e;
                c2.a(str, String.format("Handing delay met for %s", string), new Throwable[0]);
                if (this.f8567c.containsKey(string)) {
                    k.c().a(str, String.format("WorkSpec %s is already being handled for ACTION_DELAY_MET", string), new Throwable[0]);
                } else {
                    d dVar = new d(this.f8566b, i4, string, eVar);
                    this.f8567c.put(string, dVar);
                    dVar.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(Intent intent, int i4) {
        Bundle extras = intent.getExtras();
        String string = extras.getString("KEY_WORKSPEC_ID");
        boolean z4 = extras.getBoolean("KEY_NEEDS_RESCHEDULE");
        k.c().a(f8565e, String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i4)), new Throwable[0]);
        e(string, z4);
    }

    private void j(Intent intent, int i4, e eVar) {
        k.c().a(f8565e, String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i4)), new Throwable[0]);
        eVar.g().s();
    }

    private void k(Intent intent, int i4, e eVar) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        k c2 = k.c();
        String str = f8565e;
        c2.a(str, String.format("Handling schedule work for %s", string), new Throwable[0]);
        WorkDatabase o2 = eVar.g().o();
        o2.c();
        try {
            p g4 = o2.B().g(string);
            if (g4 == null) {
                k.c().h(str, "Skipping scheduling " + string + " because it's no longer in the DB", new Throwable[0]);
                return;
            }
            if (g4.f15026b.a()) {
                k.c().h(str, "Skipping scheduling " + string + "because it is finished.", new Throwable[0]);
                return;
            }
            long a = g4.a();
            if (g4.b()) {
                k.c().a(str, String.format("Opportunistically setting an alarm for %s at %s", string, Long.valueOf(a)), new Throwable[0]);
                a.c(this.f8566b, eVar.g(), string, a);
                eVar.k(new e.b(eVar, a(this.f8566b), i4));
            } else {
                k.c().a(str, String.format("Setting up Alarms for %s at %s", string, Long.valueOf(a)), new Throwable[0]);
                a.c(this.f8566b, eVar.g(), string, a);
            }
            o2.r();
        } finally {
            o2.g();
        }
    }

    private void l(Intent intent, e eVar) {
        String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
        k.c().a(f8565e, String.format("Handing stopWork work for %s", string), new Throwable[0]);
        eVar.g().x(string);
        a.a(this.f8566b, eVar.g(), string);
        eVar.e(string, false);
    }

    private static boolean m(Bundle bundle, String... strArr) {
        if (bundle == null || bundle.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (bundle.get(str) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // s3.b
    public void e(String str, boolean z4) {
        synchronized (this.f8568d) {
            try {
                s3.b bVar = (s3.b) this.f8567c.remove(str);
                if (bVar != null) {
                    bVar.e(str, z4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        boolean z4;
        synchronized (this.f8568d) {
            z4 = !this.f8567c.isEmpty();
        }
        return z4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(Intent intent, int i4, e eVar) {
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            g(intent, i4, eVar);
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            j(intent, i4, eVar);
            return;
        }
        if (!m(intent.getExtras(), "KEY_WORKSPEC_ID")) {
            k.c().b(f8565e, String.format("Invalid request for %s, requires %s.", action, "KEY_WORKSPEC_ID"), new Throwable[0]);
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            k(intent, i4, eVar);
            return;
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            h(intent, i4, eVar);
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            l(intent, eVar);
        } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            i(intent, i4);
        } else {
            k.c().h(f8565e, String.format("Ignoring intent %s", intent), new Throwable[0]);
        }
    }
}
