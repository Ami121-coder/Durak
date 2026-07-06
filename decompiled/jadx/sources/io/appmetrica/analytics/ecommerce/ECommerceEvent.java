package io.appmetrica.analytics.ecommerce;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.impl.C0180al;
import io.appmetrica.analytics.impl.C0232cl;
import io.appmetrica.analytics.impl.C0283el;
import io.appmetrica.analytics.impl.C0369i3;
import io.appmetrica.analytics.impl.C0505ne;
import io.appmetrica.analytics.impl.Jf;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class ECommerceEvent implements Jf {
    public static ECommerceEvent addCartItemEvent(ECommerceCartItem eCommerceCartItem) {
        return new C0369i3(4, eCommerceCartItem);
    }

    public static ECommerceEvent beginCheckoutEvent(ECommerceOrder eCommerceOrder) {
        return new C0505ne(6, eCommerceOrder);
    }

    public static ECommerceEvent purchaseEvent(ECommerceOrder eCommerceOrder) {
        return new C0505ne(7, eCommerceOrder);
    }

    public static ECommerceEvent removeCartItemEvent(ECommerceCartItem eCommerceCartItem) {
        return new C0369i3(5, eCommerceCartItem);
    }

    public static ECommerceEvent showProductCardEvent(ECommerceProduct eCommerceProduct, ECommerceScreen eCommerceScreen) {
        return new C0180al(eCommerceProduct, eCommerceScreen);
    }

    public static ECommerceEvent showProductDetailsEvent(ECommerceProduct eCommerceProduct, ECommerceReferrer eCommerceReferrer) {
        return new C0232cl(eCommerceProduct, eCommerceReferrer);
    }

    public static ECommerceEvent showScreenEvent(ECommerceScreen eCommerceScreen) {
        return new C0283el(eCommerceScreen);
    }

    public String getPublicDescription() {
        return Application.s("\uf623");
    }

    @Override // io.appmetrica.analytics.impl.Jf
    public abstract /* synthetic */ List toProto();
}
