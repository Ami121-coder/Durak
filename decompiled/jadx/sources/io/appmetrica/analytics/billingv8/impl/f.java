package io.appmetrica.analytics.billingv8.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.QueryProductDetailsResult;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;

/* loaded from: classes4.dex */
public final class f implements ProductDetailsResponseListener {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final BillingClient f9685b;

    /* renamed from: c, reason: collision with root package name */
    public final UtilsProvider f9686c;

    /* renamed from: d, reason: collision with root package name */
    public final l7.a f9687d;

    /* renamed from: e, reason: collision with root package name */
    public final List f9688e;

    /* renamed from: f, reason: collision with root package name */
    public final d f9689f;

    /* renamed from: g, reason: collision with root package name */
    public final n f9690g;

    public f(String str, BillingClient billingClient, UtilsProvider utilsProvider, h hVar, List list, d dVar, n nVar) {
        this.a = str;
        this.f9685b = billingClient;
        this.f9686c = utilsProvider;
        this.f9687d = hVar;
        this.f9688e = list;
        this.f9689f = dVar;
        this.f9690g = nVar;
    }

    public final void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
        this.f9686c.getWorkerExecutor().execute(new e(this, billingResult, queryProductDetailsResult));
    }
}
