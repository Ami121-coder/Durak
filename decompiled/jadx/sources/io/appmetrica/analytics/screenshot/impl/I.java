package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import java.util.List;

/* loaded from: classes4.dex */
public final class I implements InterfaceC0822i {
    public final ClientContext a;

    /* renamed from: b, reason: collision with root package name */
    public final U f12439b;

    public I(ClientContext clientContext, U u2) {
        this.a = clientContext;
        this.f12439b = u2;
    }

    @Override // io.appmetrica.analytics.screenshot.impl.InterfaceC0822i
    public final List<T> a() {
        return a7.r.m(new T[]{new C0834v(this.a, this.f12439b), new g0(this.a, this.f12439b)});
    }
}
