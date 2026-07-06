package io.appmetrica.analytics.location.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory;

/* loaded from: classes4.dex */
public final class g implements LastKnownLocationExtractorProviderFactory {
    public final LastKnownLocationExtractorProvider a;

    /* renamed from: b, reason: collision with root package name */
    public final c f12255b = new c(Application.s("﹏"));

    /* renamed from: c, reason: collision with root package name */
    public final v f12256c = new v(Application.s("﹐"), new f(), Application.s("﹑"));

    /* renamed from: d, reason: collision with root package name */
    public final v f12257d = new v(Application.s("﹒"), new e(), Application.s("\ufe53"));

    public g(LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.a = lastKnownLocationExtractorProvider;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    public final LastKnownLocationExtractorProvider getGplLastKnownLocationExtractorProvider() {
        return this.f12255b;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    public final LastKnownLocationExtractorProvider getGpsLastKnownLocationExtractorProvider() {
        return this.f12257d;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    public final LastKnownLocationExtractorProvider getNetworkLastKnownLocationExtractorProvider() {
        return this.f12256c;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    public final LastKnownLocationExtractorProvider getPassiveLastKnownLocationExtractorProvider() {
        return this.a;
    }
}
