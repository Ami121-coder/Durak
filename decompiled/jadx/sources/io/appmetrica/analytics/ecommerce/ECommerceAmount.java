package io.appmetrica.analytics.ecommerce;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.impl.ko;
import java.math.BigDecimal;

/* loaded from: classes4.dex */
public class ECommerceAmount {
    private final BigDecimal a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9802b;

    public ECommerceAmount(double d3, String str) {
        this(new BigDecimal(ko.a(d3)), str);
    }

    public ECommerceAmount(long j2, String str) {
        this(ko.a(j2), str);
    }

    public ECommerceAmount(BigDecimal bigDecimal, String str) {
        this.a = bigDecimal;
        this.f9802b = str;
    }

    public BigDecimal getAmount() {
        return this.a;
    }

    public String getUnit() {
        return this.f9802b;
    }

    public String toString() {
        return Application.s("\uf61c") + this.a + Application.s("\uf61d") + this.f9802b + Application.s("\uf61e");
    }
}
