package io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public enum ApplicationState {
    UNKNOWN(Application.s("\uf59b")),
    BACKGROUND(Application.s("\uf59d")),
    VISIBLE(Application.s("\uf59f"));

    private final String a;

    ApplicationState(String str) {
        this.a = str;
    }

    public static ApplicationState fromString(String str) {
        ApplicationState applicationState = UNKNOWN;
        for (ApplicationState applicationState2 : values()) {
            if (applicationState2.a.equals(str)) {
                return applicationState2;
            }
        }
        return applicationState;
    }

    public String getStringValue() {
        return this.a;
    }
}
