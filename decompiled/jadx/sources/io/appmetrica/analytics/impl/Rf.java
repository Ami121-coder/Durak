package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Rf implements ro {
    @Override // io.appmetrica.analytics.impl.ro
    public final po a(Object obj) {
        Integer num = (Integer) obj;
        if (num == null || num.intValue() > 0) {
            return new po(this, true, "");
        }
        return new po(this, false, Application.s("累") + num);
    }
}
