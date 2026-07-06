package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* loaded from: classes4.dex */
public final class Wm extends N2 {
    public Wm(int i4, String str) {
        this(i4, str, PublicLogger.getAnonymousInstance());
    }

    public Wm(int i4, String str, PublicLogger publicLogger) {
        super(i4, str, publicLogger);
    }

    public final String a() {
        return this.f10385b;
    }

    @Override // io.appmetrica.analytics.impl.Kn
    public final String a(String str) {
        if (str != null) {
            int length = str.length();
            int i4 = this.a;
            if (length > i4) {
                String substring = str.substring(0, i4);
                this.f10386c.warning(Application.s("祉"), this.f10385b, str, Integer.valueOf(this.a));
                return substring;
            }
        }
        return str;
    }

    public final int b() {
        return this.a;
    }
}
