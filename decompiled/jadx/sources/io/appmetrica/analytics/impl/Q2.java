package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeTypeChangeListener;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class Q2 extends SafeRunnable {
    public final /* synthetic */ BatteryInfo a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R2 f10484b;

    public Q2(R2 r22, BatteryInfo batteryInfo) {
        this.f10484b = r22;
        this.a = batteryInfo;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        S2 s22 = this.f10484b.a;
        ChargeType chargeType = this.a.chargeType;
        ChargeType chargeType2 = S2.f10544d;
        synchronized (s22) {
            Iterator it = s22.f10546c.iterator();
            while (it.hasNext()) {
                ((ChargeTypeChangeListener) it.next()).onChargeTypeChanged(chargeType);
            }
        }
    }
}
