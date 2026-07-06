package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.identifiers.internal.AdvIdentifiersProvider;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: io.appmetrica.analytics.impl.yg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0781yg implements K {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final C0756xg f12227b;

    public C0781yg(String str) {
        this(str, new C0756xg());
    }

    public C0781yg(String str, C0756xg c0756xg) {
        this.a = str;
        this.f12227b = c0756xg;
    }

    @Override // io.appmetrica.analytics.impl.K
    public final AdTrackingInfoResult a(Context context) {
        return a(context, new Xd());
    }

    @Override // io.appmetrica.analytics.impl.K
    public final AdTrackingInfoResult a(Context context, Fi fi) {
        AdTrackingInfoResult adTrackingInfoResult;
        AdTrackingInfoResult adTrackingInfoResult2;
        String s4 = Application.s("\ufde9");
        String s5 = Application.s("\ufdea");
        if (ReflectionUtils.detectClassExists(Application.s("\ufdeb"))) {
            In in = (In) fi;
            in.f10204c = 0;
            adTrackingInfoResult = null;
            while (in.b()) {
                try {
                    return b(context);
                } catch (InvocationTargetException e4) {
                    String message = e4.getTargetException() != null ? e4.getTargetException().getMessage() : null;
                    adTrackingInfoResult2 = new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, s5 + this.a + s4 + message);
                    adTrackingInfoResult = adTrackingInfoResult2;
                    try {
                        Thread.sleep(((In) fi).f10203b);
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    adTrackingInfoResult2 = new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, s5 + this.a + s4 + th.getMessage());
                    adTrackingInfoResult = adTrackingInfoResult2;
                    Thread.sleep(((In) fi).f10203b);
                }
            }
        } else {
            adTrackingInfoResult = new AdTrackingInfoResult(null, IdentifierStatus.IDENTIFIER_PROVIDER_UNAVAILABLE, Application.s("\ufdec"));
        }
        return adTrackingInfoResult == null ? new AdTrackingInfoResult() : adTrackingInfoResult;
    }

    public final AdTrackingInfoResult b(Context context) {
        int i4 = AdvIdentifiersProvider.a;
        Method method = AdvIdentifiersProvider.class.getMethod(Application.s("\ufded"), Context.class, Bundle.class);
        Bundle bundle = new Bundle();
        String str = this.a;
        String s4 = Application.s("\ufdee");
        bundle.putString(s4, str);
        C0756xg c0756xg = this.f12227b;
        Object[] objArr = {context, bundle};
        AdTrackingInfo adTrackingInfo = null;
        Bundle bundle2 = (Bundle) method.invoke(null, objArr);
        c0756xg.getClass();
        if (bundle2 == null) {
            return null;
        }
        Bundle bundle3 = bundle2.getBundle(Application.s("\ufdef"));
        if (bundle3 != null) {
            Object obj = AbstractC0720w5.a.get(bundle3.getString(s4));
            if (obj == null) {
                throw new IllegalArgumentException((Application.s("ﷲ") + bundle3.getString(s4) + Application.s("ﷳ")).toString());
            }
            AdTrackingInfo.Provider provider = (AdTrackingInfo.Provider) obj;
            String string = bundle3.getString(Application.s("ﷰ"));
            String s5 = Application.s("ﷱ");
            adTrackingInfo = new AdTrackingInfo(provider, string, bundle3.containsKey(s5) ? Boolean.valueOf(bundle3.getBoolean(s5)) : null);
        }
        return new AdTrackingInfoResult(adTrackingInfo, IdentifierStatus.Companion.from(bundle2.getString(Application.s("ﷴ"))), bundle2.getString(Application.s("ﷵ")));
    }
}
