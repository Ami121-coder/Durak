package com.badlogic.gdx.net;

import com.google.android.play.core.common.Application;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class HttpParametersUtils {
    public static String defaultEncoding = Application.s("଼");
    public static String nameValueSeparator = Application.s("ଽ");
    public static String parameterSeparator = Application.s("ା");

    private HttpParametersUtils() {
    }

    public static String convertHttpParameters(Map<String, String> map) {
        Set<String> keySet = map.keySet();
        StringBuilder sb = new StringBuilder();
        for (String str : keySet) {
            sb.append(encode(str, defaultEncoding));
            sb.append(nameValueSeparator);
            sb.append(encode(map.get(str), defaultEncoding));
            sb.append(parameterSeparator);
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private static String encode(String str, String str2) {
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e4) {
            throw new IllegalArgumentException(e4);
        }
    }
}
