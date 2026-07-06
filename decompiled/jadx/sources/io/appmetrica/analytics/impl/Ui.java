package io.appmetrica.analytics.impl;

import android.text.TextUtils;

/* loaded from: classes4.dex */
public final class Ui extends Qg {
    public Ui(Y4 y4) {
        super(y4);
    }

    @Override // io.appmetrica.analytics.impl.Qg
    public final boolean a(Q5 q5) {
        String str = q5.f10495h;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        this.a.f10812c.j(str).b();
        return false;
    }
}
