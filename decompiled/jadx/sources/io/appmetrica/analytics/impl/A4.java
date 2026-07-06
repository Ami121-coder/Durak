package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class A4 {
    public final Gb a;

    public A4() {
        this(C0526oa.k().l());
    }

    public A4(Gb gb) {
        this.a = gb;
    }

    public static F4 a(C0769y4 c0769y4) {
        return new F4(new D4(c0769y4), c0769y4);
    }

    public final C0439kn a(C0769y4 c0769y4, C0812zm c0812zm) {
        C0439kn c0439kn = new C0439kn(c0769y4, new Hg(c0812zm));
        Gb gb = this.a;
        synchronized (gb) {
            gb.f10150c.add(c0439kn);
        }
        return c0439kn;
    }
}
