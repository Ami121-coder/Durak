package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class j0 {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final k0 f12473b;

    public j0() {
        this(new J());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j0(io.appmetrica.analytics.screenshot.impl.J r3) {
        /*
            r2 = this;
            boolean r0 = r3.b()
            io.appmetrica.analytics.screenshot.impl.W r3 = r3.a()
            if (r3 == 0) goto L10
            io.appmetrica.analytics.screenshot.impl.k0 r1 = new io.appmetrica.analytics.screenshot.impl.k0
            r1.<init>(r3)
            goto L11
        L10:
            r1 = 0
        L11:
            r2.<init>(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.screenshot.impl.j0.<init>(io.appmetrica.analytics.screenshot.impl.J):void");
    }

    public j0(boolean z4, k0 k0Var) {
        this.a = z4;
        this.f12473b = k0Var;
    }

    public final k0 a() {
        return this.f12473b;
    }

    public final boolean b() {
        return this.a;
    }

    public final String toString() {
        return Application.s("ﾝ") + this.a + Application.s("ﾞ") + this.f12473b + ')';
    }
}
