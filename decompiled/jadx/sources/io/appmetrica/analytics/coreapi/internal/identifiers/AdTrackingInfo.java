package io.appmetrica.analytics.coreapi.internal.identifiers;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public class AdTrackingInfo {
    public final String advId;
    public final Boolean limitedAdTracking;
    public final Provider provider;

    /* loaded from: classes4.dex */
    public enum Provider {
        GOOGLE,
        HMS,
        YANDEX
    }

    public AdTrackingInfo(Provider provider, String str, Boolean bool) {
        this.provider = provider;
        this.advId = str;
        this.limitedAdTracking = bool;
    }

    public String toString() {
        return Application.s("\uf562") + this.provider + Application.s("\uf563") + this.advId + Application.s("\uf564") + this.limitedAdTracking + '}';
    }
}
