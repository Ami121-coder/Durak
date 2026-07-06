package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: io.appmetrica.analytics.impl.l6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0447l6 implements Ga {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public final void a() {
        this.a.clear();
    }

    @Override // io.appmetrica.analytics.impl.Ga
    public final void a(Throwable th, V v4) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Ga) it.next()).a(th, v4);
        }
    }

    public final void a(List<? extends Ga> list) {
        this.a.addAll(list);
    }

    public final void a(Ga... gaArr) {
        a7.r.C(this.a, gaArr);
    }
}
