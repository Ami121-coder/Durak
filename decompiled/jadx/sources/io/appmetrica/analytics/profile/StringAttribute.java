package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Ai;
import io.appmetrica.analytics.impl.C0644t4;
import io.appmetrica.analytics.impl.C0671u6;
import io.appmetrica.analytics.impl.Cdo;
import io.appmetrica.analytics.impl.InterfaceC0418k2;
import io.appmetrica.analytics.impl.Kn;
import io.appmetrica.analytics.impl.Wk;
import io.appmetrica.analytics.impl.Wm;
import io.appmetrica.analytics.impl.Xm;
import io.appmetrica.analytics.impl.ro;

/* loaded from: classes4.dex */
public class StringAttribute {
    private final Kn a;

    /* renamed from: b, reason: collision with root package name */
    private final C0671u6 f12423b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StringAttribute(String str, Wm wm, ro roVar, InterfaceC0418k2 interfaceC0418k2) {
        this.f12423b = new C0671u6(str, roVar, interfaceC0418k2);
        this.a = wm;
    }

    public UserProfileUpdate<? extends Cdo> withValue(String str) {
        C0671u6 c0671u6 = this.f12423b;
        return new UserProfileUpdate<>(new Xm(c0671u6.f12029c, str, this.a, c0671u6.a, new C0644t4(c0671u6.f12028b)));
    }

    public UserProfileUpdate<? extends Cdo> withValueIfUndefined(String str) {
        C0671u6 c0671u6 = this.f12423b;
        return new UserProfileUpdate<>(new Xm(c0671u6.f12029c, str, this.a, c0671u6.a, new Wk(c0671u6.f12028b)));
    }

    public UserProfileUpdate<? extends Cdo> withValueReset() {
        C0671u6 c0671u6 = this.f12423b;
        return new UserProfileUpdate<>(new Ai(0, c0671u6.f12029c, c0671u6.a, c0671u6.f12028b));
    }
}
