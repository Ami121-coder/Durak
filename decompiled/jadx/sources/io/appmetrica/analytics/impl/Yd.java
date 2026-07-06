package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.Collection;

/* loaded from: classes4.dex */
public final class Yd implements ro {
    public final String a;

    public Yd(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.impl.ro
    public final po a(Collection<Object> collection) {
        if (!ko.a((Collection) collection)) {
            return new po(this, true, "");
        }
        return new po(this, false, this.a + Application.s("懲"));
    }
}
