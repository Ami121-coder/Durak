package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class to implements so {
    public final D8 a;

    public to() {
        this(new D8());
    }

    public to(D8 d8) {
        this.a = d8;
    }

    @Override // io.appmetrica.analytics.impl.so
    public final byte[] a(O8 o8, C0408jh c0408jh) {
        if (!((Y4) c0408jh.f11510l).B() && !TextUtils.isEmpty(o8.f10429b)) {
            try {
                JSONObject jSONObject = new JSONObject(o8.f10429b);
                jSONObject.remove(Application.s("﵀"));
                o8.f10429b = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        return this.a.a(o8, c0408jh);
    }
}
