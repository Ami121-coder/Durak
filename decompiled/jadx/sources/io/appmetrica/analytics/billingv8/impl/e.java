package io.appmetrica.analytics.billingv8.impl;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.List;

/* loaded from: classes4.dex */
public final class e extends SafeRunnable {
    public final /* synthetic */ f a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BillingResult f9683b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ QueryProductDetailsResult f9684c;

    public e(f fVar, BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
        this.a = fVar;
        this.f9683b = billingResult;
        this.f9684c = queryProductDetailsResult;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        f fVar = this.a;
        BillingResult billingResult = this.f9683b;
        List productDetailsList = this.f9684c.getProductDetailsList();
        fVar.getClass();
        if (billingResult.getResponseCode() != 0 || productDetailsList.isEmpty()) {
            fVar.f9690g.onUpdateFinished();
        } else {
            UtilsProvider utilsProvider = fVar.f9686c;
            l7.a aVar = fVar.f9687d;
            List list = fVar.f9688e;
            d dVar = fVar.f9689f;
            k kVar = new k(utilsProvider, aVar, list, productDetailsList, dVar, fVar.f9690g);
            dVar.f9682b.add(kVar);
            if (fVar.f9685b.isReady()) {
                fVar.f9685b.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(fVar.a).build(), kVar);
            } else {
                fVar.f9689f.a(kVar);
                fVar.f9690g.onUpdateFinished();
            }
        }
        f fVar2 = this.a;
        fVar2.f9689f.a(fVar2);
    }
}
