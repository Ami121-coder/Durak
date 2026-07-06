package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class z {
    public static /* synthetic */ String a(int i4) {
        if (i4 == 1) {
            return Application.s("\uf69c");
        }
        if (i4 == 2) {
            return Application.s("\uf69b");
        }
        if (i4 == 3) {
            return Application.s("\uf69a");
        }
        if (i4 == 4) {
            return Application.s("\uf699");
        }
        throw null;
    }

    public static /* synthetic */ String b(int i4) {
        return i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? Application.s("\uf69d") : Application.s("\uf69e") : Application.s("\uf69f") : Application.s("\uf6a0") : Application.s("\uf6a1");
    }
}
