package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class X9 {
    public static boolean a(JSONObject jSONObject, String str, boolean z4) {
        return ((Boolean) WrapUtils.getOrDefault(jSONObject.has(str) ? Boolean.valueOf(jSONObject.getJSONObject(str).getBoolean(Application.s("祐"))) : null, Boolean.valueOf(z4))).booleanValue();
    }
}
