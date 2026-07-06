package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.m3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0469m3 implements Converter {
    public final C0625sa a;

    public C0469m3() {
        this(new C0625sa(20, 100));
    }

    public C0469m3(C0625sa c0625sa) {
        this.a = c0625sa;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ci fromModel(List<String> list) {
        Ln a = this.a.a((List<Object>) list);
        C0322g8 c0322g8 = new C0322g8();
        c0322g8.a = StringUtils.getUTF8Bytes((List<String>) a.a);
        InterfaceC0214c3 interfaceC0214c3 = a.f10334b;
        int i4 = ((C0520o4) interfaceC0214c3).a;
        return new Ci(c0322g8, interfaceC0214c3);
    }

    public final List<String> a(Ci ci) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
