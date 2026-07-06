package io.appmetrica.analytics.billingv6.impl;

import a7.r;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.QueryPurchaseHistoryParams;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* loaded from: classes4.dex */
public final class a extends SafeRunnable {
    public final /* synthetic */ b a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BillingResult f9636b;

    public a(b bVar, BillingResult billingResult) {
        this.a = bVar;
        this.f9636b = billingResult;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        b bVar = this.a;
        BillingResult billingResult = this.f9636b;
        bVar.getClass();
        if (billingResult.getResponseCode() != 0) {
            bVar.f9640e.onUpdateFinished();
            return;
        }
        for (String str : r.m(new String[]{Application.s("\uf547"), Application.s("\uf548")})) {
            BillingConfig billingConfig = bVar.a;
            BillingClient billingClient = bVar.f9637b;
            UtilsProvider utilsProvider = bVar.f9638c;
            d dVar = bVar.f9639d;
            i iVar = new i(billingConfig, billingClient, utilsProvider, str, dVar, bVar.f9640e);
            dVar.f9643b.add(iVar);
            if (bVar.f9637b.isReady()) {
                bVar.f9637b.queryPurchaseHistoryAsync(QueryPurchaseHistoryParams.newBuilder().setProductType(str).build(), iVar);
            } else {
                bVar.f9639d.a(iVar);
                bVar.f9640e.onUpdateFinished();
            }
        }
    }
}
