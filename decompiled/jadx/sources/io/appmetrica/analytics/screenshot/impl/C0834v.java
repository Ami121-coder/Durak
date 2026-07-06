package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;

/* renamed from: io.appmetrica.analytics.screenshot.impl.v, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0834v implements T {
    public final ClientContext a;

    /* renamed from: b, reason: collision with root package name */
    public final U f12486b;

    /* renamed from: c, reason: collision with root package name */
    public volatile C0824k f12487c;

    /* renamed from: d, reason: collision with root package name */
    public final Z f12488d;

    public C0834v(ClientContext clientContext, U u2) {
        this.a = clientContext;
        this.f12486b = u2;
        this.f12488d = new Z(clientContext, new C0831s(this));
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a() {
        this.a.getActivityLifecycleRegistry().registerListener(new C0833u(this), ActivityEvent.RESUMED, ActivityEvent.PAUSED);
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a(C0826m c0826m) {
        this.f12487c = c0826m != null ? c0826m.f12481c : null;
        this.f12488d.f12461c = this.f12487c;
    }

    public final String b() {
        return Application.s("ﾻ");
    }
}
