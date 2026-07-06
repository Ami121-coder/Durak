package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetailsResponseListener;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;

/* loaded from: classes4.dex */
public final class f implements ProductDetailsResponseListener {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final BillingClient f9646b;

    /* renamed from: c, reason: collision with root package name */
    public final UtilsProvider f9647c;

    /* renamed from: d, reason: collision with root package name */
    public final l7.a f9648d;

    /* renamed from: e, reason: collision with root package name */
    public final List f9649e;

    /* renamed from: f, reason: collision with root package name */
    public final d f9650f;

    /* renamed from: g, reason: collision with root package name */
    public final n f9651g;

    public f(String str, BillingClient billingClient, UtilsProvider utilsProvider, h hVar, List list, d dVar, n nVar) {
        this.a = str;
        this.f9646b = billingClient;
        this.f9647c = utilsProvider;
        this.f9648d = hVar;
        this.f9649e = list;
        this.f9650f = dVar;
        this.f9651g = nVar;
    }

    public final void onProductDetailsResponse(BillingResult billingResult, List list) {
        this.f9647c.getWorkerExecutor().execute(new e(this, billingResult, list));
    }
}
