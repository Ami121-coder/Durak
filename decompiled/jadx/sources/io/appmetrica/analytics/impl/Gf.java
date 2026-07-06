package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Gf {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10153b;

    /* renamed from: c, reason: collision with root package name */
    public final List f10154c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f10155d;

    /* renamed from: e, reason: collision with root package name */
    public final C0780yf f10156e;

    /* renamed from: f, reason: collision with root package name */
    public final C0780yf f10157f;

    /* renamed from: g, reason: collision with root package name */
    public final List f10158g;

    public Gf(ECommerceProduct eCommerceProduct) {
        this(eCommerceProduct.getSku(), eCommerceProduct.getName(), CollectionUtils.arrayListCopyOfNullableCollection(eCommerceProduct.getCategoriesPath()), CollectionUtils.mapCopyOfNullableMap(eCommerceProduct.getPayload()), eCommerceProduct.getActualPrice() == null ? null : new C0780yf(eCommerceProduct.getActualPrice()), eCommerceProduct.getOriginalPrice() == null ? null : new C0780yf(eCommerceProduct.getOriginalPrice()), CollectionUtils.arrayListCopyOfNullableCollection(eCommerceProduct.getPromocodes()));
    }

    public Gf(String str, String str2, List list, Map map, C0780yf c0780yf, C0780yf c0780yf2, List list2) {
        this.a = str;
        this.f10153b = str2;
        this.f10154c = list;
        this.f10155d = map;
        this.f10156e = c0780yf;
        this.f10157f = c0780yf2;
        this.f10158g = list2;
    }

    public final String toString() {
        return Application.s("\uf763") + this.a + Application.s("\uf764") + this.f10153b + Application.s("\uf765") + this.f10154c + Application.s("\uf766") + this.f10155d + Application.s("\uf767") + this.f10156e + Application.s("\uf768") + this.f10157f + Application.s("\uf769") + this.f10158g + '}';
    }
}
