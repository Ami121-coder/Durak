package io.appmetrica.analytics.coreapi.internal.identifiers;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public class AdvertisingIdsHolder {
    private final AdTrackingInfoResult a;

    /* renamed from: b, reason: collision with root package name */
    private final AdTrackingInfoResult f9714b;

    /* renamed from: c, reason: collision with root package name */
    private final AdTrackingInfoResult f9715c;

    public AdvertisingIdsHolder() {
        this(new AdTrackingInfoResult(), new AdTrackingInfoResult(), new AdTrackingInfoResult());
    }

    public AdvertisingIdsHolder(AdTrackingInfoResult adTrackingInfoResult, AdTrackingInfoResult adTrackingInfoResult2, AdTrackingInfoResult adTrackingInfoResult3) {
        this.a = adTrackingInfoResult;
        this.f9714b = adTrackingInfoResult2;
        this.f9715c = adTrackingInfoResult3;
    }

    public AdTrackingInfoResult getGoogle() {
        return this.a;
    }

    public AdTrackingInfoResult getHuawei() {
        return this.f9714b;
    }

    public AdTrackingInfoResult getYandex() {
        return this.f9715c;
    }

    public String toString() {
        return Application.s("\uf56a") + this.a + Application.s("\uf56b") + this.f9714b + Application.s("\uf56c") + this.f9715c + '}';
    }
}
