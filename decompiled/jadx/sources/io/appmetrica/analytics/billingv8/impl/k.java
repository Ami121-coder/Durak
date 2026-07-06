package io.appmetrica.analytics.billingv8.impl;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchasesResponseListener;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;

/* loaded from: classes4.dex */
public final class k implements PurchasesResponseListener {
    public final UtilsProvider a;

    /* renamed from: b, reason: collision with root package name */
    public final l7.a f9702b;

    /* renamed from: c, reason: collision with root package name */
    public final List f9703c;

    /* renamed from: d, reason: collision with root package name */
    public final List f9704d;

    /* renamed from: e, reason: collision with root package name */
    public final d f9705e;

    /* renamed from: f, reason: collision with root package name */
    public final n f9706f;

    public k(UtilsProvider utilsProvider, l7.a aVar, List list, List list2, d dVar, n nVar) {
        this.a = utilsProvider;
        this.f9702b = aVar;
        this.f9703c = list;
        this.f9704d = list2;
        this.f9705e = dVar;
        this.f9706f = nVar;
    }

    public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
        this.a.getWorkerExecutor().execute(new j(this, billingResult, list));
    }
}
