package io.appmetrica.analytics.billingv8.impl;

import a7.r;
import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class c implements BillingInfoManager {
    public final BillingInfoStorage a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9680b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f9681c;

    public c(BillingInfoStorage billingInfoStorage) {
        this.a = billingInfoStorage;
        this.f9680b = billingInfoStorage.isFirstInappCheckOccurred();
        List<BillingInfo> billingInfo = billingInfoStorage.getBillingInfo();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : billingInfo) {
            linkedHashMap.put(((BillingInfo) obj).productId, obj);
        }
        this.f9681c = linkedHashMap;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager
    public final BillingInfo get(String str) {
        return (BillingInfo) this.f9681c.get(str);
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager
    public final boolean isFirstInappCheckOccurred() {
        return this.f9680b;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager
    public final void markFirstInappCheckOccurred() {
        if (this.f9680b) {
            return;
        }
        this.f9680b = true;
        this.a.saveInfo(r.E0(this.f9681c.values()), this.f9680b);
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager
    public final void update(Map<String, ? extends BillingInfo> map) {
        for (BillingInfo billingInfo : map.values()) {
            this.f9681c.put(billingInfo.productId, billingInfo);
        }
        this.a.saveInfo(r.E0(this.f9681c.values()), this.f9680b);
    }
}
