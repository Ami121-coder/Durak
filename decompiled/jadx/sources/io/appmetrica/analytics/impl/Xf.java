package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class Xf implements Vf {
    public final /* synthetic */ C0253dg a;

    public Xf(C0253dg c0253dg) {
        this.a = c0253dg;
    }

    @Override // io.appmetrica.analytics.impl.Vf
    public final void a() {
        C0253dg c0253dg = this.a;
        Aa aa = c0253dg.f11136b;
        Wf wf = new Wf(c0253dg);
        aa.getClass();
        try {
            FutureTask futureTask = new FutureTask(new CallableC0800za(aa));
            C0526oa.I.f11763d.a.getClass();
            new InterruptionSafeThread(futureTask, Application.s("祖") + Application.s("祝") + ThreadFactoryC0803zd.a.incrementAndGet()).start();
            C0482mg c0482mg = (C0482mg) futureTask.get(5L, TimeUnit.SECONDS);
            ko.a(aa.f9927b);
            C0253dg.a(c0253dg, c0482mg, C0253dg.a(c0253dg));
        } catch (Throwable th) {
            try {
                wf.a(th);
            } finally {
                ko.a(aa.f9927b);
            }
        }
    }
}
