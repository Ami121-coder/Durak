package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Ac {
    public static final B9 a(Ac ac, K9 k9, Map map) {
        int i4;
        Object value;
        ac.getClass();
        B9 b9 = new B9();
        switch (k9) {
            case EF0:
                i4 = 0;
                break;
            case a:
                i4 = 1;
                break;
            case f10278b:
                i4 = 2;
                break;
            case f10279c:
                i4 = 3;
                break;
            case f10280d:
                i4 = 4;
                break;
            case f10281e:
                i4 = 5;
                break;
            case f10282f:
                i4 = 6;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        b9.a = i4;
        Bc.f9996b.getClass();
        Set<Map.Entry> entrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(r7.i.d(kotlin.collections.c.f(a7.r.u(entrySet, 10)), 16));
        for (Map.Entry entry : entrySet) {
            Object key = entry.getKey();
            if (entry.getValue() instanceof Number) {
                Object value2 = entry.getValue();
                if (value2 == null) {
                    throw new NullPointerException(Application.s("\uf6c0"));
                }
                double doubleValue = ((Number) value2).doubleValue();
                if (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) {
                    value = null;
                    Pair a = z6.g.a(key, value);
                    linkedHashMap.put(a.c(), a.d());
                }
            }
            value = entry.getValue();
            Pair a3 = z6.g.a(key, value);
            linkedHashMap.put(a3.c(), a3.d());
        }
        String jSONObject = new JSONObject(linkedHashMap).toString();
        if (jSONObject != null) {
            b9.f9990b = jSONObject.getBytes(t7.a.b);
        }
        return b9;
    }
}
