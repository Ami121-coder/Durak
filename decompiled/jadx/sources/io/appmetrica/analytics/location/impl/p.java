package io.appmetrica.analytics.location.impl;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public final class p {
    public i a;

    /* renamed from: b, reason: collision with root package name */
    public final m f12274b;

    /* renamed from: c, reason: collision with root package name */
    public final h f12275c;

    /* renamed from: d, reason: collision with root package name */
    public final List f12276d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f12277e = new HashMap();

    public p(List list, i iVar) {
        this.f12276d = list;
        this.a = iVar;
        m mVar = new m();
        this.f12274b = mVar;
        this.f12275c = new h(mVar);
    }

    public final m a() {
        return this.f12274b;
    }
}
