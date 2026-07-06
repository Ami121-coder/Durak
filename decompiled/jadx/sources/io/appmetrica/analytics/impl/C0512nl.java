package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.List;

@DoNotInline
@TargetApi(23)
/* renamed from: io.appmetrica.analytics.impl.nl, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0512nl {
    public static final C0512nl a = new C0512nl();

    private C0512nl() {
    }

    public static final List<C0361hl> a(Context context) {
        List<SubscriptionInfo> list = (List) SystemServiceUtils.accessSystemServiceByNameSafely(context, Application.s("ﲦ"), Application.s("ﲤ"), Application.s("ﲥ"), new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.nq
            @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
            public final Object apply(Object obj) {
                List a3;
                a3 = C0512nl.a((SubscriptionManager) obj);
                return a3;
            }
        });
        if (list == null) {
            return a7.r.j();
        }
        ArrayList arrayList = new ArrayList(a7.r.u(list, 10));
        for (SubscriptionInfo subscriptionInfo : list) {
            Integer a3 = AndroidUtils.isApiAchieved(29) ? C0537ol.a(subscriptionInfo) : Integer.valueOf(subscriptionInfo.getMcc());
            Integer b2 = AndroidUtils.isApiAchieved(29) ? C0537ol.b(subscriptionInfo) : Integer.valueOf(subscriptionInfo.getMnc());
            boolean z4 = subscriptionInfo.getDataRoaming() == 1;
            CharSequence carrierName = subscriptionInfo.getCarrierName();
            arrayList.add(new C0361hl(a3, b2, z4, carrierName != null ? carrierName.toString() : null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List a(SubscriptionManager subscriptionManager) {
        return subscriptionManager.getActiveSubscriptionInfoList();
    }
}
