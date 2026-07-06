package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public abstract class S7 {
    public final Ec a;

    public S7() {
        Ec ec = new Ec(0);
        ec.a(T7.f10592b, 0);
        ec.a(T7.f10593c, 1);
        ec.a(T7.f10594d, 2);
        ec.a(T7.f10595e, 3);
        this.a = ec;
    }

    public final Ec a() {
        return this.a;
    }

    public abstract boolean a(Object obj, Object obj2);
}
