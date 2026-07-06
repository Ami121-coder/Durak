package io.appmetrica.analytics.impl;

import android.telephony.TelephonyManager;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;

/* renamed from: io.appmetrica.analytics.impl.ll, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0462ll implements FunctionWithThrowable {
    public final /* synthetic */ C0487ml a;

    public C0462ll(C0487ml c0487ml) {
        this.a = c0487ml;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        TelephonyManager telephonyManager = (TelephonyManager) obj;
        C0487ml c0487ml = this.a;
        if (c0487ml.f11677b.hasPermission(c0487ml.a, Application.s("ﱝ"))) {
            return Boolean.valueOf(telephonyManager.isNetworkRoaming());
        }
        return null;
    }
}
