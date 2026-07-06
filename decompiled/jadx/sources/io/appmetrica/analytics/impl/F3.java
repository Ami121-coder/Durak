package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;

/* loaded from: classes4.dex */
public final class F3 extends SimpleThreadSafeToggle {
    public final Ye a;

    public F3(Ye ye) {
        super(ye.e(), Application.s("\uf74d"));
        this.a = ye;
    }

    public final void a(boolean z4) {
        updateState(z4);
        this.a.f(z4);
    }
}
