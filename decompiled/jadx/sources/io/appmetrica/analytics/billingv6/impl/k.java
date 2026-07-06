package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchasesResponseListener;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;

/* loaded from: classes4.dex */
public final class k implements PurchasesResponseListener {
    public final UtilsProvider a;

    /* renamed from: b, reason: collision with root package name */
    public final l7.a f9663b;

    /* renamed from: c, reason: collision with root package name */
    public final List f9664c;

    /* renamed from: d, reason: collision with root package name */
    public final List f9665d;

    /* renamed from: e, reason: collision with root package name */
    public final d f9666e;

    /* renamed from: f, reason: collision with root package name */
    public final n f9667f;

    public k(UtilsProvider utilsProvider, l7.a aVar, List list, List list2, d dVar, n nVar) {
        this.a = utilsProvider;
        this.f9663b = aVar;
        this.f9664c = list;
        this.f9665d = list2;
        this.f9666e = dVar;
        this.f9667f = nVar;
    }

    public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
        this.a.getWorkerExecutor().execute(new j(this, billingResult, list));
    }
}
