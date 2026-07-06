package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Id {
    public final l7.l a;

    public Id(Nd nd) {
        this.a = nd;
    }

    public static final Zk a(G0 g02) {
        return new Gd(g02.f10145f.f10170d);
    }

    public static final Zk b(G0 g02) {
        return new X();
    }

    public final Jd a(Context context, Rg rg) {
        return new Jd(context, rg, this.a, new Rd() { // from class: io.appmetrica.analytics.impl.ep
            @Override // io.appmetrica.analytics.impl.Rd
            public final Zk a(G0 g02) {
                return Id.a(g02);
            }
        }, EnumC0222cb.f11064w, Application.s("\uf7c5"));
    }

    public final Jd b(Context context, Rg rg) {
        return new Jd(context, rg, this.a, new Rd() { // from class: io.appmetrica.analytics.impl.dp
            @Override // io.appmetrica.analytics.impl.Rd
            public final Zk a(G0 g02) {
                return Id.b(g02);
            }
        }, EnumC0222cb.f11065x, Application.s("\uf7c6"));
    }
}
