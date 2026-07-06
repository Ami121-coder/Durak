package io.appmetrica.analytics.coreutils.internal.services;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrier;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import io.appmetrica.analytics.coreutils.impl.m;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* loaded from: classes4.dex */
public class WaitForActivationDelayBarrier implements ActivationBarrier {
    private long a;

    /* renamed from: b, reason: collision with root package name */
    private final SystemTimeProvider f9785b;

    /* loaded from: classes4.dex */
    public static class ActivationBarrierHelper {
        private boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        private final a f9786b;

        /* renamed from: c, reason: collision with root package name */
        private final WaitForActivationDelayBarrier f9787c;

        public ActivationBarrierHelper(Runnable runnable, WaitForActivationDelayBarrier waitForActivationDelayBarrier) {
            this.f9786b = new a(this, runnable);
            this.f9787c = waitForActivationDelayBarrier;
        }

        public void subscribeIfNeeded(long j2, ICommonExecutor iCommonExecutor) {
            if (this.a) {
                iCommonExecutor.execute(new b(this));
            } else {
                this.f9787c.subscribe(j2, iCommonExecutor, this.f9786b);
            }
        }
    }

    public WaitForActivationDelayBarrier() {
        this(new SystemTimeProvider());
    }

    WaitForActivationDelayBarrier(SystemTimeProvider systemTimeProvider) {
        this.f9785b = systemTimeProvider;
    }

    public void activate() {
        this.a = this.f9785b.currentTimeMillis();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrier
    public void subscribe(long j2, ICommonExecutor iCommonExecutor, ActivationBarrierCallback activationBarrierCallback) {
        iCommonExecutor.executeDelayed(new m(activationBarrierCallback), Math.max(j2 - (this.f9785b.currentTimeMillis() - this.a), 0L));
    }
}
