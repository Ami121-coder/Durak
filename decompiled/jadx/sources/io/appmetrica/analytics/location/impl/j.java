package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.CacheArguments;

/* loaded from: classes4.dex */
public final class j implements Runnable {
    public final /* synthetic */ i a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f12259b;

    public j(k kVar, i iVar) {
        this.f12259b = kVar;
        this.a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f12259b.f12261c;
        i iVar = this.a;
        pVar.a = iVar;
        CacheArguments cacheArguments = iVar.f12258b;
        pVar.f12274b.updateCacheControl(cacheArguments.getRefreshPeriod(), cacheArguments.getOutdatedTimeInterval());
    }
}
