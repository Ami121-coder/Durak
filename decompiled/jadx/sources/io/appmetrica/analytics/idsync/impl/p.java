package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;

/* loaded from: classes4.dex */
public final class p implements s {
    public final ServiceContext a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9894b = Application.s("\uf68b");

    public p(ServiceContext serviceContext) {
        this.a = serviceContext;
    }

    @Override // io.appmetrica.analytics.idsync.impl.s
    public final void a(String str, SdkIdentifiers sdkIdentifiers) {
        this.a.getSelfReporter().reportEvent(this.f9894b, str);
    }
}
