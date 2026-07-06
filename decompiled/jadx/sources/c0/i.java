package c0;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
abstract class i {

    /* loaded from: classes.dex */
    private static class a implements ThreadFactory {
        private String a;

        /* renamed from: b, reason: collision with root package name */
        private int f8743b;

        /* renamed from: c0.i$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0094a extends Thread {

            /* renamed from: b, reason: collision with root package name */
            private final int f8744b;

            C0094a(Runnable runnable, String str, int i4) {
                super(runnable, str);
                this.f8744b = i4;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f8744b);
                super.run();
            }
        }

        a(String str, int i4) {
            this.a = str;
            this.f8743b = i4;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0094a(runnable, this.a, this.f8743b);
        }
    }

    /* loaded from: classes.dex */
    private static class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private Callable f8745b;

        /* renamed from: c, reason: collision with root package name */
        private d0.a f8746c;

        /* renamed from: d, reason: collision with root package name */
        private Handler f8747d;

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ d0.a f8748b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object f8749c;

            a(d0.a aVar, Object obj) {
                this.f8748b = aVar;
                this.f8749c = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f8748b.accept(this.f8749c);
            }
        }

        b(Handler handler, Callable callable, d0.a aVar) {
            this.f8745b = callable;
            this.f8746c = aVar;
            this.f8747d = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f8745b.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f8747d.post(new a(this.f8746c, obj));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ThreadPoolExecutor a(String str, int i4, int i5) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i5, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i4));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Executor executor, Callable callable, d0.a aVar) {
        executor.execute(new b(c0.b.a(), callable, aVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object c(ExecutorService executorService, Callable callable, int i4) {
        try {
            return executorService.submit(callable).get(i4, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e4) {
            throw e4;
        } catch (ExecutionException e5) {
            throw new RuntimeException(e5);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
