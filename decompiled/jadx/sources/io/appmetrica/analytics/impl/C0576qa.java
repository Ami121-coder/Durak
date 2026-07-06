package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.qa, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0576qa {
    public final HashMap a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11864b;

    public C0576qa() {
        this(false);
    }

    public C0576qa(boolean z4) {
        this.a = new HashMap();
        this.f11864b = z4;
    }

    public final void a(Object obj, Object obj2) {
        Collection collection = (Collection) this.a.get(obj);
        ArrayList arrayList = collection == null ? new ArrayList() : new ArrayList(collection);
        arrayList.add(obj2);
    }

    public final String toString() {
        return this.a.toString();
    }
}
