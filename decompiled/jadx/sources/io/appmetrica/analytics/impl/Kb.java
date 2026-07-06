package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes4.dex */
public abstract class Kb {
    public static final ArrayList a(Configuration configuration) {
        LocaleList locales;
        int size;
        Locale locale;
        ArrayList arrayList = new ArrayList();
        locales = configuration.getLocales();
        if (locales == null) {
            return arrayList;
        }
        size = locales.size();
        for (int i4 = 0; i4 < size; i4++) {
            locale = locales.get(i4);
            if (locale != null) {
                arrayList.add(Ge.a(locale));
            }
        }
        return arrayList;
    }
}
