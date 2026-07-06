package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class Vm implements Cdo {
    public final ArrayList a;

    public Vm(String str, List<String> list, int i4, Kn kn, ro roVar, K2 k22) {
        List z02 = a7.r.z0(a7.r.E0(a7.r.J0(list)), i4);
        ArrayList arrayList = new ArrayList(a7.r.u(z02, 10));
        int i5 = 0;
        for (Object obj : z02) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                a7.r.t();
            }
            arrayList.add(new Xm(str + '_' + i5, (String) obj, kn, roVar, k22));
            i5 = i6;
        }
        this.a = arrayList;
    }

    @Override // io.appmetrica.analytics.impl.Cdo
    public final void a(C0235co c0235co) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Xm) it.next()).a(c0235co);
        }
    }

    @Override // io.appmetrica.analytics.impl.Cdo
    public final void a(PublicLogger publicLogger) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Xm) it.next()).f9931e = publicLogger;
        }
    }
}
