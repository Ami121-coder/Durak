package io.appmetrica.analytics.billinginterface.internal;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public class BillingInfo {
    public final String productId;
    public final long purchaseTime;
    public final String purchaseToken;
    public long sendTime;
    public final ProductType type;

    public BillingInfo(ProductType productType, String str, String str2, long j2, long j4) {
        this.type = productType;
        this.productId = str;
        this.purchaseToken = str2;
        this.purchaseTime = j2;
        this.sendTime = j4;
    }

    public String toString() {
        return Application.s("\uf51e") + this.type + Application.s("\uf51f") + this.productId + Application.s("\uf520") + this.purchaseToken + Application.s("\uf521") + this.purchaseTime + Application.s("\uf522") + this.sendTime + Application.s("\uf523");
    }
}
