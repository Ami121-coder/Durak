package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class Gb {
    public final P2 a;

    /* renamed from: b, reason: collision with root package name */
    public final C0342h2 f10149b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f10150c;

    public Gb(P2 p22, C0342h2 c0342h2) {
        ArrayList arrayList = new ArrayList();
        this.f10150c = arrayList;
        this.a = p22;
        arrayList.add(p22);
        this.f10149b = c0342h2;
        arrayList.add(c0342h2);
    }

    public final synchronized void a() {
        Iterator it = this.f10150c.iterator();
        while (it.hasNext()) {
            ((InterfaceC0436kk) it.next()).onCreate();
        }
    }

    public final synchronized void a(C0501na c0501na) {
        this.f10150c.add(c0501na);
    }
}
