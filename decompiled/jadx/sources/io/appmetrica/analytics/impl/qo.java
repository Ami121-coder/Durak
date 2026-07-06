package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public final class qo implements ro {
    @Override // io.appmetrica.analytics.impl.ro
    public final po a(List<po> list) {
        LinkedList linkedList = new LinkedList();
        boolean z4 = true;
        for (po poVar : list) {
            if (!poVar.a) {
                linkedList.add(poVar.f11844b);
                z4 = false;
            }
        }
        return z4 ? new po(this, true, "") : new po(this, false, TextUtils.join(Application.s("ﳳ"), linkedList));
    }
}
