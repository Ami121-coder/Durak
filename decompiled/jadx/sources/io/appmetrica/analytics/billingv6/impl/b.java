package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor$updateBilling$1;

/* loaded from: classes4.dex */
public final class b implements BillingClientStateListener {
    public final BillingConfig a;

    /* renamed from: b, reason: collision with root package name */
    public final BillingClient f9637b;

    /* renamed from: c, reason: collision with root package name */
    public final UtilsProvider f9638c;

    /* renamed from: d, reason: collision with root package name */
    public final d f9639d;

    /* renamed from: e, reason: collision with root package name */
    public final n f9640e;

    public b(BillingConfig billingConfig, BillingClient billingClient, BillingLibraryMonitor$updateBilling$1 billingLibraryMonitor$updateBilling$1, d dVar, n nVar) {
        this.a = billingConfig;
        this.f9637b = billingClient;
        this.f9638c = billingLibraryMonitor$updateBilling$1;
        this.f9639d = dVar;
        this.f9640e = nVar;
    }

    public final void onBillingServiceDisconnected() {
    }

    public final void onBillingSetupFinished(BillingResult billingResult) {
        this.f9638c.getWorkerExecutor().execute(new a(this, billingResult));
    }
}
