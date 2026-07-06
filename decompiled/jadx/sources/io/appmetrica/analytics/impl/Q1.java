package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Q1 implements Runnable {
    public final /* synthetic */ InterfaceC0173ae a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0797z7 f10483b;

    public Q1(S1 s12, C0797z7 c0797z7) {
        this.a = s12;
        this.f10483b = c0797z7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.consume(this.f10483b);
    }
}
