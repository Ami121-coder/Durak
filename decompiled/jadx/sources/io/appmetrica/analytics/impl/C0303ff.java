package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.ff, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0303ff implements InterfaceC0795z5 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0795z5
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0556pf invoke(ContentValues contentValues) {
        String asString = contentValues.getAsString(Application.s("ﮂ"));
        if (TextUtils.isEmpty(asString)) {
            AbstractC0281ej.a(Application.s("ﮃ"), new Object[0]);
            return null;
        }
        if (ParseUtils.parseLong(asString) == null) {
            AbstractC0281ej.a(Application.s("ﮄ"), new Object[0]);
            return null;
        }
        try {
            String asString2 = contentValues.getAsString(Application.s("ﮅ"));
            if (TextUtils.isEmpty(asString2)) {
                AbstractC0281ej.a(Application.s("ﮆ"), new Object[0]);
                return null;
            }
            JSONObject jSONObject = new JSONObject(asString2);
            if (jSONObject.length() == 0) {
                AbstractC0281ej.a(Application.s("ﮇ"), new Object[0]);
                return null;
            }
            AbstractC0281ej.a(Application.s("ﮈ"), asString, jSONObject);
            return new C0556pf(asString, jSONObject, true, false, T7.f10595e);
        } catch (Throwable th) {
            ImportantLogger.INSTANCE.info(Application.s("ﮋ"), String.format(Application.s("ﮉ"), new Object[0]) + Application.s("ﮊ") + StringUtils.throwableToString(th), new Object[0]);
            return null;
        }
    }
}
