package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.bf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0200bf {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f10978b;

    /* renamed from: c, reason: collision with root package name */
    public final T7 f10979c;

    public C0200bf(String str, JSONObject jSONObject, T7 t7) {
        this.a = str;
        this.f10978b = jSONObject;
        this.f10979c = t7;
    }

    public final String toString() {
        return Application.s("\ufaef") + this.a + Application.s("\ufaf0") + this.f10978b + Application.s("\ufaf1") + this.f10979c + '}';
    }
}
