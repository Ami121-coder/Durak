package io.appmetrica.analytics;

import com.google.android.play.core.common.Application;
import java.util.Map;

/* loaded from: classes4.dex */
public interface DeferredDeeplinkParametersListener {

    /* loaded from: classes4.dex */
    public enum Error {
        NOT_A_FIRST_LAUNCH(Application.s("\uf480")),
        PARSE_ERROR(Application.s("\uf482")),
        NO_REFERRER(Application.s("\uf484")),
        UNKNOWN(Application.s("\uf486"));

        private final String a;

        Error(String str) {
            this.a = str;
        }

        public String getDescription() {
            return this.a;
        }
    }

    void onError(Error error, String str);

    void onParametersLoaded(Map<String, String> map);
}
