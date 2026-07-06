package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class Ci implements InterfaceC0214c3 {
    public final Object a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0214c3 f10046b;

    public Ci(Object obj, InterfaceC0214c3 interfaceC0214c3) {
        this.a = obj;
        this.f10046b = interfaceC0214c3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0214c3
    public final int getBytesTruncated() {
        return this.f10046b.getBytesTruncated();
    }

    public final String toString() {
        return Application.s("\uf729") + this.a + Application.s("\uf72a") + this.f10046b + '}';
    }
}
