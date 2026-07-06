package a4;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.e;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public class o implements Runnable {

    /* renamed from: h, reason: collision with root package name */
    static final String f1923h = androidx.work.k.f("WorkForegroundRunnable");

    /* renamed from: b, reason: collision with root package name */
    final androidx.work.impl.utils.futures.a f1924b = androidx.work.impl.utils.futures.a.s();

    /* renamed from: c, reason: collision with root package name */
    final Context f1925c;

    /* renamed from: d, reason: collision with root package name */
    final z3.p f1926d;

    /* renamed from: e, reason: collision with root package name */
    final ListenableWorker f1927e;

    /* renamed from: f, reason: collision with root package name */
    final androidx.work.f f1928f;

    /* renamed from: g, reason: collision with root package name */
    final b4.a f1929g;

    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.a f1930b;

        a(androidx.work.impl.utils.futures.a aVar) {
            this.f1930b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1930b.q(o.this.f1927e.getForegroundInfoAsync());
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.a f1932b;

        b(androidx.work.impl.utils.futures.a aVar) {
            this.f1932b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                e eVar = (e) this.f1932b.get();
                if (eVar == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", o.this.f1926d.f15027c));
                }
                androidx.work.k.c().a(o.f1923h, String.format("Updating notification for %s", o.this.f1926d.f15027c), new Throwable[0]);
                o.this.f1927e.setRunInForeground(true);
                o oVar = o.this;
                oVar.f1924b.q(oVar.f1928f.a(oVar.f1925c, oVar.f1927e.getId(), eVar));
            } catch (Throwable th) {
                o.this.f1924b.p(th);
            }
        }
    }

    public o(Context context, z3.p pVar, ListenableWorker listenableWorker, androidx.work.f fVar, b4.a aVar) {
        this.f1925c = context;
        this.f1926d = pVar;
        this.f1927e = listenableWorker;
        this.f1928f = fVar;
        this.f1929g = aVar;
    }

    public ListenableFuture a() {
        return this.f1924b;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f1926d.f15041q || androidx.core.os.a.b()) {
            this.f1924b.o(null);
            return;
        }
        androidx.work.impl.utils.futures.a s4 = androidx.work.impl.utils.futures.a.s();
        this.f1929g.a().execute(new a(s4));
        s4.addListener(new b(s4), this.f1929g.a());
    }
}
