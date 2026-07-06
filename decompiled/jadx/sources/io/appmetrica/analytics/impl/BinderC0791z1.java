package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* renamed from: io.appmetrica.analytics.impl.z1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class BinderC0791z1 extends IAppMetricaService.Stub {
    public final B1 a;

    public BinderC0791z1(B1 b12) {
        this.a = b12;
    }

    @Override // io.appmetrica.analytics.internal.IAppMetricaService
    public final void pauseUserSession(Bundle bundle) {
        ((C1) this.a).pauseUserSession(bundle);
    }

    @Override // io.appmetrica.analytics.internal.IAppMetricaService
    public final void reportData(int i4, Bundle bundle) {
        ((C1) this.a).reportData(i4, bundle);
    }

    @Override // io.appmetrica.analytics.internal.IAppMetricaService
    public final void resumeUserSession(Bundle bundle) {
        ((C1) this.a).resumeUserSession(bundle);
    }
}
