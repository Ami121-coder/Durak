package io.appmetrica.analytics.identifiers.impl;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class p extends Lambda implements l7.l {
    public static final p a = new p();

    public p() {
        super(1);
    }

    public final Object invoke(Object obj) {
        IBinder iBinder = (IBinder) obj;
        int i4 = t.a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface(Application.s("\uf657"));
        return (queryLocalInterface == null || !(queryLocalInterface instanceof u)) ? new s(iBinder) : (u) queryLocalInterface;
    }
}
