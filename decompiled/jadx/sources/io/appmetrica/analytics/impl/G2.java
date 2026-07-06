package io.appmetrica.analytics.impl;

import java.util.Iterator;

/* loaded from: classes4.dex */
public abstract class G2 {
    public final Ef a;

    /* renamed from: b, reason: collision with root package name */
    public final Fa f10147b;

    public G2(Ef ef, Fa fa) {
        this.a = ef;
        this.f10147b = fa;
    }

    public final Fa a() {
        return this.f10147b;
    }

    public final boolean a(Q5 q5, F2 f22) {
        Iterator it = ((W8) this.a.a(q5.f10491d)).a.iterator();
        while (it.hasNext()) {
            if (f22.a(it.next(), q5)) {
                return true;
            }
        }
        return false;
    }

    public final Ef b() {
        return this.a;
    }
}
