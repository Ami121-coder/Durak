package io.appmetrica.analytics.ecommerce;

import com.google.android.play.core.common.Application;
import java.util.List;

/* loaded from: classes4.dex */
public class ECommercePrice {
    private final ECommerceAmount a;

    /* renamed from: b, reason: collision with root package name */
    private List f9808b;

    public ECommercePrice(ECommerceAmount eCommerceAmount) {
        this.a = eCommerceAmount;
    }

    public ECommerceAmount getFiat() {
        return this.a;
    }

    public List<ECommerceAmount> getInternalComponents() {
        return this.f9808b;
    }

    public ECommercePrice setInternalComponents(List<ECommerceAmount> list) {
        this.f9808b = list;
        return this;
    }

    public String toString() {
        return Application.s("\uf627") + this.a + Application.s("\uf628") + this.f9808b + '}';
    }
}
