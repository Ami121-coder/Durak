package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class N0 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10384b;

    public N0(C0666u1 c0666u1, String str) {
        this.f10384b = c0666u1;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10384b.d().f11566b.a(this.a, false);
    }
}
