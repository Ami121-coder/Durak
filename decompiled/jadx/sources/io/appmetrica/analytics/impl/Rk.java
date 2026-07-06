package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Rk {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10536b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10537c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10538d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10539e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10540f;

    /* renamed from: g, reason: collision with root package name */
    public final int f10541g;

    public Rk(JSONObject jSONObject) {
        this.a = jSONObject.optString(Application.s("肋"), "");
        this.f10536b = jSONObject.optString(Application.s("凜"), "");
        this.f10537c = jSONObject.optString(Application.s("凌"), "");
        this.f10538d = jSONObject.optString(Application.s("稜"), "");
        this.f10539e = jSONObject.optString(Application.s("綾"), "");
        this.f10540f = jSONObject.optInt(Application.s("菱"), -1);
        this.f10541g = jSONObject.optInt(Application.s("陵"), 0);
    }

    public final String toString() {
        return Application.s("讀") + this.a + Application.s("拏") + this.f10536b + Application.s("樂") + this.f10537c + Application.s("諾") + this.f10538d + Application.s("丹") + this.f10539e + Application.s("寧") + this.f10540f + Application.s("怒") + this.f10541g + ')';
    }
}
