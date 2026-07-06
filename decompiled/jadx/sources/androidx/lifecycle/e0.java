package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public class e0 {
    private final p a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f5600b;

    /* renamed from: c, reason: collision with root package name */
    private a f5601c;

    /* loaded from: classes.dex */
    public static final class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final p f5602b;

        /* renamed from: c, reason: collision with root package name */
        private final Lifecycle.Event f5603c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f5604d;

        public a(p pVar, Lifecycle.Event event) {
            kotlin.jvm.internal.p.i(pVar, "registry");
            kotlin.jvm.internal.p.i(event, "event");
            this.f5602b = pVar;
            this.f5603c = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5604d) {
                return;
            }
            this.f5602b.e(this.f5603c);
            this.f5604d = true;
        }
    }

    public e0(n nVar) {
        kotlin.jvm.internal.p.i(nVar, "provider");
        this.a = new p(nVar);
        this.f5600b = new Handler();
    }

    private final void f(Lifecycle.Event event) {
        a aVar = this.f5601c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.a, event);
        this.f5601c = aVar2;
        Handler handler = this.f5600b;
        kotlin.jvm.internal.p.f(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }

    public Lifecycle a() {
        return this.a;
    }

    public void b() {
        f(Lifecycle.Event.ON_START);
    }

    public void c() {
        f(Lifecycle.Event.ON_CREATE);
    }

    public void d() {
        f(Lifecycle.Event.ON_STOP);
        f(Lifecycle.Event.ON_DESTROY);
    }

    public void e() {
        f(Lifecycle.Event.ON_START);
    }
}
