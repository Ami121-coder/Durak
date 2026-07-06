package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class J {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final W f12440b;

    public J() {
        this(new S().a, new W());
    }

    public J(boolean z4, W w2) {
        this.a = z4;
        this.f12440b = w2;
    }

    public final W a() {
        return this.f12440b;
    }

    public final boolean b() {
        return this.a;
    }

    public final String toString() {
        return Application.s("ｻ") + this.a + Application.s("ｼ") + this.f12440b + ')';
    }
}
