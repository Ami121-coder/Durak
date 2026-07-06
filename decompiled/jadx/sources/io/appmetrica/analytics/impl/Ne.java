package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* loaded from: classes4.dex */
public final class Ne implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10403b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PluginErrorDetails f10404c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Oe f10405d;

    public Ne(Oe oe, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f10405d = oe;
        this.a = str;
        this.f10403b = str2;
        this.f10404c = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Sa) this.f10405d.f10451d.get()).getPluginExtension().reportError(this.a, this.f10403b, this.f10404c);
    }
}
