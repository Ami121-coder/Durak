package io.appmetrica.analytics.coreapi.internal.identifiers;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public enum AppSetIdScope {
    UNKNOWN(""),
    APP(Application.s("\uf570")),
    DEVELOPER(Application.s("\uf572"));

    private final String a;

    AppSetIdScope(String str) {
        this.a = str;
    }

    public final String getValue() {
        return this.a;
    }
}
