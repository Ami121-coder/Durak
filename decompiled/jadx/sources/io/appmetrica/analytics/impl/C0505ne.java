package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceOrder;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.ne, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0505ne extends ECommerceEvent {

    /* renamed from: d, reason: collision with root package name */
    public static final int f11720d = 6;

    /* renamed from: e, reason: collision with root package name */
    public static final int f11721e = 7;
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final C0555pe f11722b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0219c8 f11723c;

    public C0505ne(int i4, ECommerceOrder eCommerceOrder) {
        this(i4, new C0555pe(eCommerceOrder), new C0530oe());
    }

    public C0505ne(int i4, C0555pe c0555pe, InterfaceC0219c8 interfaceC0219c8) {
        this.a = i4;
        this.f11722b = c0555pe;
        this.f11723c = interfaceC0219c8;
    }

    public final InterfaceC0219c8 a() {
        return this.f11723c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    public final String getPublicDescription() {
        return Application.s("ﲚ");
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.Jf
    public final List<Ci> toProto() {
        return (List) this.f11723c.fromModel(this);
    }

    public final String toString() {
        return Application.s("ﲛ") + this.a + Application.s("ﲜ") + this.f11722b + Application.s("ﲝ") + this.f11723c + '}';
    }
}
