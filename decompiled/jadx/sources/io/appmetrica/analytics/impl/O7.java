package io.appmetrica.analytics.impl;

import android.app.UiModeManager;
import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* loaded from: classes4.dex */
public abstract class O7 {
    public static final SafePackageManager a = new SafePackageManager();

    public static final Integer a(UiModeManager uiModeManager) {
        return Integer.valueOf(uiModeManager.getCurrentModeType());
    }

    public static boolean a(Context context) {
        Object systemService = context.getSystemService(Application.s("\uf8ef"));
        Integer num = (Integer) SystemServiceUtils.accessSystemServiceSafelyOrDefault(systemService instanceof UiModeManager ? (UiModeManager) systemService : null, Application.s("\uf8f0"), Application.s("\uf8f1"), null, new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.np
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                return O7.a((UiModeManager) obj);
            }
        });
        boolean z4 = num != null && num.intValue() == 4;
        SafePackageManager safePackageManager = a;
        return z4 || safePackageManager.hasSystemFeature(context, Application.s("\uf8f2")) || (AndroidUtils.isApiAchieved(26) ? safePackageManager.hasSystemFeature(context, Application.s("\uf8f3")) : false);
    }
}
