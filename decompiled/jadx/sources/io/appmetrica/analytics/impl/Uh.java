package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;

/* loaded from: classes4.dex */
public final class Uh implements Runnable {
    public final /* synthetic */ ModuleEvent a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10674b;

    public Uh(C0306fi c0306fi, ModuleEvent moduleEvent) {
        this.f10674b = c0306fi;
        this.a = moduleEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10674b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportEvent(this.a);
    }
}
