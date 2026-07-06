package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import java.math.BigDecimal;

/* renamed from: io.appmetrica.analytics.impl.l3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0444l3 {
    public final Gf a;

    /* renamed from: b, reason: collision with root package name */
    public final BigDecimal f11591b;

    /* renamed from: c, reason: collision with root package name */
    public final C0780yf f11592c;

    /* renamed from: d, reason: collision with root package name */
    public final C0731wg f11593d;

    public C0444l3(ECommerceCartItem eCommerceCartItem) {
        this(new Gf(eCommerceCartItem.getProduct()), eCommerceCartItem.getQuantity(), new C0780yf(eCommerceCartItem.getRevenue()), eCommerceCartItem.getReferrer() == null ? null : new C0731wg(eCommerceCartItem.getReferrer()));
    }

    public C0444l3(Gf gf, BigDecimal bigDecimal, C0780yf c0780yf, C0731wg c0731wg) {
        this.a = gf;
        this.f11591b = bigDecimal;
        this.f11592c = c0780yf;
        this.f11593d = c0731wg;
    }

    public final String toString() {
        return Application.s("ﱏ") + this.a + Application.s("ﱐ") + this.f11591b + Application.s("ﱑ") + this.f11592c + Application.s("ﱒ") + this.f11593d + '}';
    }
}
