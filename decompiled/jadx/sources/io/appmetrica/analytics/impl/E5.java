package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* loaded from: classes4.dex */
public final class E5 implements ActivityLifecycleListener {
    public final /* synthetic */ F5 a;

    public E5(F5 f5) {
        this.a = f5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i4 = D5.a[activityEvent.ordinal()];
        if (i4 == 1) {
            this.a.f10111b.resumeSession();
        } else {
            if (i4 != 2) {
                return;
            }
            this.a.f10111b.pauseSession();
        }
    }
}
