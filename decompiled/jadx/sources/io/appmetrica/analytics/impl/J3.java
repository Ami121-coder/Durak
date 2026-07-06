package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientActivator;

/* loaded from: classes4.dex */
public final class J3 implements ModuleClientActivator {
    @Override // io.appmetrica.analytics.modulesapi.internal.client.ModuleClientActivator
    public final void activate(Context context) {
        C0185b0 b2 = C0215c4.l().b();
        b2.f10955c.a().executeDelayed(new C0159a0(b2, context), b2.f10956d);
    }
}
