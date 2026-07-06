package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.Revenue;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes4.dex */
public final class Mi implements ro {
    public final qo a = new qo();

    @Override // io.appmetrica.analytics.impl.ro
    public final po a(Revenue revenue) {
        po poVar;
        qo qoVar = this.a;
        Rf rf = new Rf();
        Integer num = revenue.quantity;
        if (num == null || num.intValue() > 0) {
            poVar = new po(rf, true, "");
        } else {
            poVar = new po(rf, false, Application.s("\uf87e") + num);
        }
        List<po> asList = Arrays.asList(poVar);
        qoVar.getClass();
        return qoVar.a(asList);
    }
}
