package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0287f implements InterfaceC0318g4 {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final Ag f11248b;

    public AbstractC0287f(Context context, Ag ag) {
        this.a = context.getApplicationContext();
        this.f11248b = ag;
        ag.a(this);
        C0526oa.k().n().b(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0318g4
    public final void a() {
        this.f11248b.b(this);
        C0526oa.I.m().a(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0318g4
    public final void a(Q5 q5, C0570q4 c0570q4) {
        b(q5, c0570q4);
    }

    public final Ag b() {
        return this.f11248b;
    }

    public abstract void b(Q5 q5, C0570q4 c0570q4);

    public final Context c() {
        return this.a;
    }
}
