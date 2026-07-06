package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes4.dex */
public final class K8 implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, byte[]> toModel(byte[] bArr) {
        L8[] l8Arr = ((M8) MessageNano.mergeFrom(new M8(), bArr)).a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(r7.i.d(kotlin.collections.c.f(l8Arr.length), 16));
        for (L8 l8 : l8Arr) {
            Pair a = z6.g.a(l8.a, l8.f10311b);
            linkedHashMap.put(a.c(), a.d());
        }
        return linkedHashMap;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final byte[] fromModel(Map<String, byte[]> map) {
        M8 m8 = new M8();
        L8[] l8Arr = new L8[map.size()];
        int i4 = 0;
        for (Object obj : map.entrySet()) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a7.r.t();
            }
            Map.Entry entry = (Map.Entry) obj;
            L8 l8 = new L8();
            l8.a = (String) entry.getKey();
            l8.f10311b = (byte[]) entry.getValue();
            l8Arr[i4] = l8;
            i4 = i5;
        }
        m8.a = l8Arr;
        return MessageNano.toByteArray(m8);
    }
}
