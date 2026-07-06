package io.appmetrica.analytics.impl;

import android.app.Service;

/* renamed from: io.appmetrica.analytics.impl.u0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0665u0 implements A1 {
    public final Service a;

    public C0665u0(Service service) {
        this.a = service;
    }

    public final void a(int i4) {
        this.a.stopSelf(i4);
    }
}
