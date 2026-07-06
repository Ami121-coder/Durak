package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.DeferredDeeplinkListener;

/* renamed from: io.appmetrica.analytics.impl.b1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0186b1 implements Runnable {
    public final /* synthetic */ DeferredDeeplinkListener a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10957b;

    public RunnableC0186b1(C0666u1 c0666u1, DeferredDeeplinkListener deferredDeeplinkListener) {
        this.f10957b = c0666u1;
        this.a = deferredDeeplinkListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10957b.a.getClass();
        C0765y0 c0765y0 = C0765y0.f12195e;
        c0765y0.f().a(this.a);
    }
}
