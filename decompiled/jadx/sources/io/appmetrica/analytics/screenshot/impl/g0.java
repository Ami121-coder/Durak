package io.appmetrica.analytics.screenshot.impl;

import android.os.Handler;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;

/* loaded from: classes4.dex */
public final class g0 implements T {
    public final ClientContext a;

    /* renamed from: b, reason: collision with root package name */
    public final U f12466b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f12467c;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f12468d;

    /* renamed from: e, reason: collision with root package name */
    public volatile C0827n f12469e;

    /* renamed from: f, reason: collision with root package name */
    public final d0 f12470f = new d0(this);

    public g0(ClientContext clientContext, U u2) {
        this.a = clientContext;
        this.f12466b = u2;
        this.f12467c = clientContext.getClientExecutorProvider().getDefaultExecutor().getHandler();
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a() {
        this.a.getActivityLifecycleRegistry().registerListener(new f0(this), ActivityEvent.RESUMED, ActivityEvent.PAUSED);
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a(C0826m c0826m) {
        this.f12469e = c0826m != null ? c0826m.f12480b : null;
    }

    public final String b() {
        return Application.s("ﾗ");
    }
}
