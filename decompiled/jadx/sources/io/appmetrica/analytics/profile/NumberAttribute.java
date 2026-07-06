package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Ai;
import io.appmetrica.analytics.impl.C0302fe;
import io.appmetrica.analytics.impl.C0495n4;
import io.appmetrica.analytics.impl.C0601rb;
import io.appmetrica.analytics.impl.C0644t4;
import io.appmetrica.analytics.impl.C0671u6;
import io.appmetrica.analytics.impl.Cdo;
import io.appmetrica.analytics.impl.Hb;
import io.appmetrica.analytics.impl.Wk;

/* loaded from: classes4.dex */
public final class NumberAttribute {
    private final C0671u6 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NumberAttribute(String str, C0601rb c0601rb, Hb hb) {
        this.a = new C0671u6(str, c0601rb, hb);
    }

    public UserProfileUpdate<? extends Cdo> withValue(double d3) {
        return new UserProfileUpdate<>(new C0302fe(this.a.f12029c, d3, new C0601rb(), new C0644t4(new Hb(new C0495n4(100)))));
    }

    public UserProfileUpdate<? extends Cdo> withValueIfUndefined(double d3) {
        return new UserProfileUpdate<>(new C0302fe(this.a.f12029c, d3, new C0601rb(), new Wk(new Hb(new C0495n4(100)))));
    }

    public UserProfileUpdate<? extends Cdo> withValueReset() {
        return new UserProfileUpdate<>(new Ai(1, this.a.f12029c, new C0601rb(), new Hb(new C0495n4(100))));
    }
}
