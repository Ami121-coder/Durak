package io.appmetrica.analytics.logger.common.impl;

import android.util.Log;
import com.google.android.play.core.common.Application;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes4.dex */
public final class a {
    public static String a(String str, String str2, Object... objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(Application.s("ﹼ"));
        if (str2 == null) {
            str2 = "";
        } else if (objArr != null && objArr.length != 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (Throwable th) {
                str2 = Application.s("ﹽ") + str2 + Application.s("ﹾ") + Arrays.toString(objArr);
                Log.e(Application.s("ﹿ"), str2, th);
            }
        }
        sb.append(String.format(Locale.US, Application.s("ﺀ"), Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName(), str2));
        return sb.toString();
    }
}
