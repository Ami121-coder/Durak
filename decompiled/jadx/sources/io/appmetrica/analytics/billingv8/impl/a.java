package io.appmetrica.analytics.billingv8.impl;

import a7.r;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* loaded from: classes4.dex */
public final class a extends SafeRunnable {
    public final /* synthetic */ b a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BillingResult f9675b;

    public a(b bVar, BillingResult billingResult) {
        this.a = bVar;
        this.f9675b = billingResult;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        b bVar = this.a;
        BillingResult billingResult = this.f9675b;
        bVar.getClass();
        if (billingResult.getResponseCode() != 0) {
            bVar.f9679e.onUpdateFinished();
            return;
        }
        if (!bVar.f9676b.isReady()) {
            bVar.f9679e.onUpdateFinished();
            return;
        }
        for (String str : r.m(new String[]{Application.s("\uf551"), Application.s("\uf552")})) {
            BillingConfig billingConfig = bVar.a;
            BillingClient billingClient = bVar.f9676b;
            UtilsProvider utilsProvider = bVar.f9677c;
            d dVar = bVar.f9678d;
            i iVar = new i(billingConfig, billingClient, utilsProvider, str, dVar, bVar.f9679e);
            dVar.f9682b.add(iVar);
            bVar.f9676b.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(str).build(), iVar);
        }
    }
}
