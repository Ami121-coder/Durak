package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import com.google.android.play.core.common.Application;
import java.util.HashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.q3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0569q3 implements InterfaceC0795z5 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0795z5
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, String> invoke(ContentValues contentValues) {
        String asString = contentValues.getAsString(Application.s("ﳤ"));
        HashMap c2 = AbstractC0351hb.c(asString);
        if (Em.a(c2)) {
            return c2;
        }
        AbstractC0281ej.a(Application.s("ﳥ") + asString + Application.s("ﳦ"), new Object[0]);
        return null;
    }
}
