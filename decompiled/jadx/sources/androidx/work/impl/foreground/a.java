package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.e;
import androidx.work.impl.WorkDatabase;
import androidx.work.k;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import s3.j;
import v3.c;
import v3.d;
import z3.p;

/* loaded from: classes.dex */
public class a implements c, s3.b {

    /* renamed from: l, reason: collision with root package name */
    static final String f8608l = k.f("SystemFgDispatcher");

    /* renamed from: b, reason: collision with root package name */
    private Context f8609b;

    /* renamed from: c, reason: collision with root package name */
    private j f8610c;

    /* renamed from: d, reason: collision with root package name */
    private final b4.a f8611d;

    /* renamed from: e, reason: collision with root package name */
    final Object f8612e = new Object();

    /* renamed from: f, reason: collision with root package name */
    String f8613f;

    /* renamed from: g, reason: collision with root package name */
    final Map f8614g;

    /* renamed from: h, reason: collision with root package name */
    final Map f8615h;

    /* renamed from: i, reason: collision with root package name */
    final Set f8616i;

    /* renamed from: j, reason: collision with root package name */
    final d f8617j;

    /* renamed from: k, reason: collision with root package name */
    private b f8618k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0082a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ WorkDatabase f8619b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f8620c;

        RunnableC0082a(WorkDatabase workDatabase, String str) {
            this.f8619b = workDatabase;
            this.f8620c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            p g4 = this.f8619b.B().g(this.f8620c);
            if (g4 == null || !g4.b()) {
                return;
            }
            synchronized (a.this.f8612e) {
                a.this.f8615h.put(this.f8620c, g4);
                a.this.f8616i.add(g4);
                a aVar = a.this;
                aVar.f8617j.d(aVar.f8616i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a(int i4, Notification notification);

        void c(int i4, int i5, Notification notification);

        void d(int i4);

        void stop();
    }

    a(Context context) {
        this.f8609b = context;
        j k4 = j.k(context);
        this.f8610c = k4;
        b4.a p4 = k4.p();
        this.f8611d = p4;
        this.f8613f = null;
        this.f8614g = new LinkedHashMap();
        this.f8616i = new HashSet();
        this.f8615h = new HashMap();
        this.f8617j = new d(this.f8609b, p4, this);
        this.f8610c.m().c(this);
    }

    public static Intent a(Context context, String str, e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.a());
        intent.putExtra("KEY_NOTIFICATION", eVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.a());
        intent.putExtra("KEY_NOTIFICATION", eVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent d(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void g(Intent intent) {
        k.c().d(f8608l, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f8610c.f(UUID.fromString(stringExtra));
    }

    private void h(Intent intent) {
        int i4 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        k.c().a(f8608l, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f8618k == null) {
            return;
        }
        this.f8614g.put(stringExtra, new e(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f8613f)) {
            this.f8613f = stringExtra;
            this.f8618k.c(intExtra, intExtra2, notification);
            return;
        }
        this.f8618k.a(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = this.f8614g.entrySet().iterator();
        while (it.hasNext()) {
            i4 |= ((e) ((Map.Entry) it.next()).getValue()).a();
        }
        e eVar = (e) this.f8614g.get(this.f8613f);
        if (eVar != null) {
            this.f8618k.c(eVar.c(), i4, eVar.b());
        }
    }

    private void i(Intent intent) {
        k.c().d(f8608l, String.format("Started foreground service %s", intent), new Throwable[0]);
        this.f8611d.b(new RunnableC0082a(this.f8610c.o(), intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // v3.c
    public void b(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            k.c().a(f8608l, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f8610c.w(str);
        }
    }

    @Override // s3.b
    public void e(String str, boolean z4) {
        Map.Entry entry;
        synchronized (this.f8612e) {
            try {
                p pVar = (p) this.f8615h.remove(str);
                if (pVar != null ? this.f8616i.remove(pVar) : false) {
                    this.f8617j.d(this.f8616i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e eVar = (e) this.f8614g.remove(str);
        if (str.equals(this.f8613f) && this.f8614g.size() > 0) {
            Iterator it = this.f8614g.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f8613f = (String) entry.getKey();
            if (this.f8618k != null) {
                e eVar2 = (e) entry.getValue();
                this.f8618k.c(eVar2.c(), eVar2.a(), eVar2.b());
                this.f8618k.d(eVar2.c());
            }
        }
        b bVar = this.f8618k;
        if (eVar == null || bVar == null) {
            return;
        }
        k.c().a(f8608l, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(eVar.c()), str, Integer.valueOf(eVar.a())), new Throwable[0]);
        bVar.d(eVar.c());
    }

    @Override // v3.c
    public void f(List list) {
    }

    void j(Intent intent) {
        k.c().d(f8608l, "Stopping foreground service", new Throwable[0]);
        b bVar = this.f8618k;
        if (bVar != null) {
            bVar.stop();
        }
    }

    void k() {
        this.f8618k = null;
        synchronized (this.f8612e) {
            this.f8617j.e();
        }
        this.f8610c.m().i(this);
    }

    void l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            i(intent);
            h(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            h(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            g(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            j(intent);
        }
    }

    void m(b bVar) {
        if (this.f8618k != null) {
            k.c().b(f8608l, "A callback already exists.", new Throwable[0]);
        } else {
            this.f8618k = bVar;
        }
    }
}
