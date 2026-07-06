package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Rh implements Runnable {
    public final /* synthetic */ boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10534b;

    public Rh(C0306fi c0306fi, boolean z4) {
        this.f10534b = c0306fi;
        this.a = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10534b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).setDataSendingEnabled(this.a);
    }
}
