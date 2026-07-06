package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.a0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0159a0 extends SafeRunnable {
    public final /* synthetic */ C0185b0 a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10899b;

    public C0159a0(C0185b0 c0185b0, Context context) {
        this.a = c0185b0;
        this.f10899b = context;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0185b0 c0185b0 = this.a;
        Context context = this.f10899b;
        c0185b0.getClass();
        c0185b0.a(context, AppMetricaLibraryAdapterConfig.newConfigBuilder().build());
    }
}
