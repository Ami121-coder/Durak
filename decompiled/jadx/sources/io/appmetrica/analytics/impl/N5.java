package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* loaded from: classes4.dex */
public abstract class N5 extends BaseRequestConfig.ComponentLoader {
    public final SafePackageManager a;

    public N5(Context context, String str) {
        this(context, str, new SafePackageManager());
    }

    public N5(Context context, String str, SafePackageManager safePackageManager) {
        super(context, str);
        this.a = safePackageManager;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    /* renamed from: a */
    public O5 load(M5 m5) {
        O5 o5 = (O5) super.load((N5) m5);
        String packageName = getContext().getPackageName();
        ApplicationInfo applicationInfo = this.a.getApplicationInfo(getContext(), getPackageName(), 0);
        String s4 = Application.s("\uf8a7");
        String s5 = Application.s("\uf8a8");
        if (applicationInfo != null) {
            int i4 = applicationInfo.flags;
            o5.a = (i4 & 2) != 0 ? s4 : s5;
            if ((i4 & 1) == 0) {
                s4 = s5;
            }
            o5.f10427b = s4;
        } else if (TextUtils.equals(packageName, getPackageName())) {
            o5.a = (getContext().getApplicationInfo().flags & 2) != 0 ? s4 : s5;
            if ((getContext().getApplicationInfo().flags & 1) == 0) {
                s4 = s5;
            }
            o5.f10427b = s4;
        } else {
            o5.a = s5;
            o5.f10427b = s5;
        }
        C0284em c0284em = m5.a;
        o5.f10428c = c0284em;
        o5.setRetryPolicyConfig(c0284em.f11229t);
        return o5;
    }
}
