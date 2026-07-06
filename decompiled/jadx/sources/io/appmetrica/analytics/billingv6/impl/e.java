package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.QueryPurchasesParams;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.List;

/* loaded from: classes4.dex */
public final class e extends SafeRunnable {
    public final /* synthetic */ f a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BillingResult f9644b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f9645c;

    public e(f fVar, BillingResult billingResult, List list) {
        this.a = fVar;
        this.f9644b = billingResult;
        this.f9645c = list;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        f fVar = this.a;
        BillingResult billingResult = this.f9644b;
        List list = this.f9645c;
        fVar.getClass();
        if (billingResult.getResponseCode() != 0 || list.isEmpty()) {
            fVar.f9651g.onUpdateFinished();
        } else {
            UtilsProvider utilsProvider = fVar.f9647c;
            l7.a aVar = fVar.f9648d;
            List list2 = fVar.f9649e;
            d dVar = fVar.f9650f;
            k kVar = new k(utilsProvider, aVar, list2, list, dVar, fVar.f9651g);
            dVar.f9643b.add(kVar);
            if (fVar.f9646b.isReady()) {
                fVar.f9646b.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(fVar.a).build(), kVar);
            } else {
                fVar.f9650f.a(kVar);
                fVar.f9651g.onUpdateFinished();
            }
        }
        f fVar2 = this.a;
        fVar2.f9650f.a(fVar2);
    }
}
