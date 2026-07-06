package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class S9 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10554b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10555c;

    public S9(String str, int i4, boolean z4) {
        this.a = str;
        this.f10554b = i4;
        this.f10555c = z4;
    }

    public S9(JSONObject jSONObject) {
        this.a = jSONObject.getString(Application.s("索"));
        this.f10555c = jSONObject.getBoolean(Application.s("參"));
        this.f10554b = jSONObject.optInt(Application.s("塞"), -1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || S9.class != obj.getClass()) {
            return false;
        }
        S9 s9 = (S9) obj;
        if (this.f10554b != s9.f10554b || this.f10555c != s9.f10555c) {
            return false;
        }
        String str = this.a;
        String str2 = s9.a;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public final int hashCode() {
        String str = this.a;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.f10554b) * 31) + (this.f10555c ? 1 : 0);
    }
}
