package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.SimpleAdvertisingIdGetter;

/* loaded from: classes4.dex */
public interface Ba extends SimpleAdvertisingIdGetter, InterfaceC0413jm {
    AdvertisingIdsHolder a();

    AdvertisingIdsHolder a(Fi fi);

    @Override // io.appmetrica.analytics.impl.InterfaceC0413jm
    /* synthetic */ void a(C0284em c0284em);

    void b(boolean z4);

    void c(boolean z4);

    AdvertisingIdsHolder getIdentifiers();

    void init();
}
