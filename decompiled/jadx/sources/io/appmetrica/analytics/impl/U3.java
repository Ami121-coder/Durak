package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class U3 {
    public final C0812zm a;

    /* renamed from: b, reason: collision with root package name */
    public final U f10634b;

    public U3(C0812zm c0812zm, U u2) {
        this.a = c0812zm;
        this.f10634b = u2;
    }

    public final T3 a(HashMap hashMap) {
        AdvertisingIdsHolder a;
        C0284em e4 = this.a.e();
        U u2 = this.f10634b;
        synchronized (u2) {
            a = u2.a(new Xd());
        }
        return new T3(T3.a(e4.f11213d), T3.a(e4.a), T3.a(e4.f11211b), T3.a(e4.f11219j), T3.a(e4.f11218i), T3.a(AbstractC0351hb.a(Em.a(e4.f11220k))), T3.a(AbstractC0351hb.a(hashMap)), new IdentifiersResult(a.getGoogle().mAdTrackingInfo == null ? null : a.getGoogle().mAdTrackingInfo.advId, a.getGoogle().mStatus, a.getGoogle().mErrorExplanation), new IdentifiersResult(a.getHuawei().mAdTrackingInfo == null ? null : a.getHuawei().mAdTrackingInfo.advId, a.getHuawei().mStatus, a.getHuawei().mErrorExplanation), new IdentifiersResult(a.getYandex().mAdTrackingInfo == null ? null : a.getYandex().mAdTrackingInfo.advId, a.getYandex().mStatus, a.getYandex().mErrorExplanation), T3.a(AbstractC0351hb.a(e4.f11217h)), Hn.a(), e4.f11224o + e4.f11235z.a, T3.a(e4.f11223n.f11645f), new Bundle());
    }
}
