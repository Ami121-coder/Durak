package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;

/* loaded from: classes4.dex */
public final class Th implements Runnable {
    public final /* synthetic */ ReporterConfig a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10610b;

    public Th(C0306fi c0306fi, ReporterConfig reporterConfig) {
        this.f10610b = c0306fi;
        this.a = reporterConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10610b;
        ReporterConfig reporterConfig = this.a;
        C0790z0 c0790z0 = c0306fi.a;
        Context context = c0306fi.f11299d;
        c0790z0.getClass();
        C0765y0.a(context).f().a(reporterConfig);
    }
}
