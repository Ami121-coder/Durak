package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes4.dex */
public final class Hk implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Jk fromModel(Map<String, byte[]> map) {
        Jk jk = new Jk();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            Kk kk = new Kk();
            kk.a = entry.getKey().getBytes(t7.a.b);
            kk.f10296b = entry.getValue();
            arrayList.add(kk);
        }
        Object[] array = arrayList.toArray(new Kk[0]);
        if (array == null) {
            throw new NullPointerException(Application.s("\uf7a8"));
        }
        jk.a = (Kk[]) array;
        return jk;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, byte[]> toModel(Jk jk) {
        Kk[] kkArr = jk.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(r7.i.d(kotlin.collections.c.f(kkArr.length), 16));
        for (Kk kk : kkArr) {
            Pair a = z6.g.a(new String(kk.a, t7.a.b), kk.f10296b);
            linkedHashMap.put(a.c(), a.d());
        }
        return linkedHashMap;
    }
}
