package io.appmetrica.analytics.ecommerce;

import com.google.android.play.core.common.Application;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class ECommerceScreen {
    private String a;

    /* renamed from: b, reason: collision with root package name */
    private List f9817b;

    /* renamed from: c, reason: collision with root package name */
    private String f9818c;

    /* renamed from: d, reason: collision with root package name */
    private Map f9819d;

    public List<String> getCategoriesPath() {
        return this.f9817b;
    }

    public String getName() {
        return this.a;
    }

    public Map<String, String> getPayload() {
        return this.f9819d;
    }

    public String getSearchQuery() {
        return this.f9818c;
    }

    public ECommerceScreen setCategoriesPath(List<String> list) {
        this.f9817b = list;
        return this;
    }

    public ECommerceScreen setName(String str) {
        this.a = str;
        return this;
    }

    public ECommerceScreen setPayload(Map<String, String> map) {
        this.f9819d = map;
        return this;
    }

    public ECommerceScreen setSearchQuery(String str) {
        this.f9818c = str;
        return this;
    }

    public String toString() {
        return Application.s("\uf633") + this.a + Application.s("\uf634") + this.f9817b + Application.s("\uf635") + this.f9818c + Application.s("\uf636") + this.f9819d + '}';
    }
}
