package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.o3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0519o3 implements InterfaceC0183ao {
    @Override // io.appmetrica.analytics.impl.InterfaceC0183ao
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C0618s3> invoke(List<C0618s3> list, C0618s3 c0618s3) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                T7 t7 = ((C0618s3) it.next()).f11943b;
                T7 t72 = c0618s3.f11943b;
                if (t7 == t72) {
                    if (t72 != T7.f10593c) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((C0618s3) obj).f11943b != T7.f10593c) {
                            arrayList.add(obj);
                        }
                    }
                    return a7.r.s0(arrayList, c0618s3);
                }
            }
        }
        return a7.r.s0(list, c0618s3);
    }
}
