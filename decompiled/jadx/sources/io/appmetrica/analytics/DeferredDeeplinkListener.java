package io.appmetrica.analytics;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public interface DeferredDeeplinkListener {

    /* loaded from: classes4.dex */
    public enum Error {
        NOT_A_FIRST_LAUNCH(Application.s("\uf478")),
        PARSE_ERROR(Application.s("\uf47a")),
        NO_REFERRER(Application.s("\uf47c")),
        UNKNOWN(Application.s("\uf47e"));

        private final String a;

        Error(String str) {
            this.a = str;
        }

        public String getDescription() {
            return this.a;
        }
    }

    void onDeeplinkLoaded(String str);

    void onError(Error error, String str);
}
