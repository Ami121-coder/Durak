package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;

/* loaded from: classes4.dex */
public final class N implements K {
    public final K a;

    public N(K k4) {
        this.a = k4;
    }

    public static AdTrackingInfoResult a(Provider provider) {
        AdTrackingInfoResult adTrackingInfoResult = (AdTrackingInfoResult) provider.get();
        AdTrackingInfo adTrackingInfo = adTrackingInfoResult.mAdTrackingInfo;
        if (adTrackingInfo != null) {
            return Application.s("\uf8af").equals(adTrackingInfo.advId) ? new AdTrackingInfoResult(null, IdentifierStatus.INVALID_ADV_ID, Application.s("\uf8b0")) : adTrackingInfoResult;
        }
        return adTrackingInfoResult;
    }

    @Override // io.appmetrica.analytics.impl.K
    public final AdTrackingInfoResult a(Context context) {
        return a(new L(this, context));
    }

    @Override // io.appmetrica.analytics.impl.K
    public final AdTrackingInfoResult a(Context context, Fi fi) {
        return a(new M(this, context, fi));
    }
}
