package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationControllerObserver;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class Rb extends Lambda implements l7.l {
    public static final Rb a = new Rb();

    public Rb() {
        super(1);
    }

    public final Object invoke(Object obj) {
        ((LocationControllerObserver) obj).startLocationTracking();
        return z6.q.a;
    }
}
