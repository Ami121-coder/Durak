package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;

/* loaded from: classes4.dex */
public final class Hg implements Jl {
    public final C0812zm a;

    public Hg(C0812zm c0812zm) {
        this.a = c0812zm;
    }

    @Override // io.appmetrica.analytics.impl.Jl
    public final void a() {
        NetworkTask c2 = this.a.c();
        if (c2 != null) {
            C0526oa.I.getClass();
            NetworkServiceLocator.getInstance().getNetworkCore().startTask(c2);
        }
    }
}
