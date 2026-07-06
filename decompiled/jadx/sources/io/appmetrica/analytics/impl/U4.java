package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public abstract class U4 {
    public final Y4 a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10635b = Application.s("隸");

    public U4(Y4 y4) {
        this.a = y4;
    }

    public final Y4 a() {
        return this.a;
    }

    public final void a(int i4) {
        if (b(i4)) {
            c();
        }
    }

    public final String b() {
        return this.f10635b;
    }

    public abstract boolean b(int i4);

    public abstract void c();
}
