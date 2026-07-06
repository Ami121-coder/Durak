package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.bj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0204bj {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final List f10982b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10983c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f10984d;

    public C0204bj(ECommerceScreen eCommerceScreen) {
        this(eCommerceScreen.getName(), eCommerceScreen.getSearchQuery(), CollectionUtils.arrayListCopyOfNullableCollection(eCommerceScreen.getCategoriesPath()), CollectionUtils.mapCopyOfNullableMap(eCommerceScreen.getPayload()));
    }

    public C0204bj(String str, String str2, List list, Map map) {
        this.a = str;
        this.f10982b = list;
        this.f10983c = str2;
        this.f10984d = map;
    }

    public final String toString() {
        return Application.s("\ufaf3") + this.a + Application.s("\ufaf4") + this.f10982b + Application.s("\ufaf5") + this.f10983c + Application.s("\ufaf6") + this.f10984d + '}';
    }
}
