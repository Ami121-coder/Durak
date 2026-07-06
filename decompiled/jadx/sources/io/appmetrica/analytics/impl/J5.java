package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class J5 implements Runnable {
    public final List a;

    /* renamed from: b, reason: collision with root package name */
    public final IHandlerExecutor f10248b = C0526oa.k().w().a();

    /* renamed from: c, reason: collision with root package name */
    public final WaitForActivationDelayBarrier f10249c = C0526oa.k().a();

    public J5(List list) {
        this.a = list;
    }

    public static final void a(J5 j5) {
        Iterator it = j5.a.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10249c.subscribe(TimeUnit.SECONDS.toMillis(10L), this.f10248b, new ActivationBarrierCallback() { // from class: io.appmetrica.analytics.impl.fp
            @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
            public final void onWaitFinished() {
                J5.a(J5.this);
            }
        });
    }
}
