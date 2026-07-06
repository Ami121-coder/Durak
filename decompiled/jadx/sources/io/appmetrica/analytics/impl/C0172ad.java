package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleObserver;

/* renamed from: io.appmetrica.analytics.impl.ad, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0172ad implements ModuleServiceLifecycleController {
    public final K1 a;

    public C0172ad(K1 k12) {
        this.a = k12;
    }

    public static final void a(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onFirstClientConnected();
    }

    public static final void b(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onAllClientsDisconnected();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController
    public final void registerObserver(final ModuleServiceLifecycleObserver moduleServiceLifecycleObserver) {
        this.a.b(new J1() { // from class: io.appmetrica.analytics.impl.bq
            @Override // io.appmetrica.analytics.impl.J1
            public final void a(Intent intent) {
                C0172ad.a(ModuleServiceLifecycleObserver.this, intent);
            }
        });
        this.a.a(new J1() { // from class: io.appmetrica.analytics.impl.cq
            @Override // io.appmetrica.analytics.impl.J1
            public final void a(Intent intent) {
                C0172ad.b(ModuleServiceLifecycleObserver.this, intent);
            }
        });
    }
}
