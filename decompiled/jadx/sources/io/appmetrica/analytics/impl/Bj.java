package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* loaded from: classes4.dex */
public final class Bj implements Ra {
    public final /* synthetic */ PluginErrorDetails a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10004b;

    public Bj(PluginErrorDetails pluginErrorDetails, String str) {
        this.a = pluginErrorDetails;
        this.f10004b = str;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.getPluginExtension().reportError(this.a, this.f10004b);
    }
}
