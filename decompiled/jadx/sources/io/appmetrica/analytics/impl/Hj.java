package io.appmetrica.analytics.impl;

import java.util.Map;

/* loaded from: classes4.dex */
public final class Hj implements Ra {
    public final /* synthetic */ Map a;

    public Hj(Map map) {
        this.a = map;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.reportAnr(this.a);
    }
}
