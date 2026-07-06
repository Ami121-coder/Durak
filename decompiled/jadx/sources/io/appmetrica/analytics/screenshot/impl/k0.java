package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class k0 {
    public final h0 a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f12476b;

    /* renamed from: c, reason: collision with root package name */
    public final i0 f12477c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public k0(io.appmetrica.analytics.screenshot.impl.W r5) {
        /*
            r4 = this;
            io.appmetrica.analytics.screenshot.impl.e r0 = r5.a()
            r1 = 0
            if (r0 == 0) goto Ld
            io.appmetrica.analytics.screenshot.impl.h0 r2 = new io.appmetrica.analytics.screenshot.impl.h0
            r2.<init>(r0)
            goto Le
        Ld:
            r2 = r1
        Le:
            io.appmetrica.analytics.screenshot.impl.a0 r0 = r5.c()
            if (r0 == 0) goto L1a
            io.appmetrica.analytics.screenshot.impl.l0 r3 = new io.appmetrica.analytics.screenshot.impl.l0
            r3.<init>(r0)
            goto L1b
        L1a:
            r3 = r1
        L1b:
            io.appmetrica.analytics.screenshot.impl.p r5 = r5.b()
            if (r5 == 0) goto L26
            io.appmetrica.analytics.screenshot.impl.i0 r1 = new io.appmetrica.analytics.screenshot.impl.i0
            r1.<init>(r5)
        L26:
            r4.<init>(r2, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.screenshot.impl.k0.<init>(io.appmetrica.analytics.screenshot.impl.W):void");
    }

    public k0(h0 h0Var, l0 l0Var, i0 i0Var) {
        this.a = h0Var;
        this.f12476b = l0Var;
        this.f12477c = i0Var;
    }

    public final h0 a() {
        return this.a;
    }

    public final i0 b() {
        return this.f12477c;
    }

    public final l0 c() {
        return this.f12476b;
    }

    public final String toString() {
        return Application.s("ﾡ") + this.a + Application.s("ﾢ") + this.f12476b + Application.s("ﾣ") + this.f12477c + ')';
    }
}
