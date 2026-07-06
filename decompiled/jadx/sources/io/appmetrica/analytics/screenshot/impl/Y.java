package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* loaded from: classes4.dex */
public final class Y implements Converter {
    public final C0820g a;

    /* renamed from: b, reason: collision with root package name */
    public final c0 f12457b;

    /* renamed from: c, reason: collision with root package name */
    public final r f12458c;

    public Y() {
        this(null, null, null, 7, null);
    }

    public Y(C0820g c0820g, c0 c0Var, r rVar) {
        this.a = c0820g;
        this.f12457b = c0Var;
        this.f12458c = rVar;
    }

    public /* synthetic */ Y(C0820g c0820g, c0 c0Var, r rVar, int i4, kotlin.jvm.internal.i iVar) {
        this((i4 & 1) != 0 ? new C0820g() : c0820g, (i4 & 2) != 0 ? new c0() : c0Var, (i4 & 4) != 0 ? new r() : rVar);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Q fromModel(W w2) {
        Q q4 = new Q();
        C0818e c0818e = w2.a;
        q4.a = c0818e != null ? this.a.fromModel(c0818e) : null;
        a0 a0Var = w2.f12453b;
        q4.f12449b = a0Var != null ? this.f12457b.fromModel(a0Var) : null;
        C0829p c0829p = w2.f12454c;
        q4.f12450c = c0829p != null ? this.f12458c.fromModel(c0829p) : null;
        return q4;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final W toModel(Q q4) {
        C0818e c0818e;
        a0 a0Var;
        N n4 = q4.a;
        if (n4 != null) {
            this.a.getClass();
            c0818e = new C0818e(n4.a);
        } else {
            c0818e = null;
        }
        P p4 = q4.f12449b;
        if (p4 != null) {
            this.f12457b.getClass();
            a0Var = new a0(p4.a, p4.f12447b);
        } else {
            a0Var = null;
        }
        O o2 = q4.f12450c;
        return new W(c0818e, a0Var, o2 != null ? this.f12458c.toModel(o2) : null);
    }
}
