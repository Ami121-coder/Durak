package io.appmetrica.analytics.impl;

import android.content.pm.FeatureInfo;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public abstract class R9 {
    public final S9 a(FeatureInfo featureInfo) {
        int i4;
        if (featureInfo.name == null && (i4 = featureInfo.reqGlEsVersion) != 0) {
            return new S9(Application.s("奈"), i4, (featureInfo.flags & 1) != 0);
        }
        return b(featureInfo);
    }

    public abstract S9 b(FeatureInfo featureInfo);
}
