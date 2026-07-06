package io.appmetrica.analytics.logger.appmetrica.internal;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.common.BaseDebugLogger;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DebugLogger extends BaseDebugLogger {
    public static final DebugLogger INSTANCE = new DebugLogger();

    private DebugLogger() {
        super(Application.s("ﹲ"));
    }

    public final void dumpJson(String str, JSONObject jSONObject) {
        String s4;
        try {
            s4 = jSONObject.toString(2);
        } catch (Throwable unused) {
            s4 = Application.s("ﹳ");
        }
        info(str, s4, new Object[0]);
    }
}
