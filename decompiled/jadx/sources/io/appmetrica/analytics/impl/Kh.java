package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Kh implements Runnable {
    public final /* synthetic */ C0306fi a;

    public Kh(C0306fi c0306fi) {
        this.a = c0306fi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.a;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).pauseSession();
    }
}
