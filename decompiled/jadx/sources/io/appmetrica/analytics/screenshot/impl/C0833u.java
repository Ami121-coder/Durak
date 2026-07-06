package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import android.provider.MediaStore;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* renamed from: io.appmetrica.analytics.screenshot.impl.u, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0833u implements ActivityLifecycleListener {
    public final /* synthetic */ C0834v a;

    public C0833u(C0834v c0834v) {
        this.a = c0834v;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i4 = AbstractC0832t.a[activityEvent.ordinal()];
        try {
            if (i4 != 1) {
                if (i4 == 2) {
                    this.a.a.getContext().getContentResolver().unregisterContentObserver(this.a.f12488d);
                }
            } else {
                C0824k c0824k = this.a.f12487c;
                if (c0824k == null || !c0824k.a) {
                } else {
                    this.a.a.getContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this.a.f12488d);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
