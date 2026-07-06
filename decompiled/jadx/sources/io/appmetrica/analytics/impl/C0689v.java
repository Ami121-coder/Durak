package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.v, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0689v implements InterfaceC0714w {
    public final Context a;

    public C0689v(Context context) {
        this.a = context;
    }

    public final String a() {
        C0215c4 l4 = C0215c4.l();
        Context context = this.a;
        N9 n9 = l4.f11019t;
        if (n9 == null) {
            synchronized (l4) {
                try {
                    n9 = l4.f11019t;
                    if (n9 == null) {
                        n9 = new N9(context);
                        l4.f11019t = n9;
                    }
                } finally {
                }
            }
        }
        String s4 = Application.s("ﵶ");
        Bundle applicationMetaData = n9.f10400d.getApplicationMetaData(n9.a);
        if (applicationMetaData != null) {
            return applicationMetaData.getString(s4);
        }
        return null;
    }
}
