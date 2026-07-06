package b4;

import a4.k;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class b implements b4.a {
    private final k a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f8712b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    private final Executor f8713c = new a();

    /* loaded from: classes.dex */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            b.this.d(runnable);
        }
    }

    public b(Executor executor) {
        this.a = new k(executor);
    }

    @Override // b4.a
    public Executor a() {
        return this.f8713c;
    }

    @Override // b4.a
    public void b(Runnable runnable) {
        this.a.execute(runnable);
    }

    @Override // b4.a
    public k c() {
        return this.a;
    }

    public void d(Runnable runnable) {
        this.f8712b.post(runnable);
    }
}
