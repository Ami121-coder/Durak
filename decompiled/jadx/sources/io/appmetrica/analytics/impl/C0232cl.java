package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceReferrer;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.cl, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0232cl extends ECommerceEvent {
    public final Gf a;

    /* renamed from: b, reason: collision with root package name */
    public final C0731wg f11073b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0219c8 f11074c;

    public C0232cl(ECommerceProduct eCommerceProduct, ECommerceReferrer eCommerceReferrer) {
        this(new Gf(eCommerceProduct), eCommerceReferrer == null ? null : new C0731wg(eCommerceReferrer), new C0258dl());
    }

    public C0232cl(Gf gf, C0731wg c0731wg, InterfaceC0219c8 interfaceC0219c8) {
        this.a = gf;
        this.f11073b = c0731wg;
        this.f11074c = interfaceC0219c8;
    }

    public final InterfaceC0219c8 a() {
        return this.f11074c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    public final String getPublicDescription() {
        return Application.s("ﭐ");
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.Jf
    public final List<Ci> toProto() {
        return (List) this.f11074c.fromModel(this);
    }

    public final String toString() {
        return Application.s("ﭑ") + this.a + Application.s("ﭒ") + this.f11073b + Application.s("ﭓ") + this.f11074c + '}';
    }
}
