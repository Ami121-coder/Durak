package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleConfig;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext;

/* renamed from: io.appmetrica.analytics.impl.uk, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0685uk implements ServiceModuleReporterComponentContext {
    public final Zj a;

    /* renamed from: b, reason: collision with root package name */
    public final Yj f12040b;

    public C0685uk(Y4 y4, C0545p4 c0545p4) {
        C0635sk c0635sk = null;
        this.a = new Zj(y4, c0635sk, 2, c0635sk);
        this.f12040b = new Yj(c0545p4);
    }

    public final Yj a() {
        return this.f12040b;
    }

    public final Zj b() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext
    public final ServiceComponentModuleConfig getConfig() {
        return this.f12040b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext
    public final ServiceComponentModuleReporter getReporter() {
        return this.a;
    }
}
