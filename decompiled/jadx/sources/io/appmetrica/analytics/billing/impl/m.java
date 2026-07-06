package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentLifecycleListener;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationState;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;

/* loaded from: classes4.dex */
public final class m implements ServiceModuleReporterComponentLifecycleListener {
    public final ServiceContext a;

    /* renamed from: b, reason: collision with root package name */
    public B f9581b;

    /* renamed from: c, reason: collision with root package name */
    public BillingMonitor f9582c;

    public m(ServiceContext serviceContext, B b2) {
        this.a = serviceContext;
        this.f9581b = b2;
    }

    public static final void a(m mVar, ApplicationState applicationState) {
        mVar.getClass();
        if (applicationState == ApplicationState.VISIBLE) {
            try {
                BillingMonitor billingMonitor = mVar.f9582c;
                if (billingMonitor != null) {
                    billingMonitor.onSessionResumed();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final void a(B b2) {
        BillingConfig billingConfig;
        BillingMonitor billingMonitor = this.f9582c;
        if (billingMonitor != null) {
            if (b2 != null) {
                A a = b2.f9566b;
                billingConfig = new BillingConfig(a.a, a.f9565b);
            } else {
                billingConfig = null;
            }
            billingMonitor.onBillingConfigChanged(billingConfig);
        }
        this.f9581b = b2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentLifecycleListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMainReporterCreated(io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext r19) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.billing.impl.m.onMainReporterCreated(io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext):void");
    }
}
