package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class X2 extends Bi {
    public X2(Context context, String str) {
        super(context, str, Application.s("祈"));
    }

    @Override // io.appmetrica.analytics.impl.Bi
    public final Object a(int i4) {
        return Boolean.valueOf(this.a.getResources().getBoolean(i4));
    }

    public final Boolean b(int i4) {
        return Boolean.valueOf(this.a.getResources().getBoolean(i4));
    }
}
