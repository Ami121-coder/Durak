package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: io.appmetrica.analytics.impl.x6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0746x6 implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, List<String>> toModel(C0538om[] c0538omArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(r7.i.d(kotlin.collections.c.f(c0538omArr.length), 16));
        for (C0538om c0538om : c0538omArr) {
            Pair a = z6.g.a(c0538om.a, a7.j.l0(c0538om.f11795b));
            linkedHashMap.put(a.c(), a.d());
        }
        return linkedHashMap;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0538om[] fromModel(Map<String, ? extends List<String>> map) {
        C0538om[] c0538omArr = new C0538om[map.size()];
        int i4 = 0;
        for (Object obj : map.entrySet()) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a7.r.t();
            }
            Map.Entry entry = (Map.Entry) obj;
            C0538om c0538om = new C0538om();
            c0538om.a = (String) entry.getKey();
            Object[] array = ((Collection) entry.getValue()).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException(Application.s("﷏"));
            }
            c0538om.f11795b = (String[]) array;
            c0538omArr[i4] = c0538om;
            i4 = i5;
        }
        return c0538omArr;
    }
}
