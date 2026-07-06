package io.appmetrica.analytics.billinginterface.internal;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public class ProductInfo {
    public final boolean autoRenewing;
    public final int introductoryPriceCycles;
    public final long introductoryPriceMicros;
    public final Period introductoryPricePeriod;
    public final String priceCurrency;
    public final long priceMicros;
    public final String purchaseOriginalJson;
    public final long purchaseTime;
    public final String purchaseToken;
    public final int quantity;
    public final String signature;
    public final String sku;
    public final Period subscriptionPeriod;
    public final ProductType type;

    public ProductInfo(ProductType productType, String str, int i4, long j2, String str2, long j4, Period period, int i5, Period period2, String str3, String str4, long j5, boolean z4, String str5) {
        this.type = productType;
        this.sku = str;
        this.quantity = i4;
        this.priceMicros = j2;
        this.priceCurrency = str2;
        this.introductoryPriceMicros = j4;
        this.introductoryPricePeriod = period;
        this.introductoryPriceCycles = i5;
        this.subscriptionPeriod = period2;
        this.signature = str3;
        this.purchaseToken = str4;
        this.purchaseTime = j5;
        this.autoRenewing = z4;
        this.purchaseOriginalJson = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ProductInfo productInfo = (ProductInfo) obj;
        if (this.quantity != productInfo.quantity || this.priceMicros != productInfo.priceMicros || this.introductoryPriceMicros != productInfo.introductoryPriceMicros || this.introductoryPriceCycles != productInfo.introductoryPriceCycles || this.purchaseTime != productInfo.purchaseTime || this.autoRenewing != productInfo.autoRenewing || this.type != productInfo.type || !this.sku.equals(productInfo.sku) || !this.priceCurrency.equals(productInfo.priceCurrency)) {
            return false;
        }
        Period period = this.introductoryPricePeriod;
        if (period == null ? productInfo.introductoryPricePeriod != null : !period.equals(productInfo.introductoryPricePeriod)) {
            return false;
        }
        Period period2 = this.subscriptionPeriod;
        if (period2 == null ? productInfo.subscriptionPeriod != null : !period2.equals(productInfo.subscriptionPeriod)) {
            return false;
        }
        if (this.signature.equals(productInfo.signature) && this.purchaseToken.equals(productInfo.purchaseToken)) {
            return this.purchaseOriginalJson.equals(productInfo.purchaseOriginalJson);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((this.sku.hashCode() + (this.type.hashCode() * 31)) * 31) + this.quantity) * 31;
        long j2 = this.priceMicros;
        int hashCode2 = (this.priceCurrency.hashCode() + ((hashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31)) * 31;
        long j4 = this.introductoryPriceMicros;
        int i4 = (hashCode2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        Period period = this.introductoryPricePeriod;
        int hashCode3 = (((i4 + (period != null ? period.hashCode() : 0)) * 31) + this.introductoryPriceCycles) * 31;
        Period period2 = this.subscriptionPeriod;
        int hashCode4 = (this.purchaseToken.hashCode() + ((this.signature.hashCode() + ((hashCode3 + (period2 != null ? period2.hashCode() : 0)) * 31)) * 31)) * 31;
        long j5 = this.purchaseTime;
        return this.purchaseOriginalJson.hashCode() + ((((hashCode4 + ((int) ((j5 >>> 32) ^ j5))) * 31) + (this.autoRenewing ? 1 : 0)) * 31);
    }

    public String toString() {
        return Application.s("\uf530") + this.type + Application.s("\uf531") + this.sku + Application.s("\uf532") + this.quantity + Application.s("\uf533") + this.priceMicros + Application.s("\uf534") + this.priceCurrency + Application.s("\uf535") + this.introductoryPriceMicros + Application.s("\uf536") + this.introductoryPricePeriod + Application.s("\uf537") + this.introductoryPriceCycles + Application.s("\uf538") + this.subscriptionPeriod + Application.s("\uf539") + this.signature + Application.s("\uf53a") + this.purchaseToken + Application.s("\uf53b") + this.purchaseTime + Application.s("\uf53c") + this.autoRenewing + Application.s("\uf53d") + this.purchaseOriginalJson + Application.s("\uf53e");
    }
}
