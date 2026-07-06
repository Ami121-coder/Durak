package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class G {
    public final ModulePreferences a;

    /* renamed from: b, reason: collision with root package name */
    public final F f9845b = new F();

    /* renamed from: c, reason: collision with root package name */
    public final String f9846c = Application.s("\uf676");

    /* renamed from: d, reason: collision with root package name */
    public final Map f9847d = kotlin.collections.c.B(a());

    public G(ModulePreferences modulePreferences) {
        this.a = modulePreferences;
    }

    public final LinkedHashMap a() {
        List<E> model = this.f9845b.toModel(this.a.getString(this.f9846c, null));
        LinkedHashMap linkedHashMap = new LinkedHashMap(r7.i.d(kotlin.collections.c.f(a7.r.u(model, 10)), 16));
        for (Object obj : model) {
            linkedHashMap.put(((E) obj).a, obj);
        }
        return linkedHashMap;
    }
}
