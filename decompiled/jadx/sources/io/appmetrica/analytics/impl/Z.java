package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ecommerce.ECommerceAmount;
import java.math.BigDecimal;

/* loaded from: classes4.dex */
public final class Z {
    public final BigDecimal a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10880b;

    public Z(ECommerceAmount eCommerceAmount) {
        this(eCommerceAmount.getAmount(), eCommerceAmount.getUnit());
    }

    public Z(BigDecimal bigDecimal, String str) {
        this.a = bigDecimal;
        this.f10880b = str;
    }

    public final String toString() {
        return Application.s("韛") + this.a + Application.s("響") + this.f10880b + Application.s("頋");
    }
}
