package androidx.activity;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.Lifecycle;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    private final Runnable a;

    /* renamed from: b, reason: collision with root package name */
    private final d0.a f1977b;

    /* renamed from: c, reason: collision with root package name */
    private final a7.i f1978c;

    /* renamed from: d, reason: collision with root package name */
    private u f1979d;

    /* renamed from: e, reason: collision with root package name */
    private OnBackInvokedCallback f1980e;

    /* renamed from: f, reason: collision with root package name */
    private OnBackInvokedDispatcher f1981f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1982g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1983h;

    /* loaded from: classes.dex */
    private final class LifecycleOnBackPressedCancellable implements androidx.lifecycle.j, androidx.activity.c {

        /* renamed from: b, reason: collision with root package name */
        private final Lifecycle f1984b;

        /* renamed from: c, reason: collision with root package name */
        private final u f1985c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.activity.c f1986d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f1987e;

        public LifecycleOnBackPressedCancellable(OnBackPressedDispatcher onBackPressedDispatcher, Lifecycle lifecycle, u uVar) {
            kotlin.jvm.internal.p.i(lifecycle, "lifecycle");
            kotlin.jvm.internal.p.i(uVar, "onBackPressedCallback");
            this.f1987e = onBackPressedDispatcher;
            this.f1984b = lifecycle;
            this.f1985c = uVar;
            lifecycle.addObserver(this);
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f1984b.removeObserver(this);
            this.f1985c.removeCancellable(this);
            androidx.activity.c cVar = this.f1986d;
            if (cVar != null) {
                cVar.cancel();
            }
            this.f1986d = null;
        }

        @Override // androidx.lifecycle.j
        public void onStateChanged(androidx.lifecycle.n nVar, Lifecycle.Event event) {
            kotlin.jvm.internal.p.i(nVar, "source");
            kotlin.jvm.internal.p.i(event, "event");
            if (event == Lifecycle.Event.ON_START) {
                this.f1986d = this.f1987e.j(this.f1985c);
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.c cVar = this.f1986d;
                if (cVar != null) {
                    cVar.cancel();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class a {
        public static final a a = new a();

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(l7.a aVar) {
            kotlin.jvm.internal.p.i(aVar, "$onBackInvoked");
            aVar.invoke();
        }

        public final OnBackInvokedCallback b(final l7.a aVar) {
            kotlin.jvm.internal.p.i(aVar, "onBackInvoked");
            return new OnBackInvokedCallback() { // from class: androidx.activity.v
                public final void onBackInvoked() {
                    OnBackPressedDispatcher.a.c(aVar);
                }
            };
        }

        public final void d(Object obj, int i4, Object obj2) {
            kotlin.jvm.internal.p.i(obj, "dispatcher");
            kotlin.jvm.internal.p.i(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i4, (OnBackInvokedCallback) obj2);
        }

        public final void e(Object obj, Object obj2) {
            kotlin.jvm.internal.p.i(obj, "dispatcher");
            kotlin.jvm.internal.p.i(obj2, "callback");
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public static final b a = new b();

        /* loaded from: classes.dex */
        public static final class a implements OnBackAnimationCallback {
            final /* synthetic */ l7.l a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ l7.l f1988b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ l7.a f1989c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ l7.a f1990d;

            a(l7.l lVar, l7.l lVar2, l7.a aVar, l7.a aVar2) {
                this.a = lVar;
                this.f1988b = lVar2;
                this.f1989c = aVar;
                this.f1990d = aVar2;
            }

            public void onBackCancelled() {
                this.f1990d.invoke();
            }

            public void onBackInvoked() {
                this.f1989c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                kotlin.jvm.internal.p.i(backEvent, "backEvent");
                this.f1988b.invoke(new androidx.activity.b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                kotlin.jvm.internal.p.i(backEvent, "backEvent");
                this.a.invoke(new androidx.activity.b(backEvent));
            }
        }

        private b() {
        }

        public final OnBackInvokedCallback a(l7.l lVar, l7.l lVar2, l7.a aVar, l7.a aVar2) {
            kotlin.jvm.internal.p.i(lVar, "onBackStarted");
            kotlin.jvm.internal.p.i(lVar2, "onBackProgressed");
            kotlin.jvm.internal.p.i(aVar, "onBackInvoked");
            kotlin.jvm.internal.p.i(aVar2, "onBackCancelled");
            return new a(lVar, lVar2, aVar, aVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c implements androidx.activity.c {

        /* renamed from: b, reason: collision with root package name */
        private final u f1991b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ OnBackPressedDispatcher f1992c;

        public c(OnBackPressedDispatcher onBackPressedDispatcher, u uVar) {
            kotlin.jvm.internal.p.i(uVar, "onBackPressedCallback");
            this.f1992c = onBackPressedDispatcher;
            this.f1991b = uVar;
        }

        @Override // androidx.activity.c
        public void cancel() {
            this.f1992c.f1978c.remove(this.f1991b);
            if (kotlin.jvm.internal.p.e(this.f1992c.f1979d, this.f1991b)) {
                this.f1991b.handleOnBackCancelled();
                this.f1992c.f1979d = null;
            }
            this.f1991b.removeCancellable(this);
            l7.a enabledChangedCallback$activity_release = this.f1991b.getEnabledChangedCallback$activity_release();
            if (enabledChangedCallback$activity_release != null) {
                enabledChangedCallback$activity_release.invoke();
            }
            this.f1991b.setEnabledChangedCallback$activity_release(null);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this(runnable, null);
    }

    public OnBackPressedDispatcher(Runnable runnable, d0.a aVar) {
        this.a = runnable;
        this.f1977b = aVar;
        this.f1978c = new a7.i();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33) {
            this.f1980e = i4 >= 34 ? b.a.a(new l7.l() { // from class: androidx.activity.OnBackPressedDispatcher.1
                {
                    super(1);
                }

                public final void a(androidx.activity.b bVar) {
                    kotlin.jvm.internal.p.i(bVar, "backEvent");
                    OnBackPressedDispatcher.this.n(bVar);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((androidx.activity.b) obj);
                    return z6.q.a;
                }
            }, new l7.l() { // from class: androidx.activity.OnBackPressedDispatcher.2
                {
                    super(1);
                }

                public final void a(androidx.activity.b bVar) {
                    kotlin.jvm.internal.p.i(bVar, "backEvent");
                    OnBackPressedDispatcher.this.m(bVar);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((androidx.activity.b) obj);
                    return z6.q.a;
                }
            }, new l7.a() { // from class: androidx.activity.OnBackPressedDispatcher.3
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m1invoke();
                    return z6.q.a;
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m1invoke() {
                    OnBackPressedDispatcher.this.l();
                }
            }, new l7.a() { // from class: androidx.activity.OnBackPressedDispatcher.4
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m2invoke();
                    return z6.q.a;
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m2invoke() {
                    OnBackPressedDispatcher.this.k();
                }
            }) : a.a.b(new l7.a() { // from class: androidx.activity.OnBackPressedDispatcher.5
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m3invoke();
                    return z6.q.a;
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m3invoke() {
                    OnBackPressedDispatcher.this.l();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void k() {
        u uVar;
        u uVar2 = this.f1979d;
        if (uVar2 == null) {
            a7.i iVar = this.f1978c;
            ListIterator listIterator = iVar.listIterator(iVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    uVar = 0;
                    break;
                } else {
                    uVar = listIterator.previous();
                    if (((u) uVar).isEnabled()) {
                        break;
                    }
                }
            }
            uVar2 = uVar;
        }
        this.f1979d = null;
        if (uVar2 != null) {
            uVar2.handleOnBackCancelled();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    public final void m(androidx.activity.b bVar) {
        u uVar;
        u uVar2 = this.f1979d;
        if (uVar2 == null) {
            a7.i iVar = this.f1978c;
            ListIterator listIterator = iVar.listIterator(iVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    uVar = 0;
                    break;
                } else {
                    uVar = listIterator.previous();
                    if (((u) uVar).isEnabled()) {
                        break;
                    }
                }
            }
            uVar2 = uVar;
        }
        if (uVar2 != null) {
            uVar2.handleOnBackProgressed(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(androidx.activity.b bVar) {
        Object obj;
        a7.i iVar = this.f1978c;
        ListIterator listIterator = iVar.listIterator(iVar.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            } else {
                obj = listIterator.previous();
                if (((u) obj).isEnabled()) {
                    break;
                }
            }
        }
        u uVar = (u) obj;
        if (this.f1979d != null) {
            k();
        }
        this.f1979d = uVar;
        if (uVar != null) {
            uVar.handleOnBackStarted(bVar);
        }
    }

    private final void p(boolean z4) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f1981f;
        OnBackInvokedCallback onBackInvokedCallback = this.f1980e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z4 && !this.f1982g) {
            a.a.d(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f1982g = true;
        } else {
            if (z4 || !this.f1982g) {
                return;
            }
            a.a.e(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f1982g = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        boolean z4 = this.f1983h;
        a7.i iVar = this.f1978c;
        boolean z5 = false;
        if (!(iVar instanceof Collection) || !iVar.isEmpty()) {
            Iterator it = iVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((u) it.next()).isEnabled()) {
                    z5 = true;
                    break;
                }
            }
        }
        this.f1983h = z5;
        if (z5 != z4) {
            d0.a aVar = this.f1977b;
            if (aVar != null) {
                aVar.accept(Boolean.valueOf(z5));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                p(z5);
            }
        }
    }

    public final void h(u uVar) {
        kotlin.jvm.internal.p.i(uVar, "onBackPressedCallback");
        j(uVar);
    }

    public final void i(androidx.lifecycle.n nVar, u uVar) {
        kotlin.jvm.internal.p.i(nVar, "owner");
        kotlin.jvm.internal.p.i(uVar, "onBackPressedCallback");
        Lifecycle lifecycle = nVar.getLifecycle();
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        uVar.addCancellable(new LifecycleOnBackPressedCancellable(this, lifecycle, uVar));
        q();
        uVar.setEnabledChangedCallback$activity_release(new OnBackPressedDispatcher$addCallback$1(this));
    }

    public final androidx.activity.c j(u uVar) {
        kotlin.jvm.internal.p.i(uVar, "onBackPressedCallback");
        this.f1978c.add(uVar);
        c cVar = new c(this, uVar);
        uVar.addCancellable(cVar);
        q();
        uVar.setEnabledChangedCallback$activity_release(new OnBackPressedDispatcher$addCancellableCallback$1(this));
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void l() {
        u uVar;
        u uVar2 = this.f1979d;
        if (uVar2 == null) {
            a7.i iVar = this.f1978c;
            ListIterator listIterator = iVar.listIterator(iVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    uVar = 0;
                    break;
                } else {
                    uVar = listIterator.previous();
                    if (((u) uVar).isEnabled()) {
                        break;
                    }
                }
            }
            uVar2 = uVar;
        }
        this.f1979d = null;
        if (uVar2 != null) {
            uVar2.handleOnBackPressed();
            return;
        }
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void o(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        kotlin.jvm.internal.p.i(onBackInvokedDispatcher, "invoker");
        this.f1981f = onBackInvokedDispatcher;
        p(this.f1983h);
    }
}
