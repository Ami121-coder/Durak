package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;

/* renamed from: io.appmetrica.analytics.impl.pd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0554pd implements Converter {
    public final C0735wk a = C0526oa.k().p();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, Object> toModel(C0612rm[] c0612rmArr) {
        Map<String, Yc> c2 = this.a.c();
        ArrayList arrayList = new ArrayList();
        for (C0612rm c0612rm : c0612rmArr) {
            Yc yc = c2.get(c0612rm.a);
            Pair a = yc != null ? z6.g.a(c0612rm.a, yc.f10853c.toModel(c0612rm.f11914b)) : null;
            if (a != null) {
                arrayList.add(a);
            }
        }
        return kotlin.collections.c.v(arrayList);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0612rm[] fromModel(Map<String, ? extends Object> map) {
        C0612rm c0612rm;
        Map<String, Yc> c2 = this.a.c();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Yc yc = c2.get(key);
            if (yc == null || value == null) {
                c0612rm = null;
            } else {
                c0612rm = new C0612rm();
                c0612rm.a = key;
                c0612rm.f11914b = (byte[]) yc.f10853c.fromModel(value);
            }
            if (c0612rm != null) {
                arrayList.add(c0612rm);
            }
        }
        Object[] array = arrayList.toArray(new C0612rm[0]);
        if (array != null) {
            return (C0612rm[]) array;
        }
        throw new NullPointerException(Application.s("ﳎ"));
    }
}
