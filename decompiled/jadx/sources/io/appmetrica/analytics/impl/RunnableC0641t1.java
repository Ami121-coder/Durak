package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.t1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0641t1 implements Runnable {
    public final /* synthetic */ Throwable a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11960b;

    public RunnableC0641t1(C0666u1 c0666u1, Throwable th) {
        this.f11960b = c0666u1;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f11960b).reportUnhandledException(this.a);
    }
}
