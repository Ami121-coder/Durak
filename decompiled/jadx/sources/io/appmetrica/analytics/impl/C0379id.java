package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.id, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0379id extends SafeRunnable {
    public final /* synthetic */ C0504nd a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ModuleEvent f11433b;

    public C0379id(C0504nd c0504nd, ModuleEvent moduleEvent) {
        this.a = c0504nd;
        this.f11433b = moduleEvent;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0504nd.a(this.a).reportEvent(this.f11433b);
    }
}
