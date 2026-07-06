package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;

/* loaded from: classes4.dex */
public final class Ph implements Provider {
    public final /* synthetic */ C0790z0 a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10472b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ReporterConfig f10473c;

    public Ph(C0790z0 c0790z0, Context context, ReporterConfig reporterConfig) {
        this.a = c0790z0;
        this.f10472b = context;
        this.f10473c = reporterConfig;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    public final Object get() {
        C0790z0 c0790z0 = this.a;
        Context context = this.f10472b;
        ReporterConfig reporterConfig = this.f10473c;
        c0790z0.getClass();
        return C0765y0.a(context).f().c(reporterConfig);
    }
}
