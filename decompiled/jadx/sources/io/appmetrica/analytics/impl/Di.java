package io.appmetrica.analytics.impl;

import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* loaded from: classes4.dex */
public final class Di extends AbstractCallableC0732wh {

    /* renamed from: e, reason: collision with root package name */
    public final Af f10075e;

    public Di(C0541p0 c0541p0, Yk yk, Af af) {
        super(c0541p0, yk);
        this.f10075e = af;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0732wh
    public final void a(IAppMetricaService iAppMetricaService) {
        Bundle bundle = new Bundle();
        Af af = this.f10075e;
        synchronized (af) {
            bundle.putParcelable(Application.s("\uf734"), af);
        }
        iAppMetricaService.resumeUserSession(bundle);
    }
}
