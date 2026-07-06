package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* loaded from: classes4.dex */
public final class Xn {
    public static boolean a(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return true;
        }
        return ((Boolean) SystemServiceUtils.accessSystemServiceSafelyOrDefault((UserManager) context.getSystemService(UserManager.class), Application.s("廙"), Application.s("彩"), Boolean.TRUE, new Wn())).booleanValue();
    }
}
