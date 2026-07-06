package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;

/* loaded from: classes4.dex */
public interface Ca {
    C0292f4 a();

    void a(AppMetricaConfig appMetricaConfig, Ua ua);

    Handler b();

    T1 c();

    C0452lb d();

    ICommonExecutor getDefaultExecutor();
}
