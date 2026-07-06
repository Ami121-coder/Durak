package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class U0 implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10631b;

    public U0(C0666u1 c0666u1, String str) {
        this.f10631b = c0666u1;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0790z0 c0790z0 = this.f10631b.a;
        String str = this.a;
        c0790z0.getClass();
        C0765y0.c().setUserProfileID(str);
    }
}
