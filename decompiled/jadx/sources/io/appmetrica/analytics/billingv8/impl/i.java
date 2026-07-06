package io.appmetrica.analytics.billingv8.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchasesResponseListener;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;

/* loaded from: classes4.dex */
public final class i implements PurchasesResponseListener {
    public final BillingConfig a;

    /* renamed from: b, reason: collision with root package name */
    public final BillingClient f9695b;

    /* renamed from: c, reason: collision with root package name */
    public final UtilsProvider f9696c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9697d;

    /* renamed from: e, reason: collision with root package name */
    public final d f9698e;

    /* renamed from: f, reason: collision with root package name */
    public final n f9699f;

    public i(BillingConfig billingConfig, BillingClient billingClient, UtilsProvider utilsProvider, String str, d dVar, n nVar) {
        this.a = billingConfig;
        this.f9695b = billingClient;
        this.f9696c = utilsProvider;
        this.f9697d = str;
        this.f9698e = dVar;
        this.f9699f = nVar;
    }

    public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
        this.f9696c.getWorkerExecutor().execute(new g(this, billingResult, list));
    }
}
