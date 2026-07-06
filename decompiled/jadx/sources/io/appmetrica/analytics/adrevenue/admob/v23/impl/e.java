package io.appmetrica.analytics.adrevenue.admob.v23.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenue;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;

/* loaded from: classes4.dex */
public abstract class e implements ModuleAdRevenueProcessor {
    protected final b a;

    /* renamed from: b, reason: collision with root package name */
    public final ClientContext f9556b;

    public e(b bVar, ClientContext clientContext) {
        this.a = bVar;
        this.f9556b = clientContext;
    }

    public final void a(ModuleAdRevenue moduleAdRevenue) {
        this.f9556b.getInternalClientModuleFacade().reportAdRevenue(moduleAdRevenue);
        LoggerStorage.getMainPublicOrAnonymousLogger().info(Application.s("\uf4b5"), new Object[0]);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor
    public final String getDescription() {
        return Application.s("\uf4b6");
    }
}
