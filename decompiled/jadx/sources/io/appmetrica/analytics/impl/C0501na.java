package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;

/* renamed from: io.appmetrica.analytics.impl.na, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0501na implements InterfaceC0436kk {
    @Override // io.appmetrica.analytics.impl.InterfaceC0436kk
    public final void onCreate() {
        NetworkServiceLocator.getInstance().onCreate();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0436kk
    public final void onDestroy() {
        NetworkServiceLocator.getInstance().onDestroy();
    }
}
