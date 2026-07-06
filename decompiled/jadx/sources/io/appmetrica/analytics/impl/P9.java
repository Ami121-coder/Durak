package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.pm.FeatureInfo;

/* loaded from: classes4.dex */
public final class P9 extends R9 {
    @Override // io.appmetrica.analytics.impl.R9
    @TargetApi(24)
    public final S9 b(FeatureInfo featureInfo) {
        int i4;
        String str = featureInfo.name;
        i4 = featureInfo.version;
        return new S9(str, i4, (featureInfo.flags & 1) != 0);
    }
}
