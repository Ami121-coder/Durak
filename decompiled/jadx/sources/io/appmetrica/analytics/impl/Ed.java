package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes4.dex */
public final class Ed implements ProtobufConverter {
    public static final Dd a = new Dd();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f10095b = kotlin.collections.c.m(new Pair[]{z6.g.a(NativeCrashSource.UNKNOWN, 0), z6.g.a(NativeCrashSource.CRASHPAD, 3)});

    public final Kd a(W5 w5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final W5 fromModel(Kd kd) {
        W5 w5 = new W5();
        w5.f10759f = 1;
        V5 v5 = new V5();
        v5.a = kd.a;
        Z5 z5 = new Z5();
        Integer num = (Integer) f10095b.get(kd.f10284b.a);
        if (num != null) {
            z5.a = num.intValue();
        }
        String str = kd.f10284b.f10177b;
        if (str == null) {
            str = "";
        }
        z5.f10886b = str;
        v5.f10682b = z5;
        w5.f10760g = v5;
        return w5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
