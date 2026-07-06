package io.appmetrica.analytics.impl;

import android.util.Pair;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.impl.o2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0518o2 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0488mm fromModel(C0493n2 c0493n2) {
        C0438km c0438km;
        C0488mm c0488mm = new C0488mm();
        c0488mm.a = new C0463lm[c0493n2.a.size()];
        for (int i4 = 0; i4 < c0493n2.a.size(); i4++) {
            C0463lm c0463lm = new C0463lm();
            Pair pair = (Pair) c0493n2.a.get(i4);
            c0463lm.a = (String) pair.first;
            if (pair.second != null) {
                c0463lm.f11636b = new C0438km();
                C0468m2 c0468m2 = (C0468m2) pair.second;
                if (c0468m2 == null) {
                    c0438km = null;
                } else {
                    C0438km c0438km2 = new C0438km();
                    c0438km2.a = c0468m2.a;
                    c0438km = c0438km2;
                }
                c0463lm.f11636b = c0438km;
            }
            c0488mm.a[i4] = c0463lm;
        }
        return c0488mm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0493n2 toModel(C0488mm c0488mm) {
        ArrayList arrayList = new ArrayList();
        for (C0463lm c0463lm : c0488mm.a) {
            String str = c0463lm.a;
            C0438km c0438km = c0463lm.f11636b;
            arrayList.add(new Pair(str, c0438km == null ? null : new C0468m2(c0438km.a)));
        }
        return new C0493n2(arrayList);
    }
}
