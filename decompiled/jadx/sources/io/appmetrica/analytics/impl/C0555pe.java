package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import io.appmetrica.analytics.ecommerce.ECommerceOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: io.appmetrica.analytics.impl.pe, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0555pe {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11832b;

    /* renamed from: c, reason: collision with root package name */
    public final List f11833c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f11834d;

    public C0555pe(ECommerceOrder eCommerceOrder) {
        this(UUID.randomUUID().toString(), eCommerceOrder.getIdentifier(), a(eCommerceOrder.getCartItems()), CollectionUtils.mapCopyOfNullableMap(eCommerceOrder.getPayload()));
    }

    public C0555pe(String str, String str2, ArrayList arrayList, Map map) {
        this.a = str;
        this.f11832b = str2;
        this.f11833c = arrayList;
        this.f11834d = map;
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0444l3((ECommerceCartItem) it.next()));
        }
        return arrayList;
    }

    public final String toString() {
        return Application.s("ﳏ") + this.a + Application.s("ﳐ") + this.f11832b + Application.s("ﳑ") + this.f11833c + Application.s("ﳒ") + this.f11834d + '}';
    }
}
