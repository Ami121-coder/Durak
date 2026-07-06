package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Vg extends Qg {

    /* renamed from: b, reason: collision with root package name */
    public final wo f10713b;

    public Vg(Y4 y4) {
        this(y4, y4.u());
    }

    public Vg(Y4 y4, wo woVar) {
        super(y4);
        this.f10713b = woVar;
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        Y4 y4 = this.a;
        if (this.f10713b.c()) {
            return false;
        }
        if (!this.f10713b.d()) {
            C0450l9 c0450l9 = y4.f10823n;
            c0450l9.f11604c.b(Q5.a(q5, EnumC0222cb.A));
        }
        wo woVar = this.f10713b;
        synchronized (woVar) {
            xo xoVar = woVar.a;
            xoVar.a(xoVar.a().put(Application.s("拓"), true));
        }
        return false;
    }
}
