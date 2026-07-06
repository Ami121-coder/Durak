package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* loaded from: classes4.dex */
public final class Bl implements ProtobufConverter {
    public final Cl a(C0165a6 c0165a6) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0165a6 fromModel(Cl cl) {
        C0165a6 c0165a6 = new C0165a6();
        c0165a6.a = (String) WrapUtils.getOrDefault(cl.a, c0165a6.a);
        c0165a6.f10904b = (String) WrapUtils.getOrDefault(cl.f10059b, c0165a6.f10904b);
        c0165a6.f10905c = ((Integer) WrapUtils.getOrDefault(cl.f10060c, Integer.valueOf(c0165a6.f10905c))).intValue();
        c0165a6.f10908f = ((Integer) WrapUtils.getOrDefault(cl.f10061d, Integer.valueOf(c0165a6.f10908f))).intValue();
        c0165a6.f10906d = (String) WrapUtils.getOrDefault(cl.f10062e, c0165a6.f10906d);
        c0165a6.f10907e = ((Boolean) WrapUtils.getOrDefault(cl.f10063f, Boolean.valueOf(c0165a6.f10907e))).booleanValue();
        return c0165a6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
