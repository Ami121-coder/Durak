package a4;

import android.content.Context;
import androidx.work.WorkInfo$State;
import androidx.work.e;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* loaded from: classes.dex */
public class p implements androidx.work.f {

    /* renamed from: d, reason: collision with root package name */
    private static final String f1934d = androidx.work.k.f("WMFgUpdater");
    private final b4.a a;

    /* renamed from: b, reason: collision with root package name */
    final y3.a f1935b;

    /* renamed from: c, reason: collision with root package name */
    final z3.q f1936c;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.a f1937b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ UUID f1938c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f1939d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f1940e;

        a(androidx.work.impl.utils.futures.a aVar, UUID uuid, e eVar, Context context) {
            this.f1937b = aVar;
            this.f1938c = uuid;
            this.f1939d = eVar;
            this.f1940e = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f1937b.isCancelled()) {
                    String uuid = this.f1938c.toString();
                    WorkInfo$State f4 = p.this.f1936c.f(uuid);
                    if (f4 == null || f4.a()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    p.this.f1935b.b(uuid, this.f1939d);
                    this.f1940e.startService(androidx.work.impl.foreground.a.a(this.f1940e, uuid, this.f1939d));
                }
                this.f1937b.o(null);
            } catch (Throwable th) {
                this.f1937b.p(th);
            }
        }
    }

    public p(WorkDatabase workDatabase, y3.a aVar, b4.a aVar2) {
        this.f1935b = aVar;
        this.a = aVar2;
        this.f1936c = workDatabase.B();
    }

    @Override // androidx.work.f
    public ListenableFuture a(Context context, UUID uuid, e eVar) {
        androidx.work.impl.utils.futures.a s4 = androidx.work.impl.utils.futures.a.s();
        this.a.b(new a(s4, uuid, eVar, context));
        return s4;
    }
}
