package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class T0 implements Runnable {
    public final /* synthetic */ boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10572b;

    public T0(C0666u1 c0666u1, boolean z4) {
        this.f10572b = c0666u1;
        this.a = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0790z0 c0790z0 = this.f10572b.a;
        boolean z4 = this.a;
        c0790z0.getClass();
        C0765y0.c().setDataSendingEnabled(z4);
    }
}
