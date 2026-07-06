package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;

/* renamed from: io.appmetrica.analytics.impl.ej, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0281ej {
    public static String a() {
        StringBuilder sb = new StringBuilder(Application.s("ﭱ"));
        if (!TextUtils.isEmpty(Application.s("ﭲ"))) {
            sb.append(Application.s("ﭳ"));
        }
        if (!TextUtils.isEmpty("")) {
            sb.append(Application.s("ﭴ"));
        }
        return sb.toString();
    }

    public static void a(String str, Object... objArr) {
        ImportantLogger.INSTANCE.info(Application.s("ﭵ"), String.format(str, objArr), new Object[0]);
    }
}
