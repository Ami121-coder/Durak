package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.clientcomponents.ClientComponentsInitializer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class C7 implements ClientComponentsInitializer {
    public final List a = a7.r.m(new String[]{Application.s("\uf710"), Application.s("\uf711"), Application.s("\uf712"), Application.s("\uf713"), Application.s("\uf714"), Application.s("\uf715"), Application.s("\uf70e"), Application.s("\uf70f")});

    @Override // io.appmetrica.analytics.coreapi.internal.clientcomponents.ClientComponentsInitializer
    public final void onCreate() {
        if (C0215c4.l().a.b()) {
            Sc sc = C0215c4.l().f11012m;
            List list = this.a;
            ArrayList arrayList = new ArrayList(a7.r.u(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0595r5((String) it.next()));
            }
            Object[] array = arrayList.toArray(new C0595r5[0]);
            if (array == null) {
                throw new NullPointerException(Application.s("\uf716"));
            }
            C0595r5[] c0595r5Arr = (C0595r5[]) array;
            C0595r5[] c0595r5Arr2 = (C0595r5[]) Arrays.copyOf(c0595r5Arr, c0595r5Arr.length);
            synchronized (sc) {
                a7.r.C(sc.a, c0595r5Arr2);
            }
        }
    }
}
