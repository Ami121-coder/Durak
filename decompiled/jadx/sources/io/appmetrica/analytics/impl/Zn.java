package io.appmetrica.analytics.impl;

import android.text.TextUtils;

/* loaded from: classes4.dex */
public final class Zn extends Qg {
    public Zn(Y4 y4) {
        super(y4);
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        String j2 = this.a.f10812c.j();
        String str = q5.f10495h;
        this.a.f10812c.j(str).b();
        if (TextUtils.equals(j2, str)) {
            return false;
        }
        this.a.a(N3.o());
        return false;
    }
}
