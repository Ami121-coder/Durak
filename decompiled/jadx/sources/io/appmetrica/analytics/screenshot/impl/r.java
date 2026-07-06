package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* loaded from: classes4.dex */
public final class r implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final O fromModel(C0829p c0829p) {
        O o2 = new O();
        o2.a = c0829p.a;
        Object[] array = c0829p.f12484b.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException(Application.s("ﾹ"));
        }
        o2.f12445c = (String[]) array;
        o2.f12444b = c0829p.f12485c;
        return o2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0829p toModel(O o2) {
        return new C0829p(o2.a, a7.j.l0(o2.f12445c), o2.f12444b);
    }
}
