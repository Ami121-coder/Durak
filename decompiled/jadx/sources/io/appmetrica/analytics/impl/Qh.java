package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* loaded from: classes4.dex */
public final class Qh implements Runnable {
    public final /* synthetic */ ECommerceEvent a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10515b;

    public Qh(C0306fi c0306fi, ECommerceEvent eCommerceEvent) {
        this.f10515b = c0306fi;
        this.a = eCommerceEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10515b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportECommerce(this.a);
    }
}
