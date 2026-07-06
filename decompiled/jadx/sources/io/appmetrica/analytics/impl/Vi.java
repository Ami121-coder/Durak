package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Vi extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final C0630sf f10716b;

    public Vi(Y4 y4) {
        this(y4, C0526oa.k().t());
    }

    public Vi(Y4 y4, C0630sf c0630sf) {
        super(y4);
        this.f10716b = c0630sf;
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(q5.getValue()).optJSONObject(Application.s("糖"));
        } catch (Throwable unused) {
            jSONObject = null;
        }
        this.f10716b.b(C0556pf.a(jSONObject));
        return false;
    }
}
