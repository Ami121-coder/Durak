package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.wd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0728wd {
    public static C0774y9 a;

    public static final synchronized C0774y9 a(Context context) {
        C0774y9 c0774y9;
        synchronized (AbstractC0728wd.class) {
            c0774y9 = a;
            if (c0774y9 == null) {
                c0774y9 = new C0774y9(context, Application.s("ﶬ"));
                a = c0774y9;
            }
        }
        return c0774y9;
    }
}
