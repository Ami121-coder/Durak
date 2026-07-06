package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class l0 {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12479b;

    public l0(a0 a0Var) {
        this(a0Var.b(), a0Var.a());
    }

    public l0(boolean z4, long j2) {
        this.a = z4;
        this.f12479b = j2;
    }

    public final long a() {
        return this.f12479b;
    }

    public final boolean b() {
        return this.a;
    }

    public final String toString() {
        return Application.s("ﾨ") + this.a + Application.s("ﾩ") + this.f12479b + ')';
    }
}
