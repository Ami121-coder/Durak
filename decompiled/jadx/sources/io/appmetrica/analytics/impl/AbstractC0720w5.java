package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.w5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0720w5 {
    public static final Map a;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Application.s("ﶍ"), AdTrackingInfo.Provider.GOOGLE);
        hashMap.put(Application.s("ﶎ"), AdTrackingInfo.Provider.HMS);
        hashMap.put(Application.s("ﶏ"), AdTrackingInfo.Provider.YANDEX);
        a = Collections.unmodifiableMap(hashMap);
    }
}
