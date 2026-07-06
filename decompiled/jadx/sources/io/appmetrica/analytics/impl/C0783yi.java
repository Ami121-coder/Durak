package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.yi, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0783yi extends B4 {
    public C0783yi(C0769y4 c0769y4) {
        super(c0769y4);
    }

    @Override // io.appmetrica.analytics.impl.B4
    public final boolean a(Q5 q5, C0694v4 c0694v4) {
        Bundle bundle = q5.f10500m;
        this.a.f12217k.a(new C0744x4(bundle != null ? (ResultReceiver) bundle.getParcelable(Application.s("ﷶ")) : null));
        return false;
    }
}
