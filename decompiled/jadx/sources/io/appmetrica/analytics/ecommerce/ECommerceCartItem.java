package io.appmetrica.analytics.ecommerce;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.impl.ko;
import java.math.BigDecimal;

/* loaded from: classes4.dex */
public class ECommerceCartItem {
    private final ECommerceProduct a;

    /* renamed from: b, reason: collision with root package name */
    private final BigDecimal f9803b;

    /* renamed from: c, reason: collision with root package name */
    private final ECommercePrice f9804c;

    /* renamed from: d, reason: collision with root package name */
    private ECommerceReferrer f9805d;

    public ECommerceCartItem(ECommerceProduct eCommerceProduct, ECommercePrice eCommercePrice, double d3) {
        this(eCommerceProduct, eCommercePrice, new BigDecimal(ko.a(d3)));
    }

    public ECommerceCartItem(ECommerceProduct eCommerceProduct, ECommercePrice eCommercePrice, long j2) {
        this(eCommerceProduct, eCommercePrice, ko.a(j2));
    }

    public ECommerceCartItem(ECommerceProduct eCommerceProduct, ECommercePrice eCommercePrice, BigDecimal bigDecimal) {
        this.a = eCommerceProduct;
        this.f9803b = bigDecimal;
        this.f9804c = eCommercePrice;
    }

    public ECommerceProduct getProduct() {
        return this.a;
    }

    public BigDecimal getQuantity() {
        return this.f9803b;
    }

    public ECommerceReferrer getReferrer() {
        return this.f9805d;
    }

    public ECommercePrice getRevenue() {
        return this.f9804c;
    }

    public ECommerceCartItem setReferrer(ECommerceReferrer eCommerceReferrer) {
        this.f9805d = eCommerceReferrer;
        return this;
    }

    public String toString() {
        return Application.s("\uf61f") + this.a + Application.s("\uf620") + this.f9803b + Application.s("\uf621") + this.f9804c + Application.s("\uf622") + this.f9805d + '}';
    }
}
