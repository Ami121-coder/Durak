package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class F7 implements ServiceComponentsInitializer {
    public final List a = a7.r.m(new String[]{Application.s("\uf750"), Application.s("\uf751"), Application.s("\uf752"), Application.s("\uf74e"), Application.s("\uf74f")});

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentsInitializer
    public final void onCreate(Context context) {
        Sc sc = C0526oa.I.f11778s;
        List list = this.a;
        ArrayList arrayList = new ArrayList(a7.r.u(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0595r5((String) it.next()));
        }
        Object[] array = arrayList.toArray(new C0595r5[0]);
        if (array == null) {
            throw new NullPointerException(Application.s("\uf753"));
        }
        C0595r5[] c0595r5Arr = (C0595r5[]) array;
        C0595r5[] c0595r5Arr2 = (C0595r5[]) Arrays.copyOf(c0595r5Arr, c0595r5Arr.length);
        synchronized (sc) {
            a7.r.C(sc.a, c0595r5Arr2);
        }
    }
}
