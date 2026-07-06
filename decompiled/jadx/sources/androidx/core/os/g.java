package androidx.core.os;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public abstract class g {

    /* loaded from: classes.dex */
    private static class a implements Executor {

        /* renamed from: b, reason: collision with root package name */
        private final Handler f4614b;

        a(Handler handler) {
            this.f4614b = (Handler) d0.g.f(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f4614b.post((Runnable) d0.g.f(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f4614b + " is shutting down");
        }
    }

    public static Executor a(Handler handler) {
        return new a(handler);
    }
}
