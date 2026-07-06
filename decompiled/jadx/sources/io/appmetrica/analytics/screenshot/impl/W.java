package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class W {
    public final C0818e a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f12453b;

    /* renamed from: c, reason: collision with root package name */
    public final C0829p f12454c;

    public W() {
        this(new C0818e(), new a0(), new C0829p());
    }

    public W(C0818e c0818e, a0 a0Var, C0829p c0829p) {
        this.a = c0818e;
        this.f12453b = a0Var;
        this.f12454c = c0829p;
    }

    public final C0818e a() {
        return this.a;
    }

    public final C0829p b() {
        return this.f12454c;
    }

    public final a0 c() {
        return this.f12453b;
    }

    public final String toString() {
        return Application.s("ﾆ") + this.a + Application.s("ﾇ") + this.f12453b + Application.s("ﾈ") + this.f12454c + ')';
    }
}
