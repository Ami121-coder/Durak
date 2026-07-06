package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.ci, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0229ci implements Runnable {
    public final /* synthetic */ C0306fi a;

    public RunnableC0229ci(C0306fi c0306fi) {
        this.a = c0306fi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.a;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).clearAppEnvironment();
    }
}
