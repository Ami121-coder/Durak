package io.appmetrica.analytics.billingv6.impl;

import a7.r;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchaseHistoryRecord;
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
    public final /* synthetic */ BillingResult f9652b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f9653c;

    public g(i iVar, BillingResult billingResult, List list) {
        this.a = iVar;
        this.f9652b = billingResult;
        this.f9653c = list;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        i iVar = this.a;
        BillingResult billingResult = this.f9652b;
        List<PurchaseHistoryRecord> list = this.f9653c;
        iVar.getClass();
        if (billingResult.getResponseCode() != 0 || list == null) {
            iVar.f9660f.onUpdateFinished();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (PurchaseHistoryRecord purchaseHistoryRecord : list) {
                for (String str : purchaseHistoryRecord.getProducts()) {
                    String str2 = iVar.f9658d;
                    BillingInfo billingInfo = new BillingInfo(p.e(str2, Application.s("\uf549")) ? ProductType.INAPP : p.e(str2, Application.s("\uf54a")) ? ProductType.SUBS : ProductType.UNKNOWN, str, purchaseHistoryRecord.getPurchaseToken(), purchaseHistoryRecord.getPurchaseTime(), 0L);
                    linkedHashMap.put(billingInfo.productId, billingInfo);
                }
            }
            Map<String, BillingInfo> billingInfoToUpdate = iVar.f9657c.getUpdatePolicy().getBillingInfoToUpdate(iVar.a, linkedHashMap, iVar.f9657c.getBillingInfoManager());
            if (billingInfoToUpdate.isEmpty()) {
                m.a(linkedHashMap, billingInfoToUpdate, iVar.f9658d, iVar.f9657c.getBillingInfoManager());
                iVar.f9660f.onUpdateFinished();
            } else {
                List E0 = r.E0(billingInfoToUpdate.keySet());
                n nVar = iVar.f9660f;
                h hVar = new h(linkedHashMap, billingInfoToUpdate, iVar);
                String str3 = iVar.f9658d;
                BillingClient billingClient = iVar.f9656b;
                UtilsProvider utilsProvider = iVar.f9657c;
                d dVar = iVar.f9659e;
                f fVar = new f(str3, billingClient, utilsProvider, hVar, list, dVar, nVar);
                dVar.f9643b.add(fVar);
                if (iVar.f9656b.isReady()) {
                    BillingClient billingClient2 = iVar.f9656b;
                    QueryProductDetailsParams.Builder newBuilder = QueryProductDetailsParams.newBuilder();
                    ArrayList arrayList = new ArrayList(r.u(E0, 10));
                    Iterator it = E0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(iVar.f9658d).build());
                    }
                    billingClient2.queryProductDetailsAsync(newBuilder.setProductList(arrayList).build(), fVar);
                } else {
                    iVar.f9659e.a(fVar);
                    nVar.onUpdateFinished();
                }
            }
        }
        i iVar2 = this.a;
        iVar2.f9659e.a(iVar2);
    }
}
