package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.bi, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0203bi implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10980b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10981c;

    public RunnableC0203bi(C0306fi c0306fi, String str, String str2) {
        this.f10981c = c0306fi;
        this.a = str;
        this.f10980b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10981c;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).putAppEnvironmentValue(this.a, this.f10980b);
    }
}
