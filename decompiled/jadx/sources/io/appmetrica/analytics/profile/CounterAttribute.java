package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0601rb;
import io.appmetrica.analytics.impl.C0671u6;
import io.appmetrica.analytics.impl.Cdo;
import io.appmetrica.analytics.impl.Hb;
import io.appmetrica.analytics.impl.R5;

/* loaded from: classes4.dex */
public final class CounterAttribute {
    private final C0671u6 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CounterAttribute(String str, C0601rb c0601rb, Hb hb) {
        this.a = new C0671u6(str, c0601rb, hb);
    }

    public UserProfileUpdate<? extends Cdo> withDelta(double d3) {
        return new UserProfileUpdate<>(new R5(this.a.f12029c, d3));
    }
}
