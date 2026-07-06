package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;

/* renamed from: io.appmetrica.analytics.impl.k1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0417k1 implements Runnable {
    public final /* synthetic */ AnrListener a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11536b;

    public RunnableC0417k1(C0666u1 c0666u1, AnrListener anrListener) {
        this.f11536b = c0666u1;
        this.a = anrListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11536b).a(this.a);
    }
}
