package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class Ke implements InterfaceC0702vc, ActivationBarrierCallback {
    public final InterfaceC0624s9 a;

    /* renamed from: b, reason: collision with root package name */
    public final C0677uc f10285b;

    /* renamed from: c, reason: collision with root package name */
    public final C0677uc f10286c;

    public Ke(InterfaceC0624s9 interfaceC0624s9, Pg pg, C0545p4 c0545p4, Ve ve) {
        this.a = interfaceC0624s9;
        C0677uc c0677uc = new C0677uc(pg, c0545p4, ve);
        this.f10285b = c0677uc;
        this.f10286c = c0677uc;
        if (c0677uc.b()) {
            return;
        }
        C0526oa.k().a().subscribe(TimeUnit.SECONDS.toMillis(J7.a.longValue()), C0526oa.k().w().d(), this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0702vc
    public final G8 a() {
        return this.f10286c;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
    public final void onWaitFinished() {
        this.f10285b.a();
        ((C0446l5) this.a.a()).e();
    }
}
