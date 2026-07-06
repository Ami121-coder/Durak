package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public final class S4 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public final List<InterfaceC0318g4> a() {
        return this.a;
    }

    public final void a(InterfaceC0318g4 interfaceC0318g4) {
        this.a.add(interfaceC0318g4);
    }

    public final void b(InterfaceC0318g4 interfaceC0318g4) {
        this.a.remove(interfaceC0318g4);
    }
}
