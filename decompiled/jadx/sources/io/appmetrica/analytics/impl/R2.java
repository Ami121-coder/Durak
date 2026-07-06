package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;

/* loaded from: classes4.dex */
public final class R2 implements Consumer {
    public final /* synthetic */ S2 a;

    public R2(S2 s22) {
        this.a = s22;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        Intent intent = (Intent) obj;
        BatteryInfo batteryInfo = this.a.f10545b;
        ChargeType chargeType = batteryInfo == null ? null : batteryInfo.chargeType;
        this.a.getClass();
        BatteryInfo a = S2.a(intent);
        this.a.f10545b = a;
        if (chargeType != a.chargeType) {
            this.a.a.execute(new Q2(this, a));
        }
    }
}
