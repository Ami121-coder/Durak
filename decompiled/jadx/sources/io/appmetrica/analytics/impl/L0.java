package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;

/* loaded from: classes4.dex */
public final class L0 {
    public final IHandlerExecutor a = C0215c4.l().g().a();

    /* renamed from: b, reason: collision with root package name */
    public final C0790z0 f10298b;

    /* renamed from: c, reason: collision with root package name */
    public final Qe f10299c;

    /* renamed from: d, reason: collision with root package name */
    public final Te f10300d;

    public L0() {
        C0790z0 c0790z0 = new C0790z0();
        this.f10298b = c0790z0;
        this.f10299c = new Qe(c0790z0);
        this.f10300d = new Te();
    }

    public static final void a(L0 l02, PluginErrorDetails pluginErrorDetails) {
        l02.f10298b.getClass();
        C0765y0 c0765y0 = C0765y0.f12195e;
        kotlin.jvm.internal.p.f(c0765y0);
        C0428kc i4 = c0765y0.f().i();
        kotlin.jvm.internal.p.f(i4);
        i4.a.getPluginExtension().reportUnhandledException(pluginErrorDetails);
    }

    public static final void a(L0 l02, PluginErrorDetails pluginErrorDetails, String str) {
        l02.f10298b.getClass();
        C0765y0 c0765y0 = C0765y0.f12195e;
        kotlin.jvm.internal.p.f(c0765y0);
        C0428kc i4 = c0765y0.f().i();
        kotlin.jvm.internal.p.f(i4);
        i4.a.getPluginExtension().reportError(pluginErrorDetails, str);
    }

    public static final void a(L0 l02, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        l02.f10298b.getClass();
        C0765y0 c0765y0 = C0765y0.f12195e;
        kotlin.jvm.internal.p.f(c0765y0);
        C0428kc i4 = c0765y0.f().i();
        kotlin.jvm.internal.p.f(i4);
        i4.a.getPluginExtension().reportError(str, str2, pluginErrorDetails);
    }

    public final void a(final PluginErrorDetails pluginErrorDetails) {
        Qe qe = this.f10299c;
        qe.a.a(null);
        qe.f10512b.a(pluginErrorDetails);
        Te te = this.f10300d;
        kotlin.jvm.internal.p.f(pluginErrorDetails);
        te.getClass();
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.lp
            @Override // java.lang.Runnable
            public final void run() {
                L0.a(L0.this, pluginErrorDetails);
            }
        });
    }

    public final void a(final PluginErrorDetails pluginErrorDetails, final String str) {
        Qe qe = this.f10299c;
        qe.a.a(null);
        qe.f10512b.a(pluginErrorDetails);
        if (qe.f10514d.a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).a) {
            Te te = this.f10300d;
            kotlin.jvm.internal.p.f(pluginErrorDetails);
            te.getClass();
            this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.mp
                @Override // java.lang.Runnable
                public final void run() {
                    L0.a(L0.this, pluginErrorDetails, str);
                }
            });
        }
    }

    public final void a(final String str, final String str2, final PluginErrorDetails pluginErrorDetails) {
        Qe qe = this.f10299c;
        qe.a.a(null);
        qe.f10513c.a(str);
        Te te = this.f10300d;
        kotlin.jvm.internal.p.f(str);
        te.getClass();
        this.a.execute(new Runnable() { // from class: io.appmetrica.analytics.impl.kp
            @Override // java.lang.Runnable
            public final void run() {
                L0.a(L0.this, str, str2, pluginErrorDetails);
            }
        });
    }
}
