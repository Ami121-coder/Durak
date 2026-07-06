package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.io.UnsupportedEncodingException;

/* loaded from: classes4.dex */
public final class Tm extends N2 {
    public Tm(int i4, String str) {
        this(i4, str, PublicLogger.getAnonymousInstance());
    }

    public Tm(int i4, String str, PublicLogger publicLogger) {
        super(i4, str, publicLogger);
    }

    public final String a() {
        return this.f10385b;
    }

    @Override // io.appmetrica.analytics.impl.Kn
    public final String a(String str) {
        String s4 = Application.s("靈");
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(s4);
            int length = bytes.length;
            int i4 = this.a;
            if (length <= i4) {
                return str;
            }
            String str2 = new String(bytes, 0, i4, s4);
            try {
                this.f10386c.warning(Application.s("領"), this.f10385b, str, Integer.valueOf(this.a));
            } catch (UnsupportedEncodingException unused) {
            }
            return str2;
        } catch (UnsupportedEncodingException unused2) {
            return str;
        }
    }

    public final int b() {
        return this.a;
    }
}
