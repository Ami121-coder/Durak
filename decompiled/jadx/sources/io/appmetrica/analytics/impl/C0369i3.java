package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.i3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0369i3 extends ECommerceEvent {

    /* renamed from: d, reason: collision with root package name */
    public static final int f11408d = 4;

    /* renamed from: e, reason: collision with root package name */
    public static final int f11409e = 5;
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final C0444l3 f11410b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0219c8 f11411c;

    public C0369i3(int i4, ECommerceCartItem eCommerceCartItem) {
        this(i4, new C0444l3(eCommerceCartItem), new C0394j3());
    }

    public C0369i3(int i4, C0444l3 c0444l3, InterfaceC0219c8 interfaceC0219c8) {
        this.a = i4;
        this.f11410b = c0444l3;
        this.f11411c = interfaceC0219c8;
    }

    public final InterfaceC0219c8 a() {
        return this.f11411c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    public final String getPublicDescription() {
        int i4 = this.a;
        return i4 != 4 ? i4 != 5 ? Application.s("﯂") : Application.s("\ufbc3") : Application.s("\ufbc4");
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.Jf
    public final List<Ci> toProto() {
        return (List) this.f11411c.fromModel(this);
    }

    public final String toString() {
        return Application.s("\ufbc5") + this.a + Application.s("\ufbc6") + this.f11410b + Application.s("\ufbc7") + this.f11411c + '}';
    }
}
