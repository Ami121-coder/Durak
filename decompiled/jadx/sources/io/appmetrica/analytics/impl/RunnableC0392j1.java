package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.j1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0392j1 implements Runnable {
    public final /* synthetic */ Context a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StartupParamsCallback f11481b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f11482c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f11483d;

    public RunnableC0392j1(C0666u1 c0666u1, Context context, StartupParamsCallback startupParamsCallback, List list) {
        this.f11483d = c0666u1;
        this.a = context;
        this.f11481b = startupParamsCallback;
        this.f11482c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0790z0 c0790z0 = this.f11483d.a;
        Context applicationContext = this.a.getApplicationContext();
        c0790z0.getClass();
        C0765y0 a = C0765y0.a(applicationContext);
        a.f().a(this.f11481b, this.f11482c);
    }
}
