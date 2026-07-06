package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.LocationManager;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.s2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0617s2 {
    public final LocationManager a;

    public C0617s2(Context context) {
        this((LocationManager) context.getSystemService(Application.s("ﴅ")));
    }

    public C0617s2(LocationManager locationManager) {
        this.a = locationManager;
    }
}
