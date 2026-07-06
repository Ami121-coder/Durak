package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.c5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0216c5 {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final R4 f11022b;

    /* renamed from: c, reason: collision with root package name */
    public final C0760xk f11023c = C0526oa.k().B();

    public C0216c5(Context context, R4 r4) {
        this.a = context;
        this.f11022b = r4;
    }

    public final Ve a() {
        return new Ve(this.f11023c.b(this.a, this.f11022b));
    }
}
