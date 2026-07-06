package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class Ec {
    public final Map a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10094b;

    public Ec(Object obj) {
        this(new HashMap(), obj);
    }

    public Ec(HashMap hashMap, Object obj) {
        this.a = hashMap;
        this.f10094b = obj;
    }

    public final Object a(Object obj) {
        Object obj2 = this.a.get(obj);
        return obj2 == null ? this.f10094b : obj2;
    }

    public final void a(Object obj, Object obj2) {
        this.a.put(obj, obj2);
    }
}
