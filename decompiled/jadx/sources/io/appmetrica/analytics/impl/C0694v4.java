package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.ResultReceiver;

/* renamed from: io.appmetrica.analytics.impl.v4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0694v4 implements InterfaceC0318g4 {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final C0769y4 f12050b;

    /* renamed from: c, reason: collision with root package name */
    public final ResultReceiver f12051c;

    public C0694v4(Context context, C0769y4 c0769y4, C0570q4 c0570q4) {
        this.a = context;
        this.f12050b = c0769y4;
        this.f12051c = c0570q4.f11857c;
        c0769y4.a(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0318g4
    public final void a() {
        this.f12050b.b(this);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0318g4
    public final void a(Q5 q5, C0570q4 c0570q4) {
        this.f12050b.a(c0570q4.f11856b);
        this.f12050b.a(q5, this);
    }

    public final void a(T3 t32) {
        C6.a(this.f12051c, t32);
    }

    public final C0769y4 b() {
        return this.f12050b;
    }

    public final Context c() {
        return this.a;
    }

    public final ResultReceiver d() {
        return this.f12051c;
    }
}
