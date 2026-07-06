package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class Zf implements Vf {
    public final /* synthetic */ C0253dg a;

    public Zf(C0253dg c0253dg) {
        this.a = c0253dg;
    }

    @Override // io.appmetrica.analytics.impl.Vf
    public final void a() {
        C0253dg c0253dg = this.a;
        ArrayList arrayList = c0253dg.f11141g;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C0482mg c0482mg = (C0482mg) next;
            c0253dg.f11137c.getClass();
            String str = c0482mg != null ? c0482mg.a : null;
            if (!(str == null || str.length() == 0)) {
                arrayList2.add(next);
            }
        }
        c0253dg.a(c0253dg.f11137c.a(a7.r.X(arrayList2)));
    }
}
