package io.appmetrica.analytics.profile;

import com.badlogic.gdx.net.HttpStatus;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.impl.Be;
import io.appmetrica.analytics.impl.C0489mn;
import io.appmetrica.analytics.impl.C0495n4;
import io.appmetrica.analytics.impl.C0601rb;
import io.appmetrica.analytics.impl.C0723w8;
import io.appmetrica.analytics.impl.Hb;
import io.appmetrica.analytics.impl.Wm;
import io.appmetrica.analytics.impl.Xk;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* loaded from: classes4.dex */
public final class Attribute {
    public static BirthDateAttribute birthDate() {
        return new BirthDateAttribute();
    }

    public static BooleanAttribute customBoolean(String str) {
        return new BooleanAttribute(str, new C0601rb(), new Hb(new C0495n4(100)));
    }

    public static CounterAttribute customCounter(String str) {
        return new CounterAttribute(str, new C0601rb(), new Hb(new C0495n4(100)));
    }

    public static NumberAttribute customNumber(String str) {
        return new NumberAttribute(str, new C0601rb(), new Hb(new C0495n4(100)));
    }

    public static StringAttribute customString(String str) {
        return new StringAttribute(str, new Wm(HttpStatus.SC_OK, Application.s("０") + str + Application.s("１"), PublicLogger.getAnonymousInstance()), new C0601rb(), new Hb(new C0495n4(100)));
    }

    public static FirstPartyDataEmailSha256Attribute emailHash() {
        return new FirstPartyDataEmailSha256Attribute(new Xk(new C0723w8()));
    }

    public static GenderAttribute gender() {
        return new GenderAttribute();
    }

    public static NameAttribute name() {
        return new NameAttribute();
    }

    public static NotificationsEnabledAttribute notificationsEnabled() {
        return new NotificationsEnabledAttribute();
    }

    public static FirstPartyDataPhoneSha256Attribute phoneHash() {
        return new FirstPartyDataPhoneSha256Attribute(new Xk(new Be()));
    }

    public static FirstPartyDataTelegramLoginSha256Attribute telegramLoginHash() {
        return new FirstPartyDataTelegramLoginSha256Attribute(new Xk(new C0489mn()));
    }
}
