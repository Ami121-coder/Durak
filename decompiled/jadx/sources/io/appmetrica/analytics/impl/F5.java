package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.IReporter;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;

/* loaded from: classes4.dex */
public final class F5 {
    public final C0515o a;

    /* renamed from: b, reason: collision with root package name */
    public final IReporter f10111b;

    /* renamed from: c, reason: collision with root package name */
    public Context f10112c;

    /* renamed from: d, reason: collision with root package name */
    public final E5 f10113d;

    public F5(C0515o c0515o) {
        this(c0515o, 0);
    }

    public /* synthetic */ F5(C0515o c0515o, int i4) {
        this(c0515o, AbstractC0766y1.a());
    }

    public F5(C0515o c0515o, IReporter iReporter) {
        this.a = c0515o;
        this.f10111b = iReporter;
        this.f10113d = new E5(this);
    }

    public final synchronized Context a() {
        return this.f10112c;
    }

    public final synchronized void a(Context context) {
        if (this.f10112c == null) {
            Context applicationContext = context.getApplicationContext();
            this.a.a(applicationContext);
            this.a.registerListener(this.f10113d, ActivityEvent.RESUMED, ActivityEvent.PAUSED);
            this.f10112c = applicationContext;
        }
    }
}
