package io.appmetrica.analytics.billingv8.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.billingv8.internal.BillingLibraryMonitor$updateBilling$1;

/* loaded from: classes4.dex */
public final class b implements BillingClientStateListener {
    public final BillingConfig a;

    /* renamed from: b, reason: collision with root package name */
    public final BillingClient f9676b;

    /* renamed from: c, reason: collision with root package name */
    public final UtilsProvider f9677c;

    /* renamed from: d, reason: collision with root package name */
    public final d f9678d;

    /* renamed from: e, reason: collision with root package name */
    public final n f9679e;

    public b(BillingConfig billingConfig, BillingClient billingClient, BillingLibraryMonitor$updateBilling$1 billingLibraryMonitor$updateBilling$1, d dVar, n nVar) {
        this.a = billingConfig;
        this.f9676b = billingClient;
        this.f9677c = billingLibraryMonitor$updateBilling$1;
        this.f9678d = dVar;
        this.f9679e = nVar;
    }

    public final void onBillingServiceDisconnected() {
    }

    public final void onBillingSetupFinished(BillingResult billingResult) {
        this.f9677c.getWorkerExecutor().execute(new a(this, billingResult));
    }
}
