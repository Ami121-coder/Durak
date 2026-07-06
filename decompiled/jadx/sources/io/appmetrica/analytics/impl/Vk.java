package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* loaded from: classes4.dex */
public final class Vk {
    public final C0515o a;

    /* renamed from: b, reason: collision with root package name */
    public final C0496n5 f10717b;

    /* renamed from: c, reason: collision with root package name */
    public final ActivityLifecycleListener f10718c;

    /* renamed from: d, reason: collision with root package name */
    public final ActivityLifecycleListener f10719d;

    /* renamed from: e, reason: collision with root package name */
    public final C0565q f10720e;

    /* renamed from: f, reason: collision with root package name */
    public final C0465m f10721f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10722g;

    public Vk(C0515o c0515o, C0465m c0465m) {
        this(c0515o, c0465m, new C0496n5(), new C0565q());
    }

    public Vk(C0515o c0515o, C0465m c0465m, C0496n5 c0496n5, C0565q c0565q) {
        this.f10722g = false;
        this.a = c0515o;
        this.f10721f = c0465m;
        this.f10717b = c0496n5;
        this.f10720e = c0565q;
        this.f10718c = new ActivityLifecycleListener() { // from class: io.appmetrica.analytics.impl.xp
            @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
            public final void onEvent(Activity activity, ActivityEvent activityEvent) {
                Vk.this.a(activity, activityEvent);
            }
        };
        this.f10719d = new ActivityLifecycleListener() { // from class: io.appmetrica.analytics.impl.yp
            @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
            public final void onEvent(Activity activity, ActivityEvent activityEvent) {
                Vk.this.b(activity, activityEvent);
            }
        };
    }

    public final synchronized EnumC0490n a() {
        try {
            if (!this.f10722g) {
                this.a.registerListener(this.f10718c, ActivityEvent.RESUMED);
                this.a.registerListener(this.f10719d, ActivityEvent.PAUSED);
                this.f10722g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a.f11736b;
    }

    public final void a(final Activity activity, ActivityEvent activityEvent) {
        synchronized (this) {
            C0496n5 c0496n5 = this.f10717b;
            InterfaceC0173ae interfaceC0173ae = new InterfaceC0173ae() { // from class: io.appmetrica.analytics.impl.zp
                @Override // io.appmetrica.analytics.impl.InterfaceC0173ae
                public final void consume(Object obj) {
                    Vk.this.a(activity, (C0378ic) obj);
                }
            };
            c0496n5.getClass();
            C0215c4.l().f11002c.a().execute(new RunnableC0471m5(c0496n5, interfaceC0173ae));
        }
    }

    public final void a(Activity activity, C0378ic c0378ic) {
        if (this.f10722g && this.f10720e.a(activity, EnumC0540p.a)) {
            c0378ic.a(activity);
        }
    }

    public final void b(final Activity activity, ActivityEvent activityEvent) {
        synchronized (this) {
            C0496n5 c0496n5 = this.f10717b;
            InterfaceC0173ae interfaceC0173ae = new InterfaceC0173ae() { // from class: io.appmetrica.analytics.impl.wp
                @Override // io.appmetrica.analytics.impl.InterfaceC0173ae
                public final void consume(Object obj) {
                    Vk.this.b(activity, (C0378ic) obj);
                }
            };
            c0496n5.getClass();
            C0215c4.l().f11002c.a().execute(new RunnableC0471m5(c0496n5, interfaceC0173ae));
        }
    }

    public final void b(Activity activity, C0378ic c0378ic) {
        if (this.f10722g && this.f10720e.a(activity, EnumC0540p.f11796b)) {
            c0378ic.b(activity);
        }
    }
}
