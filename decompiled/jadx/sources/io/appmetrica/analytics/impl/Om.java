package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* loaded from: classes4.dex */
public final class Om {
    public final HashMap a;

    public Om() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        Im im = new Im();
        Jm jm = new Jm();
        Km km = new Km();
        Lm lm = new Lm();
        hashMap.put(C0387im.class, im);
        hashMap.put(U1.class, jm);
        hashMap.put(C0226cf.class, km);
        hashMap.put(C0643t3.class, lm);
    }

    public static Pm a(Class cls) {
        return (Pm) Nm.a.a.get(cls);
    }
}
