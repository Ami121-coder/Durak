package io.appmetrica.analytics.ecommerce;

import com.google.android.play.core.common.Application;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class ECommerceProduct {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private String f9809b;

    /* renamed from: c, reason: collision with root package name */
    private List f9810c;

    /* renamed from: d, reason: collision with root package name */
    private Map f9811d;

    /* renamed from: e, reason: collision with root package name */
    private ECommercePrice f9812e;

    /* renamed from: f, reason: collision with root package name */
    private ECommercePrice f9813f;

    /* renamed from: g, reason: collision with root package name */
    private List f9814g;

    public ECommerceProduct(String str) {
        this.a = str;
    }

    public ECommercePrice getActualPrice() {
        return this.f9812e;
    }

    public List<String> getCategoriesPath() {
        return this.f9810c;
    }

    public String getName() {
        return this.f9809b;
    }

    public ECommercePrice getOriginalPrice() {
        return this.f9813f;
    }

    public Map<String, String> getPayload() {
        return this.f9811d;
    }

    public List<String> getPromocodes() {
        return this.f9814g;
    }

    public String getSku() {
        return this.a;
    }

    public ECommerceProduct setActualPrice(ECommercePrice eCommercePrice) {
        this.f9812e = eCommercePrice;
        return this;
    }

    public ECommerceProduct setCategoriesPath(List<String> list) {
        this.f9810c = list;
        return this;
    }

    public ECommerceProduct setName(String str) {
        this.f9809b = str;
        return this;
    }

    public ECommerceProduct setOriginalPrice(ECommercePrice eCommercePrice) {
        this.f9813f = eCommercePrice;
        return this;
    }

    public ECommerceProduct setPayload(Map<String, String> map) {
        this.f9811d = map;
        return this;
    }

    public ECommerceProduct setPromocodes(List<String> list) {
        this.f9814g = list;
        return this;
    }

    public String toString() {
        return Application.s("\uf629") + this.a + Application.s("\uf62a") + this.f9809b + Application.s("\uf62b") + this.f9810c + Application.s("\uf62c") + this.f9811d + Application.s("\uf62d") + this.f9812e + Application.s("\uf62e") + this.f9813f + Application.s("\uf62f") + this.f9814g + '}';
    }
}
