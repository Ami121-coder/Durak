package io.appmetrica.analytics.networktasks.internal;

import com.google.android.play.core.common.Application;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class DefaultResponseParser {

    /* loaded from: classes4.dex */
    public static class Response {
        public final String mStatus;

        public Response(String str) {
            this.mStatus = str;
        }

        public String toString() {
            return Application.s("ﻺ") + this.mStatus + Application.s("ﻻ");
        }
    }

    public Response parse(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length > 0) {
                    return new Response(new JSONObject(new String(bArr, Application.s("ﻼ"))).optString(Application.s("\ufefd")));
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
