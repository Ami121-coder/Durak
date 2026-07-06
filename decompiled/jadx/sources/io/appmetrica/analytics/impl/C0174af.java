package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.af, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0174af implements InterfaceC0183ao {
    public final boolean a;

    public C0174af(C0226cf c0226cf) {
        boolean z4;
        List<C0200bf> list = c0226cf.f11072b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C0200bf) it.next()).f10979c == T7.f10593c) {
                    z4 = false;
                    break;
                }
            }
        }
        z4 = true;
        this.a = z4;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0183ao
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C0200bf> invoke(List<? extends C0200bf> list, C0556pf c0556pf) {
        C0200bf c0200bf = new C0200bf(c0556pf.a, c0556pf.f11835b, c0556pf.f11838e);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C0200bf) it.next()).f10979c == c0556pf.f11838e) {
                    if (c0200bf.f10979c == T7.f10593c && this.a) {
                        return a7.r.s0(list, c0200bf);
                    }
                    return null;
                }
            }
        }
        return a7.r.s0(list, c0200bf);
    }
}
