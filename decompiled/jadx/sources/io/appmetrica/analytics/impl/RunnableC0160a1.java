package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkParametersListener;

/* renamed from: io.appmetrica.analytics.impl.a1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0160a1 implements Runnable {
    public final /* synthetic */ DeferredDeeplinkParametersListener a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10900b;

    public RunnableC0160a1(C0666u1 c0666u1, DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.f10900b = c0666u1;
        this.a = deferredDeeplinkParametersListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10900b.a.getClass();
        C0765y0 c0765y0 = C0765y0.f12195e;
        c0765y0.f().a(this.a);
    }
}
