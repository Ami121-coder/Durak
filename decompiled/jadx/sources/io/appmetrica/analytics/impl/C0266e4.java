package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.ClientStorageProvider;
import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;

/* renamed from: io.appmetrica.analytics.impl.e4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0266e4 implements ClientStorageProvider {
    public final InterfaceC0661tl a;

    public C0266e4(InterfaceC0661tl interfaceC0661tl) {
        this.a = interfaceC0661tl;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ClientStorageProvider
    public final ModulePreferences modulePreferences(String str) {
        return new Xc(str, this.a);
    }
}
