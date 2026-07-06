package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class a0 {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12462b;

    public a0() {
        this(new P().a, new P().f12447b);
    }

    public a0(boolean z4, long j2) {
        this.a = z4;
        this.f12462b = j2;
    }

    public final long a() {
        return this.f12462b;
    }

    public final boolean b() {
        return this.a;
    }

    public final String toString() {
        return Application.s("ﾍ") + this.a + Application.s("ﾎ") + this.f12462b + ')';
    }
}
