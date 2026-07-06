package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;

/* renamed from: io.appmetrica.analytics.impl.l1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0442l1 implements Runnable {
    public final /* synthetic */ ExternalAttribution a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11590b;

    public RunnableC0442l1(C0666u1 c0666u1, ExternalAttribution externalAttribution) {
        this.f11590b = c0666u1;
        this.a = externalAttribution;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11590b).a(this.a);
    }
}
