package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: io.appmetrica.analytics.impl.y5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0770y5 implements G8, T8 {
    public final M6 a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f12219b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicLong f12220c;

    public C0770y5(M6 m6) {
        this.a = m6;
        Set i4 = a7.i0.i(new Integer[]{Integer.valueOf(EnumC0222cb.f11049h.a()), Integer.valueOf(EnumC0222cb.F.a()), Integer.valueOf(EnumC0222cb.A.a()), Integer.valueOf(EnumC0222cb.f11045d.a()), Integer.valueOf(EnumC0222cb.f11053l.a()), Integer.valueOf(EnumC0222cb.f11054m.a()), Integer.valueOf(EnumC0222cb.f11056o.a()), Integer.valueOf(EnumC0222cb.f11052k.a())});
        this.f12219b = i4;
        this.f12220c = new AtomicLong(m6.a(i4));
        m6.a(this);
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void a() {
        this.f12220c.set(this.a.a(this.f12219b));
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void a(List<Integer> list) {
        int i4 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (this.f12219b.contains(Integer.valueOf(((Number) it.next()).intValue())) && (i4 = i4 + 1) < 0) {
                    a7.r.s();
                }
            }
        }
        this.f12220c.addAndGet(i4);
    }

    @Override // io.appmetrica.analytics.impl.T8
    public final void b(List<Integer> list) {
        int i4 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (this.f12219b.contains(Integer.valueOf(((Number) it.next()).intValue())) && (i4 = i4 + 1) < 0) {
                    a7.r.s();
                }
            }
        }
        this.f12220c.addAndGet(-i4);
    }

    @Override // io.appmetrica.analytics.impl.G8
    public final boolean b() {
        return this.f12220c.get() > 0;
    }
}
