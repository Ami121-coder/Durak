package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Lh implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10317b;

    public Lh(C0306fi c0306fi, String str) {
        this.f10317b = c0306fi;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10317b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).setUserProfileID(this.a);
    }
}
