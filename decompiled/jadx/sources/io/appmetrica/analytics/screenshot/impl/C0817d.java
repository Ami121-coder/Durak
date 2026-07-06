package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;

/* renamed from: io.appmetrica.analytics.screenshot.impl.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0817d implements T {
    public final ClientContext a;

    /* renamed from: b, reason: collision with root package name */
    public final U f12463b;

    /* renamed from: c, reason: collision with root package name */
    public volatile C0823j f12464c;

    /* renamed from: d, reason: collision with root package name */
    public final z6.f f12465d = kotlin.d.b(new C0814a(this));

    public C0817d(ClientContext clientContext, U u2) {
        this.a = clientContext;
        this.f12463b = u2;
    }

    public static final Activity.ScreenCaptureCallback d(C0817d c0817d) {
        return x6.d.a(c0817d.f12465d.getValue());
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a() {
        if (AndroidUtils.isApiAchieved(34)) {
            this.a.getActivityLifecycleRegistry().registerListener(new C0816c(this), ActivityEvent.STARTED, ActivityEvent.STOPPED);
        }
    }

    @Override // io.appmetrica.analytics.screenshot.impl.T
    public final void a(C0826m c0826m) {
        this.f12464c = c0826m != null ? c0826m.a : null;
    }

    public final String b() {
        return Application.s("ﾕ");
    }
}
