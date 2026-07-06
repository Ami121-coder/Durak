package io.appmetrica.analytics.impl;

import android.os.Bundle;

/* loaded from: classes4.dex */
public final class F1 implements InterfaceC0231ck {

    /* renamed from: b, reason: collision with root package name */
    public static final E1 f10109b = new E1();

    /* renamed from: c, reason: collision with root package name */
    public static final int f10110c = 1;
    public final InterfaceC0615s0 a;

    public F1(InterfaceC0615s0 interfaceC0615s0) {
        this.a = interfaceC0615s0;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0231ck
    public final void reportData(int i4, Bundle bundle) {
        ((C1) this.a).a(bundle);
    }
}
