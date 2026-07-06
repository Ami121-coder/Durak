package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* renamed from: io.appmetrica.analytics.impl.v0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0690v0 implements Ca {
    public final Handler a;

    /* renamed from: b, reason: collision with root package name */
    public final IHandlerExecutor f12046b;

    /* renamed from: c, reason: collision with root package name */
    public final C0292f4 f12047c;

    public C0690v0() {
        IHandlerExecutor a = C0215c4.l().g().a();
        this.f12046b = a;
        this.a = a.getHandler();
        this.f12047c = new C0292f4();
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final C0292f4 a() {
        return this.f12047c;
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final void a(AppMetricaConfig appMetricaConfig, Ua ua) {
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final Handler b() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final T1 c() {
        return new T1();
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final C0452lb d() {
        return new C0452lb();
    }

    @Override // io.appmetrica.analytics.impl.Ca
    public final ICommonExecutor getDefaultExecutor() {
        return this.f12046b;
    }
}
