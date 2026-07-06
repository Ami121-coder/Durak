package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Zd implements ro {
    public final String a;

    public Zd(String str) {
        this.a = str;
    }

    @Override // io.appmetrica.analytics.impl.ro
    public final po a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return new po(this, true, "");
        }
        return new po(this, false, this.a + Application.s("頻"));
    }
}
