package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider;
import java.util.concurrent.Executor;

/* renamed from: io.appmetrica.analytics.impl.z9, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0799z9 implements ExecutorProvider {
    public final C0411jk a;

    /* renamed from: b, reason: collision with root package name */
    public final IHandlerExecutor f12233b;

    public C0799z9() {
        C0411jk w2 = C0526oa.k().w();
        this.a = w2;
        this.f12233b = w2.b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final IHandlerExecutor getDefaultExecutor() {
        return this.a.a();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final InterruptionSafeThread getInterruptionThread(String str, String str2, Runnable runnable) {
        return new InterruptionSafeThread(runnable, (str + '-' + str2) + Application.s("ﷺ") + ThreadFactoryC0803zd.a.incrementAndGet());
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final IHandlerExecutor getModuleExecutor() {
        return this.f12233b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final Executor getReportRunnableExecutor() {
        return this.a.d();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final IHandlerExecutor getSupportIOExecutor() {
        C0411jk c0411jk = this.a;
        if (c0411jk.f11530f == null) {
            synchronized (c0411jk) {
                try {
                    if (c0411jk.f11530f == null) {
                        c0411jk.a.getClass();
                        HandlerThreadC0248db a = A9.a(Application.s("ﷻ"));
                        c0411jk.f11530f = new A9(a, a.getLooper(), new Handler(a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return c0411jk.f11530f;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    public final Executor getUiExecutor() {
        C0411jk c0411jk = this.a;
        if (c0411jk.f11532h == null) {
            synchronized (c0411jk) {
                try {
                    if (c0411jk.f11532h == null) {
                        c0411jk.a.getClass();
                        c0411jk.f11532h = new ExecutorC0360hk(new Handler(Looper.getMainLooper()));
                    }
                } finally {
                }
            }
        }
        return c0411jk.f11532h;
    }
}
