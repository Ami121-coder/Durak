package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
class k implements Executor {

    /* renamed from: b, reason: collision with root package name */
    private final Executor f8068b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayDeque f8069c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    private Runnable f8070d;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f8071b;

        a(Runnable runnable) {
            this.f8071b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f8071b.run();
            } finally {
                k.this.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Executor executor) {
        this.f8068b = executor;
    }

    synchronized void a() {
        Runnable runnable = (Runnable) this.f8069c.poll();
        this.f8070d = runnable;
        if (runnable != null) {
            this.f8068b.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f8069c.offer(new a(runnable));
        if (this.f8070d == null) {
            a();
        }
    }
}
