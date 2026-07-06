package io.appmetrica.analytics.coreutils.internal;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class ApiKeyUtils {
    public static final ApiKeyUtils INSTANCE = new ApiKeyUtils();

    private ApiKeyUtils() {
    }

    public static final String createPartialApiKey(String str) {
        if (str == null || str.length() != 36) {
            return Application.s("\uf5b7");
        }
        StringBuilder sb = new StringBuilder(str);
        sb.replace(8, str.length() - 4, Application.s("\uf5b6"));
        return sb.toString();
    }
}
