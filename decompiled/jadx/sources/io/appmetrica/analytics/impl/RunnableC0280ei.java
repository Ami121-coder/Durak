package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.ei, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0280ei implements Runnable {
    public final /* synthetic */ String a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11207b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0306fi f11208c;

    public RunnableC0280ei(C0306fi c0306fi, String str, String str2) {
        this.f11208c = c0306fi;
        this.a = str;
        this.f11207b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f11208c;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportEvent(this.a, this.f11207b);
    }
}
