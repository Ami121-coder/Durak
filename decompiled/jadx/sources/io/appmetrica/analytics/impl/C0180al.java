package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.al, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0180al extends ECommerceEvent {
    public final Gf a;

    /* renamed from: b, reason: collision with root package name */
    public final C0204bj f10939b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0219c8 f10940c;

    public C0180al(ECommerceProduct eCommerceProduct, ECommerceScreen eCommerceScreen) {
        this(new Gf(eCommerceProduct), new C0204bj(eCommerceScreen), new C0206bl());
    }

    public C0180al(Gf gf, C0204bj c0204bj, InterfaceC0219c8 interfaceC0219c8) {
        this.a = gf;
        this.f10939b = c0204bj;
        this.f10940c = interfaceC0219c8;
    }

    public final InterfaceC0219c8 a() {
        return this.f10940c;
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent
    public final String getPublicDescription() {
        return Application.s("𧻓");
    }

    @Override // io.appmetrica.analytics.ecommerce.ECommerceEvent, io.appmetrica.analytics.impl.Jf
    public final List<Ci> toProto() {
        return (List) this.f10940c.fromModel(this);
    }

    public final String toString() {
        return Application.s("齃") + this.a + Application.s("龎") + this.f10939b + Application.s("\ufada") + this.f10940c + '}';
    }
}
