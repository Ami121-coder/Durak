package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.n0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0491n0 implements Runnable {
    public final /* synthetic */ C0541p0 a;

    public RunnableC0491n0(C0541p0 c0541p0) {
        this.a = c0541p0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0541p0 c0541p0 = this.a;
        synchronized (c0541p0) {
            if (c0541p0.a != null && c0541p0.a()) {
                try {
                    c0541p0.f11801d = null;
                    c0541p0.a.unbindService(c0541p0.f11807j);
                } catch (Throwable unused) {
                }
            }
            c0541p0.f11801d = null;
        }
    }
}
