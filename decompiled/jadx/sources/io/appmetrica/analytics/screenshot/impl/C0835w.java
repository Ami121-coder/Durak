package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import java.util.List;

/* renamed from: io.appmetrica.analytics.screenshot.impl.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0835w implements InterfaceC0822i {
    public final ClientContext a;

    /* renamed from: b, reason: collision with root package name */
    public final U f12489b;

    public C0835w(ClientContext clientContext, U u2) {
        this.a = clientContext;
        this.f12489b = u2;
    }

    @Override // io.appmetrica.analytics.screenshot.impl.InterfaceC0822i
    public final List<T> a() {
        return a7.r.m(new T[]{new C0817d(this.a, this.f12489b), new C0834v(this.a, this.f12489b), new g0(this.a, this.f12489b)});
    }
}
