package io.appmetrica.analytics.impl;

import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.internal.CounterConfiguration;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class Eh extends I3 {

    /* renamed from: c, reason: collision with root package name */
    protected E8 f10096c;

    /* renamed from: d, reason: collision with root package name */
    protected C0655tf f10097d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f10098e;

    /* renamed from: f, reason: collision with root package name */
    public String f10099f;

    public Eh(Af af, CounterConfiguration counterConfiguration, E8 e8) {
        this(af, counterConfiguration, e8, null);
    }

    public Eh(Af af, CounterConfiguration counterConfiguration, E8 e8, String str) {
        super(af, counterConfiguration);
        this.f10098e = true;
        this.f10099f = str;
        this.f10096c = e8;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        this.f10186b.toBundle(bundle);
        Af af = this.a;
        synchronized (af) {
            bundle.putParcelable(Application.s("\uf73f"), af);
        }
        return bundle;
    }

    public final synchronized String d() {
        E8 e8;
        e8 = this.f10096c;
        return e8.a.isEmpty() ? null : new JSONObject(e8.a).toString();
    }

    public final synchronized String e() {
        return this.f10099f;
    }

    public boolean f() {
        return this.f10098e;
    }
}
