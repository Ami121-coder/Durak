package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;

/* renamed from: io.appmetrica.analytics.impl.ok, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0536ok implements Jc {
    @Override // io.appmetrica.analytics.impl.Jc
    public final void a(Context context) {
        Qm qm = (Qm) Om.a(C0387im.class);
        ProtobufStateStorage<Object> a = qm.a(context, qm.b(context));
        C0387im c0387im = (C0387im) a.read();
        C0362hm a3 = c0387im.a(c0387im.f11464m);
        a3.f11389o = 0L;
        a.save(new C0387im(a3));
    }
}
