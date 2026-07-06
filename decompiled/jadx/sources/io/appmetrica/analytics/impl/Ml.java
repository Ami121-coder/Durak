package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.StartupParamsCallback;

/* loaded from: classes4.dex */
public final class Ml implements B6 {
    public final /* synthetic */ StartupParamsCallback a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nl f10379b;

    public Ml(Nl nl, StartupParamsCallback startupParamsCallback) {
        this.f10379b = nl;
        this.a = startupParamsCallback;
    }

    @Override // io.appmetrica.analytics.impl.B6
    public final void a(int i4, Bundle bundle) {
        this.f10379b.b(bundle, this.a);
    }
}
