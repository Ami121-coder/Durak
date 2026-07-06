package io.appmetrica.analytics.impl;

import android.app.Activity;

/* renamed from: io.appmetrica.analytics.impl.h1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0341h1 implements Runnable {
    public final /* synthetic */ Activity a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11344b;

    public RunnableC0341h1(C0666u1 c0666u1, Activity activity) {
        this.f11344b = c0666u1;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1 c0666u1 = this.f11344b;
        Vk vk = c0666u1.f12025h;
        Activity activity = this.a;
        Ja ja = c0666u1.d().a;
        if (activity != null) {
            vk.f10721f.a(activity);
        }
        if (vk.f10720e.a(activity, EnumC0540p.a)) {
            ja.a(activity);
        }
    }
}
