package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class Sb extends Lambda implements l7.l {
    public static final Sb a = new Sb();

    public Sb() {
        super(1);
    }

    public final Object invoke(Object obj) {
        ((LocationControllerObserver) obj).stopLocationTracking();
        return z6.q.a;
    }
}
