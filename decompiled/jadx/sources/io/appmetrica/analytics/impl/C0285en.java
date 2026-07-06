package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.en, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0285en implements InterfaceC0639t {

    /* renamed from: b, reason: collision with root package name */
    public final C0689v f11236b;
    public final C0664u a = new C0664u();

    /* renamed from: c, reason: collision with root package name */
    public final z6.f f11237c = kotlin.d.b(new C0260dn(this));

    public C0285en(Context context) {
        this.f11236b = new C0689v(context);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0639t
    public final Map<String, String> a(Map<String, String> map) {
        map.putAll((Map) this.f11237c.getValue());
        return map;
    }
}
