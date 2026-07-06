package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.el, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0283el extends ECommerceEvent {
    public final C0204bj a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0219c8 f11210b;

    public C0283el(ECommerceScreen eCommerceScreen) {
        this(new C0204bj(eCommerceScreen), new C0309fl());
    }

    public C0283el(C0204bj c0204bj, InterfaceC0219c8 interfaceC0219c8) {
        this.a = c0204bj;
        this.f11210b = interfaceC0219c8;
    }

    public final InterfaceC0219c8 a() {
        return this.f11210b;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    public final String getPublicDescription() {
        return Application.s("ﭸ");
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.Jf
    public final List<Ci> toProto() {
        return (List) this.f11210b.fromModel(this);
    }

    public final String toString() {
        return Application.s("ﭹ") + this.a + Application.s("ﭺ") + this.f11210b + '}';
    }
}
