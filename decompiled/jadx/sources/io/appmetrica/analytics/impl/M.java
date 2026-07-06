package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;

/* loaded from: classes4.dex */
public final class M implements Provider {
    public final /* synthetic */ Context a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fi f10335b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N f10336c;

    public M(N n4, Context context, Fi fi) {
        this.f10336c = n4;
        this.a = context;
        this.f10335b = fi;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    public final Object get() {
        return this.f10336c.a.a(this.a, this.f10335b);
    }
}
