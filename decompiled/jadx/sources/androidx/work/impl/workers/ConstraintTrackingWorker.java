package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import s3.j;
import v3.c;
import v3.d;
import z3.p;

/* loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {

    /* renamed from: g, reason: collision with root package name */
    private static final String f8651g = k.f("ConstraintTrkngWrkr");

    /* renamed from: b, reason: collision with root package name */
    private WorkerParameters f8652b;

    /* renamed from: c, reason: collision with root package name */
    final Object f8653c;

    /* renamed from: d, reason: collision with root package name */
    volatile boolean f8654d;

    /* renamed from: e, reason: collision with root package name */
    androidx.work.impl.utils.futures.a f8655e;

    /* renamed from: f, reason: collision with root package name */
    private ListenableWorker f8656f;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ListenableFuture f8658b;

        b(ListenableFuture listenableFuture) {
            this.f8658b = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.f8653c) {
                try {
                    if (ConstraintTrackingWorker.this.f8654d) {
                        ConstraintTrackingWorker.this.d();
                    } else {
                        ConstraintTrackingWorker.this.f8655e.q(this.f8658b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f8652b = workerParameters;
        this.f8653c = new Object();
        this.f8654d = false;
        this.f8655e = androidx.work.impl.utils.futures.a.s();
    }

    public WorkDatabase a() {
        return j.k(getApplicationContext()).o();
    }

    @Override // v3.c
    public void b(List list) {
        k.c().a(f8651g, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f8653c) {
            this.f8654d = true;
        }
    }

    void c() {
        this.f8655e.o(ListenableWorker.a.a());
    }

    void d() {
        this.f8655e.o(ListenableWorker.a.b());
    }

    void e() {
        String i4 = getInputData().i("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(i4)) {
            k.c().b(f8651g, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        ListenableWorker b2 = getWorkerFactory().b(getApplicationContext(), i4, this.f8652b);
        this.f8656f = b2;
        if (b2 == null) {
            k.c().a(f8651g, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        p g4 = a().B().g(getId().toString());
        if (g4 == null) {
            c();
            return;
        }
        d dVar = new d(getApplicationContext(), getTaskExecutor(), this);
        dVar.d(Collections.singletonList(g4));
        if (!dVar.c(getId().toString())) {
            k.c().a(f8651g, String.format("Constraints not met for delegate %s. Requesting retry.", i4), new Throwable[0]);
            d();
            return;
        }
        k.c().a(f8651g, String.format("Constraints met for delegate %s", i4), new Throwable[0]);
        try {
            ListenableFuture startWork = this.f8656f.startWork();
            startWork.addListener(new b(startWork), getBackgroundExecutor());
        } catch (Throwable th) {
            k c2 = k.c();
            String str = f8651g;
            c2.a(str, String.format("Delegated worker %s threw exception in startWork.", i4), th);
            synchronized (this.f8653c) {
                try {
                    if (this.f8654d) {
                        k.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                        d();
                    } else {
                        c();
                    }
                } finally {
                }
            }
        }
    }

    @Override // v3.c
    public void f(List list) {
    }

    @Override // androidx.work.ListenableWorker
    public b4.a getTaskExecutor() {
        return j.k(getApplicationContext()).p();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f8656f;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f8656f;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.f8656f.stop();
    }

    @Override // androidx.work.ListenableWorker
    public ListenableFuture startWork() {
        getBackgroundExecutor().execute(new a());
        return this.f8655e;
    }
}
