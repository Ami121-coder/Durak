package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* loaded from: classes4.dex */
public final class Me implements Runnable {
    public final /* synthetic */ PluginErrorDetails a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10373b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Oe f10374c;

    public Me(Oe oe, PluginErrorDetails pluginErrorDetails, String str) {
        this.f10374c = oe;
        this.a = pluginErrorDetails;
        this.f10373b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Sa) this.f10374c.f10451d.get()).getPluginExtension().reportError(this.a, this.f10373b);
    }
}
