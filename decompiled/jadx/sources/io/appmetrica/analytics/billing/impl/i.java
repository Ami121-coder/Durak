package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* loaded from: classes4.dex */
public final class i implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final c fromModel(BillingInfo billingInfo) {
        c cVar = new c();
        int i4 = h.a[billingInfo.type.ordinal()];
        cVar.a = i4 != 1 ? i4 != 2 ? 1 : 3 : 2;
        cVar.f9569b = billingInfo.productId;
        cVar.f9570c = billingInfo.purchaseToken;
        cVar.f9571d = billingInfo.purchaseTime;
        cVar.f9572e = billingInfo.sendTime;
        return cVar;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final BillingInfo toModel(c cVar) {
        int i4 = cVar.a;
        return new BillingInfo(i4 != 2 ? i4 != 3 ? ProductType.UNKNOWN : ProductType.SUBS : ProductType.INAPP, cVar.f9569b, cVar.f9570c, cVar.f9571d, cVar.f9572e);
    }
}
