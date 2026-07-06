package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class Sn {
    public static final Pn a(Throwable th, V v4, List list, String str, Boolean bool) {
        ArrayList arrayList = null;
        Fn a = th != null ? Gn.a(th, 1, 0) : null;
        if (list != null) {
            arrayList = new ArrayList(a7.r.u(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Cl((StackTraceElement) it.next()));
            }
        }
        return new Pn(a, v4, arrayList, null, null, null, str, bool);
    }
}
