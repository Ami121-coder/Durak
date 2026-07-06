package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: io.appmetrica.analytics.impl.kn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C0439kn implements InterfaceC0436kk, InterfaceC0724w9 {
    public final Fa a;

    /* renamed from: b, reason: collision with root package name */
    public final Jl f11581b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f11582c = new AtomicBoolean(false);

    public C0439kn(Fa fa, Jl jl) {
        this.a = fa;
        this.f11581b = jl;
        Objects.toString(fa.b());
    }

    public void a() {
    }

    public final void a(NetworkTask networkTask) {
        C0526oa.I.getClass();
        NetworkServiceLocator.getInstance().getNetworkCore().startTask(networkTask);
    }

    public final void b() {
        if (this.f11582c.get()) {
            return;
        }
        g();
    }

    public final void c() {
        if (this.f11582c.get()) {
            return;
        }
        f();
        a();
    }

    public final Fa d() {
        return this.a;
    }

    public final boolean e() {
        return this.f11582c.get();
    }

    public void f() {
        this.f11581b.a();
    }

    public void g() {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0436kk
    public final void onCreate() {
        this.f11582c.compareAndSet(true, false);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0436kk
    public final void onDestroy() {
        if (this.f11582c.compareAndSet(false, true)) {
            a();
        }
    }
}
