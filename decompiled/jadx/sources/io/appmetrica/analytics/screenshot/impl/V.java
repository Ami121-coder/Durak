package io.appmetrica.analytics.screenshot.impl;

import java.util.List;

/* loaded from: classes4.dex */
public final class V {
    public final List a;

    public V(InterfaceC0822i interfaceC0822i) {
        this.a = interfaceC0822i.a();
    }

    public final void a(C0825l c0825l) {
        for (T t4 : this.a) {
            C0826m c0826m = null;
            if (c0825l != null) {
                C0825l c0825l2 = c0825l.a ? c0825l : null;
                if (c0825l2 != null) {
                    c0826m = c0825l2.f12478b;
                }
            }
            t4.a(c0826m);
        }
    }
}
