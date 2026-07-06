package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Sm extends Bi {
    public Sm(Context context, String str) {
        super(context, str, Application.s("良"));
    }

    @Override // io.appmetrica.analytics.impl.Bi
    public final Object a(int i4) {
        return this.a.getResources().getStringArray(i4);
    }

    public final String[] b(int i4) {
        return this.a.getResources().getStringArray(i4);
    }
}
