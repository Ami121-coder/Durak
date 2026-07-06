package io.appmetrica.analytics.logger.common.impl;

import com.google.android.play.core.common.Application;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class b {
    public final e a;

    public b() {
        this(new e());
    }

    public b(e eVar) {
        this.a = eVar;
    }

    public final ArrayList a(String str) {
        String[] split = str.split(Application.s("ﺁ"));
        ArrayList arrayList = new ArrayList();
        for (String str2 : split) {
            int i4 = 0;
            while (str2.length() > i4) {
                int length = str2.length();
                int i5 = i4 + 3800;
                int min = Math.min(length, i5);
                if (length > i5) {
                    int a = e.a(this.a.a.matcher(str2), i4, min);
                    length = a == -1 ? min : a + 1;
                }
                arrayList.add(str2.substring(i4, length));
                i4 = length;
            }
        }
        return arrayList;
    }
}
