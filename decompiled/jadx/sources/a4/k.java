package a4;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class k implements Executor {

    /* renamed from: c, reason: collision with root package name */
    private final Executor f1910c;

    /* renamed from: e, reason: collision with root package name */
    private volatile Runnable f1912e;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayDeque f1909b = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    private final Object f1911d = new Object();

    /* loaded from: classes.dex */
    static class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final k f1913b;

        /* renamed from: c, reason: collision with root package name */
        final Runnable f1914c;

        a(k kVar, Runnable runnable) {
            this.f1913b = kVar;
            this.f1914c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f1914c.run();
            } finally {
                this.f1913b.c();
            }
        }
    }

    public k(Executor executor) {
        this.f1910c = executor;
    }

    public boolean a() {
        boolean z4;
        synchronized (this.f1911d) {
            z4 = !this.f1909b.isEmpty();
        }
        return z4;
    }

    void c() {
        synchronized (this.f1911d) {
            try {
                Runnable runnable = (Runnable) this.f1909b.poll();
                this.f1912e = runnable;
                if (runnable != null) {
                    this.f1910c.execute(this.f1912e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f1911d) {
            try {
                this.f1909b.add(new a(this, runnable));
                if (this.f1912e == null) {
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
