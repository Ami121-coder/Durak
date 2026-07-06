package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

@DoNotInline
@TargetApi(28)
/* renamed from: io.appmetrica.analytics.impl.v2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0692v2 {
    public static final C0692v2 a = new C0692v2();

    private C0692v2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumC0742x2 a(C0239d2 c0239d2, UsageStatsManager usageStatsManager) {
        int appStandbyBucket;
        appStandbyBucket = usageStatsManager.getAppStandbyBucket();
        c0239d2.getClass();
        if (AndroidUtils.isApiAchieved(28)) {
            if (AndroidUtils.isApiAchieved(30) && appStandbyBucket == 45) {
                return EnumC0742x2.f12152f;
            }
            if (appStandbyBucket == 5) {
                return EnumC0742x2.a;
            }
            if (appStandbyBucket == 10) {
                return EnumC0742x2.f12148b;
            }
            if (appStandbyBucket == 30) {
                return EnumC0742x2.f12150d;
            }
            if (appStandbyBucket == 20) {
                return EnumC0742x2.f12149c;
            }
            if (appStandbyBucket == 40) {
                return EnumC0742x2.f12151e;
            }
        }
        return null;
    }

    public static final C0767y2 a(Context context, final C0239d2 c0239d2) {
        FunctionWithThrowable functionWithThrowable = new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.xq
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                EnumC0742x2 a3;
                a3 = C0692v2.a(C0239d2.this, (UsageStatsManager) obj);
                return a3;
            }
        };
        EnumC0742x2 enumC0742x2 = (EnumC0742x2) SystemServiceUtils.accessSystemServiceByNameSafely(context, Application.s("ﵤ"), Application.s("ﵢ"), Application.s("ﵣ"), functionWithThrowable);
        FunctionWithThrowable functionWithThrowable2 = new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.yq
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                Boolean a3;
                a3 = C0692v2.a((ActivityManager) obj);
                return a3;
            }
        };
        return new C0767y2(enumC0742x2, (Boolean) SystemServiceUtils.accessSystemServiceByNameSafely(context, Application.s("ﵧ"), Application.s("ﵥ"), Application.s("ﵦ"), functionWithThrowable2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean a(ActivityManager activityManager) {
        boolean isBackgroundRestricted;
        isBackgroundRestricted = activityManager.isBackgroundRestricted();
        return Boolean.valueOf(isBackgroundRestricted);
    }
}
