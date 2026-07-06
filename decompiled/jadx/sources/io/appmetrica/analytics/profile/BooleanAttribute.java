package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Ai;
import io.appmetrica.analytics.impl.C0644t4;
import io.appmetrica.analytics.impl.C0671u6;
import io.appmetrica.analytics.impl.Cdo;
import io.appmetrica.analytics.impl.InterfaceC0418k2;
import io.appmetrica.analytics.impl.Wk;
import io.appmetrica.analytics.impl.Y2;
import io.appmetrica.analytics.impl.ro;

/* loaded from: classes4.dex */
public class BooleanAttribute {
    private final C0671u6 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BooleanAttribute(String str, ro roVar, InterfaceC0418k2 interfaceC0418k2) {
        this.a = new C0671u6(str, roVar, interfaceC0418k2);
    }

    public UserProfileUpdate<? extends Cdo> withValue(boolean z4) {
        C0671u6 c0671u6 = this.a;
        return new UserProfileUpdate<>(new Y2(c0671u6.f12029c, z4, c0671u6.a, new C0644t4(c0671u6.f12028b)));
    }

    public UserProfileUpdate<? extends Cdo> withValueIfUndefined(boolean z4) {
        C0671u6 c0671u6 = this.a;
        return new UserProfileUpdate<>(new Y2(c0671u6.f12029c, z4, c0671u6.a, new Wk(c0671u6.f12028b)));
    }

    public UserProfileUpdate<? extends Cdo> withValueReset() {
        C0671u6 c0671u6 = this.a;
        return new UserProfileUpdate<>(new Ai(3, c0671u6.f12029c, c0671u6.a, c0671u6.f12028b));
    }
}
