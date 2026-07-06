package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Ih implements Runnable {
    public final /* synthetic */ Throwable a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10190b;

    public Ih(C0306fi c0306fi, Throwable th) {
        this.f10190b = c0306fi;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10190b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportUnhandledException(this.a);
    }
}
