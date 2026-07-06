package io.appmetrica.analytics.billingv8.impl;

import a7.r;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class g extends SafeRunnable {
    public final /* synthetic */ i a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BillingResult f9691b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f9692c;

    public g(i iVar, BillingResult billingResult, List list) {
        this.a = iVar;
        this.f9691b = billingResult;
        this.f9692c = list;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        i iVar = this.a;
        BillingResult billingResult = this.f9691b;
        List<Purchase> list = this.f9692c;
        iVar.getClass();
        if (billingResult.getResponseCode() != 0) {
            iVar.f9699f.onUpdateFinished();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Purchase purchase : list) {
                for (String str : purchase.getProducts()) {
                    String str2 = iVar.f9697d;
                    BillingInfo billingInfo = new BillingInfo(p.e(str2, Application.s("\uf553")) ? ProductType.INAPP : p.e(str2, Application.s("\uf554")) ? ProductType.SUBS : ProductType.UNKNOWN, str, purchase.getPurchaseToken(), purchase.getPurchaseTime(), 0L);
                    linkedHashMap.put(billingInfo.productId, billingInfo);
                }
            }
            Map<String, BillingInfo> billingInfoToUpdate = iVar.f9696c.getUpdatePolicy().getBillingInfoToUpdate(iVar.a, linkedHashMap, iVar.f9696c.getBillingInfoManager());
            if (billingInfoToUpdate.isEmpty()) {
                m.a(linkedHashMap, billingInfoToUpdate, iVar.f9697d, iVar.f9696c.getBillingInfoManager());
                iVar.f9699f.onUpdateFinished();
            } else {
                List E0 = r.E0(billingInfoToUpdate.keySet());
                n nVar = iVar.f9699f;
                h hVar = new h(linkedHashMap, billingInfoToUpdate, iVar);
                String str3 = iVar.f9697d;
                BillingClient billingClient = iVar.f9695b;
                UtilsProvider utilsProvider = iVar.f9696c;
                d dVar = iVar.f9698e;
                f fVar = new f(str3, billingClient, utilsProvider, hVar, list, dVar, nVar);
                dVar.f9682b.add(fVar);
                if (iVar.f9695b.isReady()) {
                    BillingClient billingClient2 = iVar.f9695b;
                    QueryProductDetailsParams.Builder newBuilder = QueryProductDetailsParams.newBuilder();
                    ArrayList arrayList = new ArrayList(r.u(E0, 10));
                    Iterator it = E0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(iVar.f9697d).build());
                    }
                    billingClient2.queryProductDetailsAsync(newBuilder.setProductList(arrayList).build(), fVar);
                } else {
                    iVar.f9698e.a(fVar);
                    nVar.onUpdateFinished();
                }
            }
        }
        i iVar2 = this.a;
        iVar2.f9698e.a(iVar2);
    }
}
