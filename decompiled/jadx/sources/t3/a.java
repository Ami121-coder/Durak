package t3;

import androidx.work.k;
import androidx.work.p;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    static final String f13720d = k.f("DelayedWorkTracker");
    final b a;

    /* renamed from: b, reason: collision with root package name */
    private final p f13721b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f13722c = new HashMap();

    /* renamed from: t3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0132a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ z3.p f13723b;

        RunnableC0132a(z3.p pVar) {
            this.f13723b = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.c().a(a.f13720d, String.format("Scheduling work %s", this.f13723b.a), new Throwable[0]);
            a.this.a.a(this.f13723b);
        }
    }

    public a(b bVar, p pVar) {
        this.a = bVar;
        this.f13721b = pVar;
    }

    public void a(z3.p pVar) {
        Runnable runnable = (Runnable) this.f13722c.remove(pVar.a);
        if (runnable != null) {
            this.f13721b.a(runnable);
        }
        RunnableC0132a runnableC0132a = new RunnableC0132a(pVar);
        this.f13722c.put(pVar.a, runnableC0132a);
        this.f13721b.b(pVar.a() - System.currentTimeMillis(), runnableC0132a);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.f13722c.remove(str);
        if (runnable != null) {
            this.f13721b.a(runnable);
        }
    }
}
