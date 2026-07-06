package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.w1;

/* loaded from: classes.dex */
public final class JobListenableFuture implements ListenableFuture {

    /* renamed from: b, reason: collision with root package name */
    private final w1 f8472b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.a f8473c;

    public JobListenableFuture(w1 w1Var, androidx.work.impl.utils.futures.a aVar) {
        kotlin.jvm.internal.p.i(w1Var, "job");
        kotlin.jvm.internal.p.i(aVar, "underlying");
        this.f8472b = w1Var;
        this.f8473c = aVar;
        w1Var.j(new l7.l() { // from class: androidx.work.JobListenableFuture.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return z6.q.a;
            }

            public final void invoke(Throwable th) {
                if (th == null) {
                    if (!JobListenableFuture.this.f8473c.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                } else {
                    if (th instanceof CancellationException) {
                        JobListenableFuture.this.f8473c.cancel(true);
                        return;
                    }
                    androidx.work.impl.utils.futures.a aVar2 = JobListenableFuture.this.f8473c;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    aVar2.p(th);
                }
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ JobListenableFuture(kotlinx.coroutines.w1 r1, androidx.work.impl.utils.futures.a r2, int r3, kotlin.jvm.internal.i r4) {
        /*
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto Ld
            androidx.work.impl.utils.futures.a r2 = androidx.work.impl.utils.futures.a.s()
            java.lang.String r3 = "create()"
            kotlin.jvm.internal.p.h(r2, r3)
        Ld:
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.JobListenableFuture.<init>(kotlinx.coroutines.w1, androidx.work.impl.utils.futures.a, int, kotlin.jvm.internal.i):void");
    }

    public void addListener(Runnable runnable, Executor executor) {
        this.f8473c.addListener(runnable, executor);
    }

    public final void b(Object obj) {
        this.f8473c.o(obj);
    }

    public boolean cancel(boolean z4) {
        return this.f8473c.cancel(z4);
    }

    public Object get() {
        return this.f8473c.get();
    }

    public Object get(long j2, TimeUnit timeUnit) {
        return this.f8473c.get(j2, timeUnit);
    }

    public boolean isCancelled() {
        return this.f8473c.isCancelled();
    }

    public boolean isDone() {
        return this.f8473c.isDone();
    }
}
