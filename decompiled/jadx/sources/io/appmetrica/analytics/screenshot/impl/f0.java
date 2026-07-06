package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* loaded from: classes4.dex */
public final class f0 implements ActivityLifecycleListener {
    public final /* synthetic */ g0 a;

    public f0(g0 g0Var) {
        this.a = g0Var;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i4 = e0.a[activityEvent.ordinal()];
        try {
            if (i4 != 1) {
                if (i4 == 2) {
                    this.a.f12468d = true;
                }
            }
            C0827n c0827n = this.a.f12469e;
            if (c0827n == null || !c0827n.a) {
                return;
            }
            this.a.f12468d = false;
            g0 g0Var = this.a;
            g0Var.f12467c.postDelayed(g0Var.f12470f, 0L);
        } catch (Throwable unused) {
        }
    }
}
