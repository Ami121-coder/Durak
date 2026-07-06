package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.m5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0471m5 implements Runnable {
    public final /* synthetic */ InterfaceC0173ae a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0496n5 f11646b;

    public RunnableC0471m5(C0496n5 c0496n5, InterfaceC0173ae interfaceC0173ae) {
        this.f11646b = c0496n5;
        this.a = interfaceC0173ae;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f11646b) {
            try {
                C0496n5 c0496n5 = this.f11646b;
                Object obj = c0496n5.a;
                if (obj == null) {
                    c0496n5.f11691b.add(this.a);
                } else {
                    this.a.consume(obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
