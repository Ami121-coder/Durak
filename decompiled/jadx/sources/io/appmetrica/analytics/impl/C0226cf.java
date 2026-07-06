package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.cf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0226cf implements R7 {
    public final C0556pf a;

    /* renamed from: b, reason: collision with root package name */
    public final List<C0200bf> f11072b;

    public C0226cf(C0556pf c0556pf, List<C0200bf> list) {
        this.a = c0556pf;
        this.f11072b = list;
    }

    @Override // io.appmetrica.analytics.impl.R7
    public final List<C0200bf> a() {
        return this.f11072b;
    }

    @Override // io.appmetrica.analytics.impl.R7
    public final Object b() {
        return this.a;
    }

    public final C0556pf c() {
        return this.a;
    }

    public final String toString() {
        return Application.s("פֿ") + this.a + Application.s("ﭏ") + this.f11072b + '}';
    }
}
