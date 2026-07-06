package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.b0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0185b0 {
    public final C0790z0 a;

    /* renamed from: b, reason: collision with root package name */
    public final Vk f10954b;

    /* renamed from: c, reason: collision with root package name */
    public final S3 f10955c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10956d = TimeUnit.SECONDS.toMillis(10);

    public C0185b0(C0790z0 c0790z0, Vk vk, S3 s32) {
        this.a = c0790z0;
        this.f10954b = vk;
        this.f10955c = s32;
    }

    public static final void a(C0185b0 c0185b0, Context context, AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        c0185b0.a.getClass();
        C0765y0 a = C0765y0.a(context);
        a.f().a(appMetricaLibraryAdapterConfig);
        C0215c4.l().f11002c.a().execute(new RunnableC0741x1(a.a));
    }

    public final synchronized void a(final Context context, final AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        this.a.getClass();
        if (C0790z0.a()) {
            return;
        }
        LoggerStorage.getMainPublicOrAnonymousLogger().info(Application.s("\ufae6"), new Object[0]);
        this.f10954b.a();
        this.a.getClass();
        C0765y0 a = C0765y0.a(context);
        a.f12200d.a(null, a);
        IHandlerExecutor a3 = this.f10955c.a();
        ((A9) a3).f9925b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.dq
            @Override // java.lang.Runnable
            public final void run() {
                C0185b0.a(C0185b0.this, context, appMetricaLibraryAdapterConfig);
            }
        });
        this.a.getClass();
        C0790z0.b();
    }
}
