package io.appmetrica.analytics.coreutils.internal;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import java.util.concurrent.TimeUnit;
import t6.a;

/* loaded from: classes4.dex */
public class WrapUtils {
    public static double getFiniteDoubleOrDefault(double d3, double d4) {
        return a.a(d3) ? d3 : d4;
    }

    public static double getFiniteDoubleOrDefaultNullable(Double d3, double d4) {
        return d3 == null ? d4 : getFiniteDoubleOrDefault(d3.doubleValue(), d4);
    }

    public static long getMillisOrDefault(Long l4, TimeUnit timeUnit, long j2) {
        return l4 == null ? j2 : timeUnit.toMillis(l4.longValue());
    }

    public static <T> T getOrDefault(T t4, T t5) {
        return t4 == null ? t5 : t4;
    }

    public static String getOrDefaultIfEmpty(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    public static <T> T getOrDefaultNullable(T t4, T t5) {
        return t4 == null ? t5 : t4;
    }

    public static String getOrDefaultNullableIfEmpty(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    public static <T> String wrapToTag(T t4) {
        return t4 == null ? Application.s("\uf5c4") : t4.toString().isEmpty() ? Application.s("\uf5c5") : t4.toString();
    }
}
