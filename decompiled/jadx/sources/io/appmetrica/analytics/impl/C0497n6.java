package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* renamed from: io.appmetrica.analytics.impl.n6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0497n6 {
    public final C0708vi a;

    /* renamed from: b, reason: collision with root package name */
    public final Eh f11692b;

    public C0497n6(Af af, E8 e8, C0708vi c0708vi, AppMetricaConfig appMetricaConfig) {
        this.a = c0708vi;
        this.f11692b = new Eh(af, new CounterConfiguration(appMetricaConfig, CounterConfigurationReporterType.CRASH), e8, appMetricaConfig.userProfileID);
    }

    public final Eh a() {
        return this.f11692b;
    }
}
