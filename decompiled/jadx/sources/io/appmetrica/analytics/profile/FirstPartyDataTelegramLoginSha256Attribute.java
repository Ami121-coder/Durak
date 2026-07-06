package io.appmetrica.analytics.profile;

import com.badlogic.gdx.net.HttpStatus;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.impl.C0193b8;
import io.appmetrica.analytics.impl.C0495n4;
import io.appmetrica.analytics.impl.C0644t4;
import io.appmetrica.analytics.impl.C0671u6;
import io.appmetrica.analytics.impl.Cdo;
import io.appmetrica.analytics.impl.Hb;
import io.appmetrica.analytics.impl.Vm;
import io.appmetrica.analytics.impl.Wm;
import io.appmetrica.analytics.impl.Xk;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes4.dex */
public class FirstPartyDataTelegramLoginSha256Attribute {
    private final C0671u6 a = new C0671u6(Application.s("："), new C0193b8(), new Hb(new C0495n4(100)));

    /* renamed from: b, reason: collision with root package name */
    private final Xk f12421b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FirstPartyDataTelegramLoginSha256Attribute(Xk xk) {
        this.f12421b = xk;
    }

    public UserProfileUpdate<? extends Cdo> withTelegramLoginValues(Iterable<String> iterable) {
        String str = this.a.f12029c;
        ArrayList a = this.f12421b.a(iterable);
        Wm wm = new Wm(HttpStatus.SC_OK, Application.s("；"), PublicLogger.getAnonymousInstance());
        C0671u6 c0671u6 = this.a;
        return new UserProfileUpdate<>(new Vm(str, a, 10, wm, c0671u6.a, new C0644t4(c0671u6.f12028b)));
    }

    public UserProfileUpdate<? extends Cdo> withTelegramLoginValues(String... strArr) {
        return withTelegramLoginValues(Arrays.asList(strArr));
    }
}
