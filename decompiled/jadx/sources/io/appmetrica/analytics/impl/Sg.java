package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.IReporter;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class Sg extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final IReporter f10563b;

    public Sg(Y4 y4, IReporter iReporter) {
        super(y4);
        this.f10563b = iReporter;
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        Hc hc = (Hc) Hc.f10175c.get(q5.f10491d);
        HashMap hashMap = new HashMap();
        hashMap.put(Application.s("省"), hc.a);
        hashMap.put(Application.s("葉"), hc.f10176b);
        this.f10563b.reportEvent(Application.s("說"), hashMap);
        return false;
    }
}
