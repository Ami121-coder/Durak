package io.appmetrica.analytics.coreutils.internal.services;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;

/* loaded from: classes4.dex */
public class FrameworkDetector {
    private static final String a = new FrameworkDetector().detectFramework();

    public static String framework() {
        return a;
    }

    public static boolean isNative() {
        return Application.s("\uf5e4").equals(a);
    }

    public String detectFramework() {
        return ReflectionUtils.detectClassExists(Application.s("\uf5e5")) ? Application.s("\uf5e6") : ReflectionUtils.detectClassExists(Application.s("\uf5e7")) ? Application.s("\uf5e8") : ReflectionUtils.detectClassExists(Application.s("\uf5e9")) ? Application.s("\uf5ea") : ReflectionUtils.detectClassExists(Application.s("\uf5eb")) ? Application.s("\uf5ec") : ReflectionUtils.detectClassExists(Application.s("\uf5ed")) ? Application.s("\uf5ee") : Application.s("\uf5e4");
    }
}
