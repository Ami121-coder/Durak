package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceConfiguration;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;

/* renamed from: io.appmetrica.analytics.impl.io, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0389io implements InterfaceC0413jm {
    public final UtilityServiceProvider a;

    public C0389io(UtilityServiceProvider utilityServiceProvider) {
        this.a = utilityServiceProvider;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0413jm
    public final void a(C0284em c0284em) {
        this.a.updateConfiguration(new UtilityServiceConfiguration(c0284em.f11231v, c0284em.f11230u));
    }
}
