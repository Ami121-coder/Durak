package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* loaded from: classes4.dex */
public final class mo implements La {
    @Override // io.appmetrica.analytics.impl.La
    public final String a(Context context) {
        C0387im c0387im;
        try {
            Pm a = Om.a(C0387im.class);
            if (a != null) {
                Qm qm = (Qm) a;
                ProtobufStateStorage<Object> a3 = qm.a(context, qm.a(context));
                if (a3 != null && (c0387im = (C0387im) a3.read()) != null) {
                    return c0387im.a;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
