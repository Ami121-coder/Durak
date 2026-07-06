package io.appmetrica.analytics.ecommerce;

import com.google.android.play.core.common.Application;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class ECommerceOrder {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final List f9806b;

    /* renamed from: c, reason: collision with root package name */
    private Map f9807c;

    public ECommerceOrder(String str, List<ECommerceCartItem> list) {
        this.a = str;
        this.f9806b = list;
    }

    public List<ECommerceCartItem> getCartItems() {
        return this.f9806b;
    }

    public String getIdentifier() {
        return this.a;
    }

    public Map<String, String> getPayload() {
        return this.f9807c;
    }

    public ECommerceOrder setPayload(Map<String, String> map) {
        this.f9807c = map;
        return this;
    }

    public String toString() {
        return Application.s("\uf624") + this.a + Application.s("\uf625") + this.f9806b + Application.s("\uf626") + this.f9807c + '}';
    }
}
