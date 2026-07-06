package io.appmetrica.analytics.coreutils.internal.services;

import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionConditionService;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionDelayedTask;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class FirstExecutionConditionServiceImpl implements FirstExecutionConditionService {
    private final ArrayList a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private UtilityServiceConfiguration f9775b;

    /* renamed from: c, reason: collision with root package name */
    final UtilityServiceProvider f9776c;

    /* loaded from: classes4.dex */
    public static class FirstExecutionConditionChecker {
        private boolean a = false;

        /* renamed from: b, reason: collision with root package name */
        private long f9777b;

        /* renamed from: c, reason: collision with root package name */
        private long f9778c;

        /* renamed from: d, reason: collision with root package name */
        private long f9779d;

        /* renamed from: e, reason: collision with root package name */
        private final FirstExecutionDelayChecker f9780e;
        public final String tag;

        public FirstExecutionConditionChecker(UtilityServiceConfiguration utilityServiceConfiguration, FirstExecutionDelayChecker firstExecutionDelayChecker, String str) {
            this.f9780e = firstExecutionDelayChecker;
            this.f9778c = utilityServiceConfiguration == null ? 0L : utilityServiceConfiguration.getInitialConfigTime();
            this.f9777b = utilityServiceConfiguration != null ? utilityServiceConfiguration.getLastUpdateConfigTime() : 0L;
            this.f9779d = Long.MAX_VALUE;
            this.tag = str;
        }

        final void a() {
            this.a = true;
        }

        final void a(long j2) {
            this.f9779d = TimeUnit.SECONDS.toMillis(j2);
        }

        final void a(UtilityServiceConfiguration utilityServiceConfiguration) {
            this.f9778c = utilityServiceConfiguration.getInitialConfigTime();
            this.f9777b = utilityServiceConfiguration.getLastUpdateConfigTime();
        }

        final boolean b() {
            if (this.a) {
                return true;
            }
            return this.f9780e.delaySinceFirstStartupWasPassed(this.f9778c, this.f9777b, this.f9779d);
        }
    }

    /* loaded from: classes4.dex */
    public static class FirstExecutionDelayChecker {
        public boolean delaySinceFirstStartupWasPassed(long j2, long j4, long j5) {
            return j4 - j2 >= j5;
        }
    }

    /* loaded from: classes4.dex */
    public static class FirstExecutionHandler implements FirstExecutionDelayedTask {
        private final FirstExecutionConditionChecker a;

        /* renamed from: b, reason: collision with root package name */
        private final WaitForActivationDelayBarrier.ActivationBarrierHelper f9781b;

        /* renamed from: c, reason: collision with root package name */
        private final ICommonExecutor f9782c;

        private FirstExecutionHandler(ICommonExecutor iCommonExecutor, WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, FirstExecutionConditionChecker firstExecutionConditionChecker) {
            this.f9781b = activationBarrierHelper;
            this.a = firstExecutionConditionChecker;
            this.f9782c = iCommonExecutor;
        }

        /* synthetic */ FirstExecutionHandler(ICommonExecutor iCommonExecutor, WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, FirstExecutionConditionChecker firstExecutionConditionChecker, int i4) {
            this(iCommonExecutor, activationBarrierHelper, firstExecutionConditionChecker);
        }

        public boolean canExecute() {
            boolean b2 = this.a.b();
            if (b2) {
                this.a.a();
            }
            return b2;
        }

        @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionDelayedTask
        public void setInitialDelaySeconds(long j2) {
            this.a.a(j2);
        }

        @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionDelayedTask
        public boolean tryExecute(long j2) {
            if (!this.a.b()) {
                return false;
            }
            this.f9781b.subscribeIfNeeded(TimeUnit.SECONDS.toMillis(j2), this.f9782c);
            this.a.a();
            return true;
        }

        public void updateConfig(UtilityServiceConfiguration utilityServiceConfiguration) {
            this.a.a(utilityServiceConfiguration);
        }
    }

    public FirstExecutionConditionServiceImpl(UtilityServiceProvider utilityServiceProvider) {
        this.f9776c = utilityServiceProvider;
    }

    final synchronized FirstExecutionHandler a(ICommonExecutor iCommonExecutor, WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, FirstExecutionConditionChecker firstExecutionConditionChecker) {
        FirstExecutionHandler firstExecutionHandler;
        firstExecutionHandler = new FirstExecutionHandler(iCommonExecutor, activationBarrierHelper, firstExecutionConditionChecker, 0);
        this.a.add(firstExecutionHandler);
        return firstExecutionHandler;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionConditionService
    public synchronized FirstExecutionDelayedTask createDelayedTask(String str, ICommonExecutor iCommonExecutor, Runnable runnable) {
        return a(iCommonExecutor, new WaitForActivationDelayBarrier.ActivationBarrierHelper(runnable, this.f9776c.getActivationBarrier()), new FirstExecutionConditionChecker(this.f9775b, new FirstExecutionDelayChecker(), str));
    }

    public void updateConfig(UtilityServiceConfiguration utilityServiceConfiguration) {
        ArrayList arrayList;
        synchronized (this) {
            this.f9775b = utilityServiceConfiguration;
            arrayList = new ArrayList(this.a);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((FirstExecutionHandler) it.next()).updateConfig(utilityServiceConfiguration);
        }
    }
}
