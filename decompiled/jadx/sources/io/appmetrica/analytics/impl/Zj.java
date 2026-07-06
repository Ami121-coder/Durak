package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleCounterReport;

/* loaded from: classes4.dex */
public final class Zj implements ServiceComponentModuleReporter {
    public final Y4 a;

    /* renamed from: b, reason: collision with root package name */
    public final C0635sk f10897b;

    public Zj(Y4 y4, C0635sk c0635sk) {
        this.a = y4;
        this.f10897b = c0635sk;
    }

    public /* synthetic */ Zj(Y4 y4, C0635sk c0635sk, int i4, kotlin.jvm.internal.i iVar) {
        this(y4, (i4 & 2) != 0 ? new C0635sk() : c0635sk);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter
    public final void handleReport(ServiceModuleCounterReport serviceModuleCounterReport) {
        this.f10897b.getClass();
        this.a.a(C0635sk.a(serviceModuleCounterReport));
    }
}
