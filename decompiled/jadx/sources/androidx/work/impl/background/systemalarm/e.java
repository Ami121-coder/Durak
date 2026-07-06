package androidx.work.impl.background.systemalarm;

import a4.n;
import a4.r;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s3.j;

/* loaded from: classes.dex */
public class e implements s3.b {

    /* renamed from: l, reason: collision with root package name */
    static final String f8583l = k.f("SystemAlarmDispatcher");

    /* renamed from: b, reason: collision with root package name */
    final Context f8584b;

    /* renamed from: c, reason: collision with root package name */
    private final b4.a f8585c;

    /* renamed from: d, reason: collision with root package name */
    private final r f8586d;

    /* renamed from: e, reason: collision with root package name */
    private final s3.d f8587e;

    /* renamed from: f, reason: collision with root package name */
    private final j f8588f;

    /* renamed from: g, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f8589g;

    /* renamed from: h, reason: collision with root package name */
    private final Handler f8590h;

    /* renamed from: i, reason: collision with root package name */
    final List f8591i;

    /* renamed from: j, reason: collision with root package name */
    Intent f8592j;

    /* renamed from: k, reason: collision with root package name */
    private c f8593k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar;
            d dVar;
            synchronized (e.this.f8591i) {
                e eVar2 = e.this;
                eVar2.f8592j = (Intent) eVar2.f8591i.get(0);
            }
            Intent intent = e.this.f8592j;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.f8592j.getIntExtra("KEY_START_ID", 0);
                k c2 = k.c();
                String str = e.f8583l;
                c2.a(str, String.format("Processing command %s, %s", e.this.f8592j, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock b2 = n.b(e.this.f8584b, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    k.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, b2), new Throwable[0]);
                    b2.acquire();
                    e eVar3 = e.this;
                    eVar3.f8589g.o(eVar3.f8592j, intExtra, eVar3);
                    k.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, b2), new Throwable[0]);
                    b2.release();
                    eVar = e.this;
                    dVar = new d(eVar);
                } catch (Throwable th) {
                    try {
                        k c4 = k.c();
                        String str2 = e.f8583l;
                        c4.b(str2, "Unexpected error in onHandleIntent", th);
                        k.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, b2), new Throwable[0]);
                        b2.release();
                        eVar = e.this;
                        dVar = new d(eVar);
                    } catch (Throwable th2) {
                        k.c().a(e.f8583l, String.format("Releasing operation wake lock (%s) %s", action, b2), new Throwable[0]);
                        b2.release();
                        e eVar4 = e.this;
                        eVar4.k(new d(eVar4));
                        throw th2;
                    }
                }
                eVar.k(dVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final e f8595b;

        /* renamed from: c, reason: collision with root package name */
        private final Intent f8596c;

        /* renamed from: d, reason: collision with root package name */
        private final int f8597d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(e eVar, Intent intent, int i4) {
            this.f8595b = eVar;
            this.f8596c = intent;
            this.f8597d = i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8595b.a(this.f8596c, this.f8597d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface c {
        void b();
    }

    /* loaded from: classes.dex */
    static class d implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final e f8598b;

        d(e eVar) {
            this.f8598b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8598b.c();
        }
    }

    e(Context context) {
        this(context, null, null);
    }

    e(Context context, s3.d dVar, j jVar) {
        Context applicationContext = context.getApplicationContext();
        this.f8584b = applicationContext;
        this.f8589g = new androidx.work.impl.background.systemalarm.b(applicationContext);
        this.f8586d = new r();
        jVar = jVar == null ? j.k(context) : jVar;
        this.f8588f = jVar;
        dVar = dVar == null ? jVar.m() : dVar;
        this.f8587e = dVar;
        this.f8585c = jVar.p();
        dVar.c(this);
        this.f8591i = new ArrayList();
        this.f8592j = null;
        this.f8590h = new Handler(Looper.getMainLooper());
    }

    private void b() {
        if (this.f8590h.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean i(String str) {
        b();
        synchronized (this.f8591i) {
            try {
                Iterator it = this.f8591i.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        b();
        PowerManager.WakeLock b2 = n.b(this.f8584b, "ProcessCommand");
        try {
            b2.acquire();
            this.f8588f.p().b(new a());
        } finally {
            b2.release();
        }
    }

    public boolean a(Intent intent, int i4) {
        k c2 = k.c();
        String str = f8583l;
        c2.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i4)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            k.c().h(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i4);
        synchronized (this.f8591i) {
            try {
                boolean isEmpty = this.f8591i.isEmpty();
                this.f8591i.add(intent);
                if (isEmpty) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    void c() {
        k c2 = k.c();
        String str = f8583l;
        c2.a(str, "Checking if commands are complete.", new Throwable[0]);
        b();
        synchronized (this.f8591i) {
            try {
                if (this.f8592j != null) {
                    k.c().a(str, String.format("Removing command %s", this.f8592j), new Throwable[0]);
                    if (!((Intent) this.f8591i.remove(0)).equals(this.f8592j)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f8592j = null;
                }
                a4.k c4 = this.f8585c.c();
                if (!this.f8589g.n() && this.f8591i.isEmpty() && !c4.a()) {
                    k.c().a(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.f8593k;
                    if (cVar != null) {
                        cVar.b();
                    }
                } else if (!this.f8591i.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s3.d d() {
        return this.f8587e;
    }

    @Override // s3.b
    public void e(String str, boolean z4) {
        k(new b(this, androidx.work.impl.background.systemalarm.b.c(this.f8584b, str, z4), 0));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b4.a f() {
        return this.f8585c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j g() {
        return this.f8588f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r h() {
        return this.f8586d;
    }

    void j() {
        k.c().a(f8583l, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f8587e.i(this);
        this.f8586d.a();
        this.f8593k = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(Runnable runnable) {
        this.f8590h.post(runnable);
    }

    void m(c cVar) {
        if (this.f8593k != null) {
            k.c().b(f8583l, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f8593k = cVar;
        }
    }
}
