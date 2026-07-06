package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.di, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0255di implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f11142b;

    public RunnableC0255di(C0306fi c0306fi, String str) {
        this.f11142b = c0306fi;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f11142b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportEvent(this.a);
    }
}
