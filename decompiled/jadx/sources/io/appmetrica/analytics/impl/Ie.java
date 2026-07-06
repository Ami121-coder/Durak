package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.nio.charset.Charset;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Ie implements Converter {
    public final Map<String, String> a(U5[] u5Arr) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final U5[] fromModel(Map<String, String> map) {
        int size = map.size();
        U5[] u5Arr = new U5[size];
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            u5Arr[i5] = new U5();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            U5 u5 = u5Arr[i4];
            String key = entry.getKey();
            Charset charset = t7.a.b;
            u5.a = key.getBytes(charset);
            u5Arr[i4].f10637b = entry.getValue().getBytes(charset);
            i4++;
        }
        return u5Arr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
