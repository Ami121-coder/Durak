package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.kd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0429kd extends SafeRunnable {
    public final /* synthetic */ C0504nd a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f11567b;

    public C0429kd(C0504nd c0504nd, boolean z4) {
        this.a = c0504nd;
        this.f11567b = z4;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0504nd.a(this.a).a(this.f11567b, false);
    }
}
