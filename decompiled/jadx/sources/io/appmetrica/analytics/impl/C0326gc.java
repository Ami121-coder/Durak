package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;

/* renamed from: io.appmetrica.analytics.impl.gc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0326gc extends Vn {

    /* renamed from: b, reason: collision with root package name */
    public final AppMetricaConfig f11334b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0326gc(Ua ua, AppMetricaConfig appMetricaConfig) {
        super(ua);
        String str = appMetricaConfig.apiKey;
        this.f11334b = appMetricaConfig;
    }

    public final Va a() {
        return this.a.a().a(this.f11334b);
    }
}
