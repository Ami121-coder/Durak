package io.appmetrica.analytics.impl;

import android.app.Activity;

/* renamed from: io.appmetrica.analytics.impl.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0415k implements Runnable {
    public final /* synthetic */ Activity a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0465m f11535b;

    public RunnableC0415k(C0465m c0465m, Activity activity) {
        this.f11535b = c0465m;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11535b.a(this.a);
    }
}
