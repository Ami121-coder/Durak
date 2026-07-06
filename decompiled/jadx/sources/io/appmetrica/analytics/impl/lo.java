package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* loaded from: classes4.dex */
public final class lo implements La {
    @Override // io.appmetrica.analytics.impl.La
    public final String a(Context context) {
        IdentifiersResult q4 = new Ue(C0215c4.l().c(context).a(context)).q();
        if (TextUtils.isEmpty(q4.id)) {
            return null;
        }
        return q4.id;
    }
}
