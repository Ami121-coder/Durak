package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* loaded from: classes4.dex */
public final class Z0 implements Runnable {
    public final /* synthetic */ ECommerceEvent a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10881b;

    public Z0(C0666u1 c0666u1, ECommerceEvent eCommerceEvent) {
        this.f10881b = c0666u1;
        this.a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f10881b).reportECommerce(this.a);
    }
}
