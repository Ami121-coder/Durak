package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchaseHistoryResponseListener;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;

/* loaded from: classes4.dex */
public final class i implements PurchaseHistoryResponseListener {
    public final BillingConfig a;

    /* renamed from: b, reason: collision with root package name */
    public final BillingClient f9656b;

    /* renamed from: c, reason: collision with root package name */
    public final UtilsProvider f9657c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9658d;

    /* renamed from: e, reason: collision with root package name */
    public final d f9659e;

    /* renamed from: f, reason: collision with root package name */
    public final n f9660f;

    public i(BillingConfig billingConfig, BillingClient billingClient, UtilsProvider utilsProvider, String str, d dVar, n nVar) {
        this.a = billingConfig;
        this.f9656b = billingClient;
        this.f9657c = utilsProvider;
        this.f9658d = str;
        this.f9659e = dVar;
        this.f9660f = nVar;
    }

    public final void onPurchaseHistoryResponse(BillingResult billingResult, List list) {
        this.f9657c.getWorkerExecutor().execute(new g(this, billingResult, list));
    }
}
