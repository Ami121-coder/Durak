package io.appmetrica.analytics.impl;

import android.app.Activity;
import java.util.WeakHashMap;

/* renamed from: io.appmetrica.analytics.impl.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0565q {
    public final WeakHashMap a = new WeakHashMap();

    public final boolean a(Activity activity, EnumC0540p enumC0540p) {
        if (activity != null && this.a.get(activity) == enumC0540p) {
            return false;
        }
        if (activity == null) {
            return true;
        }
        this.a.put(activity, enumC0540p);
        return true;
    }
}
