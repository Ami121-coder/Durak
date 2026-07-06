package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.screenshot.impl.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0814a extends Lambda implements l7.a {
    public final /* synthetic */ C0817d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0814a(C0817d c0817d) {
        super(0);
        this.a = c0817d;
    }

    public static final void a(C0817d c0817d) {
        ((C0836x) c0817d.f12463b).a(Application.s("ﾏ"));
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Activity.ScreenCaptureCallback invoke() {
        return new x6.a(this.a);
    }
}
