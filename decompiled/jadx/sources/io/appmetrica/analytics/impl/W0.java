package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class W0 implements Runnable {
    public final /* synthetic */ C0666u1 a;

    public W0(C0666u1 c0666u1) {
        this.a = c0666u1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.a).sendEventsBuffer();
    }
}
