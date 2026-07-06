package a4;

import android.content.Context;
import androidx.work.WorkInfo$State;
import androidx.work.d;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* loaded from: classes.dex */
public class q implements androidx.work.n {

    /* renamed from: c, reason: collision with root package name */
    static final String f1942c = androidx.work.k.f("WorkProgressUpdater");
    final WorkDatabase a;

    /* renamed from: b, reason: collision with root package name */
    final b4.a f1943b;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ UUID f1944b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f1945c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.a f1946d;

        a(UUID uuid, d dVar, androidx.work.impl.utils.futures.a aVar) {
            this.f1944b = uuid;
            this.f1945c = dVar;
            this.f1946d = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            z3.p g4;
            String uuid = this.f1944b.toString();
            androidx.work.k c2 = androidx.work.k.c();
            String str = q.f1942c;
            c2.a(str, String.format("Updating progress for %s (%s)", this.f1944b, this.f1945c), new Throwable[0]);
            q.this.a.c();
            try {
                g4 = q.this.a.B().g(uuid);
            } finally {
                try {
                } finally {
                }
            }
            if (g4 == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (g4.f15026b == WorkInfo$State.RUNNING) {
                q.this.a.A().c(new z3.m(uuid, this.f1945c));
            } else {
                androidx.work.k.c().h(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", uuid), new Throwable[0]);
            }
            this.f1946d.o(null);
            q.this.a.r();
        }
    }

    public q(WorkDatabase workDatabase, b4.a aVar) {
        this.a = workDatabase;
        this.f1943b = aVar;
    }

    @Override // androidx.work.n
    public ListenableFuture a(Context context, UUID uuid, d dVar) {
        androidx.work.impl.utils.futures.a s4 = androidx.work.impl.utils.futures.a.s();
        this.f1943b.b(new a(uuid, dVar, s4));
        return s4;
    }
}
