package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class En implements ProtobufConverter {
    public final Al a;

    public En() {
        this(new Al());
    }

    public En(Al al) {
        this.a = al;
    }

    public final Fn a(C0217c6 c0217c6) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0217c6 fromModel(Fn fn) {
        C0217c6 c0217c6 = new C0217c6();
        c0217c6.a = (String) WrapUtils.getOrDefault(fn.a, "");
        c0217c6.f11025b = StringUtils.correctIllFormedString((String) WrapUtils.getOrDefault(fn.f10134b, ""));
        List<Cl> list = fn.f10135c;
        if (list != null) {
            c0217c6.f11026c = this.a.fromModel(list);
        }
        Fn fn2 = fn.f10136d;
        if (fn2 != null) {
            c0217c6.f11027d = fromModel(fn2);
        }
        List list2 = fn.f10137e;
        int i4 = 0;
        if (list2 == null) {
            c0217c6.f11028e = new C0217c6[0];
        } else {
            c0217c6.f11028e = new C0217c6[list2.size()];
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                c0217c6.f11028e[i4] = fromModel((Fn) it.next());
                i4++;
            }
        }
        return c0217c6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
