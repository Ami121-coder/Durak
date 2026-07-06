package a4;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class r {

    /* renamed from: f, reason: collision with root package name */
    private static final String f1948f = androidx.work.k.f("WorkTimer");
    private final ThreadFactory a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f1949b;

    /* renamed from: c, reason: collision with root package name */
    final Map f1950c;

    /* renamed from: d, reason: collision with root package name */
    final Map f1951d;

    /* renamed from: e, reason: collision with root package name */
    final Object f1952e;

    /* loaded from: classes.dex */
    class a implements ThreadFactory {
        private int a = 0;

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("WorkManager-WorkTimer-thread-" + this.a);
            this.a = this.a + 1;
            return newThread;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(String str);
    }

    /* loaded from: classes.dex */
    public static class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final r f1954b;

        /* renamed from: c, reason: collision with root package name */
        private final String f1955c;

        c(r rVar, String str) {
            this.f1954b = rVar;
            this.f1955c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f1954b.f1952e) {
                try {
                    if (((c) this.f1954b.f1950c.remove(this.f1955c)) != null) {
                        b bVar = (b) this.f1954b.f1951d.remove(this.f1955c);
                        if (bVar != null) {
                            bVar.a(this.f1955c);
                        }
                    } else {
                        androidx.work.k.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f1955c), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public r() {
        a aVar = new a();
        this.a = aVar;
        this.f1950c = new HashMap();
        this.f1951d = new HashMap();
        this.f1952e = new Object();
        this.f1949b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    public void a() {
        if (this.f1949b.isShutdown()) {
            return;
        }
        this.f1949b.shutdownNow();
    }

    public void b(String str, long j2, b bVar) {
        synchronized (this.f1952e) {
            androidx.work.k.c().a(f1948f, String.format("Starting timer for %s", str), new Throwable[0]);
            c(str);
            c cVar = new c(this, str);
            this.f1950c.put(str, cVar);
            this.f1951d.put(str, bVar);
            this.f1949b.schedule(cVar, j2, TimeUnit.MILLISECONDS);
        }
    }

    public void c(String str) {
        synchronized (this.f1952e) {
            try {
                if (((c) this.f1950c.remove(str)) != null) {
                    androidx.work.k.c().a(f1948f, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f1951d.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
