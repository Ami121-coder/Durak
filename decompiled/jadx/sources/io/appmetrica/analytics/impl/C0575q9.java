package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.q9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0575q9 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0525o9 fromModel(C0550p9 c0550p9) {
        C0525o9 c0525o9 = new C0525o9();
        String str = c0550p9.a;
        if (str != null) {
            c0525o9.a = str.getBytes();
        }
        return c0525o9;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0550p9 toModel(C0525o9 c0525o9) {
        return new C0550p9(new String(c0525o9.a));
    }
}
