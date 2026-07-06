package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.idsync.internal.model.IdSyncConfig;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class h {
    public final ServiceContext a;

    /* renamed from: c, reason: collision with root package name */
    public final IHandlerExecutor f9864c;

    /* renamed from: d, reason: collision with root package name */
    public final n f9865d;

    /* renamed from: e, reason: collision with root package name */
    public volatile IdSyncConfig f9866e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f9867f;

    /* renamed from: b, reason: collision with root package name */
    public final long f9863b = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: g, reason: collision with root package name */
    public final C0156f f9868g = new C0156f(this);

    public h(ServiceContext serviceContext, SdkIdentifiers sdkIdentifiers) {
        this.a = serviceContext;
        this.f9864c = serviceContext.getExecutorProvider().getModuleExecutor();
        this.f9865d = new n(serviceContext, new G(serviceContext.getServiceStorageProvider().modulePreferences(Application.s("\uf688"))), sdkIdentifiers);
    }

    public static boolean a(IdSyncConfig idSyncConfig) {
        idSyncConfig.getEnabled();
        return idSyncConfig.getEnabled() && !idSyncConfig.getRequests().isEmpty();
    }

    public final synchronized void a(IdSyncConfig idSyncConfig, SdkIdentifiers sdkIdentifiers) {
        try {
            this.f9865d.f9888c = sdkIdentifiers;
            if (!kotlin.jvm.internal.p.e(this.f9866e, idSyncConfig)) {
                this.f9866e = idSyncConfig;
                if (a(idSyncConfig) && !this.f9867f) {
                    this.a.getActivationBarrier().subscribe(idSyncConfig.getLaunchDelay(), this.f9864c, new C0157g(this));
                    this.f9867f = true;
                } else if (!a(idSyncConfig) && this.f9867f) {
                    this.f9867f = false;
                    IHandlerExecutor iHandlerExecutor = this.f9864c;
                    C0156f c0156f = this.f9868g;
                    if (c0156f == null) {
                        kotlin.jvm.internal.p.w(Application.s("\uf689"));
                        c0156f = null;
                    }
                    iHandlerExecutor.remove(c0156f);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
