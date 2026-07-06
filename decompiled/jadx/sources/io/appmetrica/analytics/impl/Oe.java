package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;

/* loaded from: classes4.dex */
public final class Oe implements IPluginReporter {
    public final Re a = new Re();

    /* renamed from: b, reason: collision with root package name */
    public final Se f10449b = new Se();

    /* renamed from: c, reason: collision with root package name */
    public final IHandlerExecutor f10450c = C0215c4.l().g().a();

    /* renamed from: d, reason: collision with root package name */
    public final Provider f10451d;

    public Oe(Provider<Sa> provider) {
        this.f10451d = provider;
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        Re re = this.a;
        re.a.a(pluginErrorDetails);
        if (re.f10531c.a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).a) {
            this.f10449b.getClass();
            this.f10450c.execute(new Me(this, pluginErrorDetails, str));
        }
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.a.f10530b.a(str);
        this.f10449b.getClass();
        this.f10450c.execute(new Ne(this, str, str2, pluginErrorDetails));
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        this.a.a.a(pluginErrorDetails);
        this.f10449b.getClass();
        this.f10450c.execute(new Le(this, pluginErrorDetails));
    }
}
