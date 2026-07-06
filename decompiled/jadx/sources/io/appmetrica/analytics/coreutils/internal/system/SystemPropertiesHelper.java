package io.appmetrica.analytics.coreutils.internal.system;

import android.annotation.SuppressLint;
import android.content.Context;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class SystemPropertiesHelper {
    public static final SystemPropertiesHelper INSTANCE = new SystemPropertiesHelper();

    private SystemPropertiesHelper() {
    }

    @SuppressLint({"PrivateApi"})
    public static final String readSystemProperty(String str) {
        try {
            Class<?> cls = Class.forName(Application.s("\uf615"), true, Context.class.getClassLoader());
            Object invoke = cls.getMethod(Application.s("\uf616"), String.class).invoke(cls, str);
            String str2 = invoke instanceof String ? (String) invoke : null;
            return str2 == null ? "" : str2;
        } catch (Exception unused) {
            return "";
        }
    }
}
