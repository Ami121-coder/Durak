package io.appmetrica.analytics.screenshot.impl;

import android.annotation.SuppressLint;
import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* renamed from: io.appmetrica.analytics.screenshot.impl.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0816c implements ActivityLifecycleListener {
    public final /* synthetic */ C0817d a;

    public C0816c(C0817d c0817d) {
        this.a = c0817d;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    @SuppressLint({"MissingPermission", "NewApi"})
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i4 = AbstractC0815b.a[activityEvent.ordinal()];
        try {
            if (i4 != 1) {
                if (i4 == 2) {
                    x6.b.a(activity, C0817d.d(this.a));
                }
            } else {
                C0823j c0823j = this.a.f12464c;
                if (c0823j == null || !c0823j.a) {
                } else {
                    x6.c.a(activity, y0.t.a(this.a.a.getContext()), C0817d.d(this.a));
                }
            }
        } catch (Throwable unused) {
        }
    }
}
