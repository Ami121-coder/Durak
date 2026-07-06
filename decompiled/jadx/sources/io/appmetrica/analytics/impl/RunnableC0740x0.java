package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.x0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0740x0 implements Runnable {
    public final /* synthetic */ C0765y0 a;

    public RunnableC0740x0(C0765y0 c0765y0) {
        this.a = c0765y0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0215c4.l().f11002c.a().executeDelayed(new RunnableC0716w1(this.a.a), TimeUnit.SECONDS.toMillis(5L));
    }
}
