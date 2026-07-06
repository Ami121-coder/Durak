package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ConfigProvider;

/* renamed from: io.appmetrica.analytics.impl.zb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0801zb implements ConfigProvider {
    public final Y4 a;

    /* renamed from: b, reason: collision with root package name */
    public final z6.f f12234b = kotlin.d.b(new C0776yb(this));

    public C0801zb(Y4 y4) {
        this.a = y4;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.ConfigProvider
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0408jh getConfig() {
        return (C0408jh) this.f12234b.getValue();
    }
}
