package io.appmetrica.analytics.impl;

import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Set;

/* loaded from: classes4.dex */
public final class Cd implements Consumer {
    public final Rg a;

    /* renamed from: b, reason: collision with root package name */
    public final H0 f10041b;

    /* renamed from: c, reason: collision with root package name */
    public final Ld f10042c;

    public Cd(Rg rg, H0 h02, Ld ld) {
        this.a = rg;
        this.f10041b = h02;
        this.f10042c = ld;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void consume(String str) {
        Rg rg = this.a;
        H0 h02 = this.f10041b;
        String str2 = h02.a;
        String str3 = h02.f10168b;
        Integer valueOf = Integer.valueOf(h02.f10170d);
        H0 h03 = this.f10041b;
        Q3 q32 = new Q3(str2, str3, valueOf, h03.f10171e, h03.f10169c);
        Ld ld = this.f10042c;
        EnumC0222cb enumC0222cb = ld.f10312b;
        G0 g02 = ld.a;
        String str4 = g02.f10142c;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(g02.f10145f.a);
        Set set = AbstractC0749x9.a;
        Bundle bundle = new Bundle();
        bundle.putString(Application.s("\uf71d"), str4);
        N3 n32 = new N3("", "", enumC0222cb.a, orCreatePublicLogger);
        if (str != null) {
            n32.f(str);
        }
        n32.f10500m = bundle;
        n32.f10490c = ld.a.f10145f.f10172f;
        rg.a(q32, n32, new C0570q4(new Yl(), new C0545p4(), null));
    }
}
