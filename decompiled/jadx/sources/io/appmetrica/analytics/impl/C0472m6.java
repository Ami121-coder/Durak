package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.m6, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0472m6 implements Va {
    public final C0497n6 a;

    /* renamed from: b, reason: collision with root package name */
    public final Eh f11647b;

    public C0472m6(C0497n6 c0497n6) {
        this.a = c0497n6;
        this.f11647b = c0497n6.a();
        C0215c4.l().getClass();
    }

    public final void a(AppMetricaConfig appMetricaConfig) {
        Map<String, String> map = appMetricaConfig.errorEnvironment;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Eh eh = this.f11647b;
                String key = entry.getKey();
                String value = entry.getValue();
                synchronized (eh) {
                    E8 e8 = eh.f10096c;
                    e8.f10092b.b(e8.a, key, value);
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Va
    public final void a(Pn pn) {
        C0708vi c0708vi = this.a.a;
        C0682uh a = c0708vi.a(pn, this.f11647b);
        Eh eh = a.f12037e;
        Ol ol = c0708vi.f12087e;
        if (ol != null) {
            eh.f10186b.setUuid(((Nl) ol).g());
        } else {
            eh.getClass();
        }
        c0708vi.f12085c.b(a);
        LoggerStorage.getMainPublicOrAnonymousLogger().info(Application.s("ﱤ") + pn, new Object[0]);
    }
}
