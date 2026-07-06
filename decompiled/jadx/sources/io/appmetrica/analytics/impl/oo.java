package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.UUID;

/* loaded from: classes4.dex */
public final class oo {
    public static boolean a(String str) {
        UUID uuid;
        if (str == null || str.length() != 32) {
            return false;
        }
        try {
            uuid = UUID.fromString(b(str));
        } catch (Throwable unused) {
            uuid = null;
        }
        return uuid != null;
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, 8));
        String s4 = Application.s("ﲷ");
        sb.append(s4);
        sb.append(str.substring(8, 12));
        sb.append(s4);
        sb.append(str.substring(12, 16));
        sb.append(s4);
        sb.append(str.substring(16, 20));
        sb.append(s4);
        sb.append(str.substring(20, 32));
        return sb.toString();
    }
}
