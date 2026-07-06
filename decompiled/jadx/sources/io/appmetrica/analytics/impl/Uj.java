package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* loaded from: classes4.dex */
public final class Uj extends Y4 {
    public Uj(Context context, R4 r4, C0416k0 c0416k0, TimePassedChecker timePassedChecker, C0242d5 c0242d5, C0545p4 c0545p4) {
        super(context, r4, c0416k0, timePassedChecker, c0242d5, c0545p4);
    }

    public Uj(Context context, C0284em c0284em, R4 r4, C0545p4 c0545p4, InterfaceC0331gh interfaceC0331gh, W4 w4, Q4 q4) {
        this(context, r4, new C0416k0(), new TimePassedChecker(), new C0242d5(context, r4, c0545p4, w4, c0284em, interfaceC0331gh, C0526oa.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0526oa.k().l(), q4), c0545p4);
    }

    @Override // io.appmetrica.analytics.impl.Y4, io.appmetrica.analytics.impl.Fa
    public final CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.SELF_SDK;
    }
}
