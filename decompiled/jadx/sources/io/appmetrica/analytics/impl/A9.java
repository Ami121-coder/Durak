package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class A9 implements IHandlerExecutor {
    public final Looper a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f9925b;

    /* renamed from: c, reason: collision with root package name */
    public final HandlerThreadC0248db f9926c;

    public A9(HandlerThreadC0248db handlerThreadC0248db) {
        this(handlerThreadC0248db, handlerThreadC0248db.getLooper(), new Handler(handlerThreadC0248db.getLooper()));
    }

    public A9(HandlerThreadC0248db handlerThreadC0248db, Looper looper, Handler handler) {
        this.f9926c = handlerThreadC0248db;
        this.a = looper;
        this.f9925b = handler;
    }

    public A9(String str) {
        this(a(str));
    }

    public static HandlerThreadC0248db a(String str) {
        HandlerThreadC0248db handlerThreadC0248db = new HandlerThreadC0248db(str + Application.s("\uf6bf") + ThreadFactoryC0803zd.a.incrementAndGet());
        handlerThreadC0248db.start();
        return handlerThreadC0248db;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f9925b.post(runnable);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void executeDelayed(Runnable runnable, long j2) {
        this.f9925b.postDelayed(runnable, TimeUnit.MILLISECONDS.toMillis(j2));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void executeDelayed(Runnable runnable, long j2, TimeUnit timeUnit) {
        this.f9925b.postDelayed(runnable, timeUnit.toMillis(j2));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor
    public final Handler getHandler() {
        return this.f9925b;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor
    public final Looper getLooper() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final boolean isRunning() {
        boolean z4;
        HandlerThreadC0248db handlerThreadC0248db = this.f9926c;
        synchronized (handlerThreadC0248db) {
            z4 = handlerThreadC0248db.a;
        }
        return z4;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void remove(Runnable runnable) {
        this.f9925b.removeCallbacks(runnable);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final void removeAll() {
        this.f9925b.removeCallbacksAndMessages(null);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread
    public final void stopRunning() {
        HandlerThreadC0248db handlerThreadC0248db = this.f9926c;
        synchronized (handlerThreadC0248db) {
            handlerThreadC0248db.a = false;
            handlerThreadC0248db.interrupt();
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor
    public final <T> Future<T> submit(Callable<T> callable) {
        FutureTask futureTask = new FutureTask(callable);
        this.f9925b.post(futureTask);
        return futureTask;
    }
}
