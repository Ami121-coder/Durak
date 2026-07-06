package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: io.appmetrica.analytics.impl.te, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0654te implements T8, InterfaceC0679ue {
    public final M6 a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f11988b;

    public C0654te(M6 m6) {
        this.a = m6;
        this.f11988b = new AtomicLong(m6.a());
        m6.a(this);
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void a() {
        this.f11988b.set(this.a.a());
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void a(List<Integer> list) {
        this.f11988b.addAndGet(list.size());
    }

    public final long b() {
        return this.f11988b.get();
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void b(List<Integer> list) {
        this.f11988b.addAndGet(-list.size());
    }
}
