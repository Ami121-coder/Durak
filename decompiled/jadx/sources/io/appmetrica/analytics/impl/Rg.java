package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* loaded from: classes4.dex */
public final class Rg implements InterfaceC0268e6 {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final C0189b4 f10532b;

    /* renamed from: c, reason: collision with root package name */
    public final IHandlerExecutor f10533c = C0526oa.k().w().d();

    public Rg(Context context, C0189b4 c0189b4) {
        this.a = context;
        this.f10532b = c0189b4;
    }

    public final void a(Q3 q32, Q5 q5, C0570q4 c0570q4) {
        this.f10532b.a(q32, c0570q4).a(q5, c0570q4);
        this.f10532b.a(q32.f10485b, q32.f10486c, q32.f10487d);
    }

    public final void a(Q5 q5, Bundle bundle) {
        if (q5.m()) {
            return;
        }
        this.f10533c.execute(new RunnableC0433kh(this.a, q5, bundle, this.f10532b));
    }
}
