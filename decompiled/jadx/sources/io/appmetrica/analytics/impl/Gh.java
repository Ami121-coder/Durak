package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Gh implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f10159b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10160c;

    public Gh(C0306fi c0306fi, String str, Throwable th) {
        this.f10160c = c0306fi;
        this.a = str;
        this.f10159b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10160c;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportError(this.a, this.f10159b);
    }
}
