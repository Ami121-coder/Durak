package io.appmetrica.analytics.coreutils.internal.network;

import android.os.Build;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.StringExtensionsKt;
import kotlin.text.g;

/* loaded from: classes4.dex */
public final class UserAgent {
    public static final UserAgent INSTANCE = new UserAgent();

    private UserAgent() {
    }

    public static final String getFor(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        sb.append('.');
        sb.append(str3);
        sb.append(Application.s("\uf5da"));
        INSTANCE.getClass();
        String str4 = Build.MODEL;
        String str5 = Build.MANUFACTURER;
        if (!g.N(str4, str5, false, 2, (Object) null)) {
            str4 = str5 + ' ' + str4;
        }
        sb.append(StringExtensionsKt.replaceFirstCharWithTitleCase(str4));
        sb.append(Application.s("\uf5db"));
        sb.append(Build.VERSION.RELEASE);
        sb.append(')');
        return sb.toString();
    }
}
