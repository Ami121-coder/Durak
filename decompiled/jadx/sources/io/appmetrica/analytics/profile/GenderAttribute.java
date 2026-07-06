package io.appmetrica.analytics.profile;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.impl.Ai;
import io.appmetrica.analytics.impl.C0167a8;
import io.appmetrica.analytics.impl.C0193b8;
import io.appmetrica.analytics.impl.C0644t4;
import io.appmetrica.analytics.impl.C0671u6;
import io.appmetrica.analytics.impl.C0761xl;
import io.appmetrica.analytics.impl.Cdo;
import io.appmetrica.analytics.impl.Wk;
import io.appmetrica.analytics.impl.Xm;

/* loaded from: classes4.dex */
public class GenderAttribute {
    private final C0671u6 a = new C0671u6(Application.s("Ｂ"), new C0193b8(), new C0761xl());

    /* loaded from: classes4.dex */
    public enum Gender {
        MALE(Application.s("＝")),
        FEMALE(Application.s("？")),
        OTHER(Application.s("Ａ"));

        private final String a;

        Gender(String str) {
            this.a = str;
        }

        public String getStringValue() {
            return this.a;
        }
    }

    public UserProfileUpdate<? extends Cdo> withValue(Gender gender) {
        String str = this.a.f12029c;
        String stringValue = gender.getStringValue();
        C0167a8 c0167a8 = new C0167a8();
        C0671u6 c0671u6 = this.a;
        return new UserProfileUpdate<>(new Xm(str, stringValue, c0167a8, c0671u6.a, new C0644t4(c0671u6.f12028b)));
    }

    public UserProfileUpdate<? extends Cdo> withValueIfUndefined(Gender gender) {
        String str = this.a.f12029c;
        String stringValue = gender.getStringValue();
        C0167a8 c0167a8 = new C0167a8();
        C0671u6 c0671u6 = this.a;
        return new UserProfileUpdate<>(new Xm(str, stringValue, c0167a8, c0671u6.a, new Wk(c0671u6.f12028b)));
    }

    public UserProfileUpdate<? extends Cdo> withValueReset() {
        C0671u6 c0671u6 = this.a;
        return new UserProfileUpdate<>(new Ai(0, c0671u6.f12029c, c0671u6.a, c0671u6.f12028b));
    }
}
