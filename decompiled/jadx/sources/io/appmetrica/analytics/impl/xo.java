package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class xo {
    public final Ao a;

    /* renamed from: b, reason: collision with root package name */
    public final Ao f12192b;

    /* renamed from: c, reason: collision with root package name */
    public final yo f12193c;

    /* renamed from: d, reason: collision with root package name */
    public JSONObject f12194d;

    public xo(Ao ao, Ao ao2, yo yoVar) {
        this.a = ao;
        this.f12192b = ao2;
        this.f12193c = yoVar;
    }

    public static JSONObject a(Ao ao) {
        try {
            String a = ao.a();
            return a != null ? new JSONObject(a) : new JSONObject();
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public final synchronized JSONObject a() {
        JSONObject jSONObject;
        try {
            if (this.f12194d == null) {
                JSONObject a = this.f12193c.a(a(this.a), a(this.f12192b));
                this.f12194d = a;
                a(a);
            }
            jSONObject = this.f12194d;
            if (jSONObject == null) {
                kotlin.jvm.internal.p.w(Application.s("\ufddb"));
                jSONObject = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    public final synchronized void a(JSONObject jSONObject) {
        String jSONObject2 = jSONObject.toString();
        try {
            this.a.a(jSONObject2);
        } catch (Throwable unused) {
        }
        try {
            this.f12192b.a(jSONObject2);
        } catch (Throwable unused2) {
        }
    }
}
