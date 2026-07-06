package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Hh implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10178b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Throwable f10179c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10180d;

    public Hh(C0306fi c0306fi, String str, String str2, Throwable th) {
        this.f10180d = c0306fi;
        this.a = str;
        this.f10178b = str2;
        this.f10179c = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10180d;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportError(this.a, this.f10178b, this.f10179c);
    }
}
