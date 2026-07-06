package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* loaded from: classes4.dex */
public final class M5 extends BaseRequestConfig.DataSource {
    public final C0284em a;

    /* renamed from: b, reason: collision with root package name */
    public final SdkEnvironmentProvider f10343b;

    public M5(C0284em c0284em, SdkEnvironmentProvider sdkEnvironmentProvider, PlatformIdentifiers platformIdentifiers, Object obj) {
        super(new SdkIdentifiers(c0284em.c(), c0284em.a(), c0284em.b()), sdkEnvironmentProvider, platformIdentifiers, obj);
        this.a = c0284em;
        this.f10343b = sdkEnvironmentProvider;
    }
}
