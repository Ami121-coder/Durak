package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* loaded from: classes4.dex */
public final class Le implements Runnable {
    public final /* synthetic */ PluginErrorDetails a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Oe f10313b;

    public Le(Oe oe, PluginErrorDetails pluginErrorDetails) {
        this.f10313b = oe;
        this.a = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Sa) this.f10313b.f10451d.get()).getPluginExtension().reportUnhandledException(this.a);
    }
}
