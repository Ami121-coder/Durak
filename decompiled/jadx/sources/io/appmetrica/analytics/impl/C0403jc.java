package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;

/* renamed from: io.appmetrica.analytics.impl.jc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0403jc {
    public int a = 5;

    /* renamed from: b, reason: collision with root package name */
    public final C0261e f11499b;

    public C0403jc(InterfaceC0314g0 interfaceC0314g0) {
        this.f11499b = new C0261e(new Eb(interfaceC0314g0));
    }

    public static final void b(AnrListener anrListener) {
        anrListener.onAppNotResponding();
    }

    public final void a(final AnrListener anrListener) {
        C0261e c0261e = this.f11499b;
        c0261e.a.add(new InterfaceC0210c() { // from class: io.appmetrica.analytics.impl.lq
            @Override // io.appmetrica.analytics.impl.InterfaceC0210c
            public final void onAppNotResponding() {
                C0403jc.b(AnrListener.this);
            }
        });
    }
}
