package io.appmetrica.analytics.billing.impl;

import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import java.util.List;

/* loaded from: classes4.dex */
public final class k implements BillingInfoStorage {
    public final ProtobufStateStorage a;

    /* renamed from: b, reason: collision with root package name */
    public C0149a f9580b;

    public k(ProtobufStateStorage<C0149a> protobufStateStorage) {
        this.a = protobufStateStorage;
        this.f9580b = protobufStateStorage.read();
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage
    public final List<BillingInfo> getBillingInfo() {
        return this.f9580b.a;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage
    public final boolean isFirstInappCheckOccurred() {
        return this.f9580b.f9567b;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage
    public final void saveInfo(List<? extends BillingInfo> list, boolean z4) {
        for (BillingInfo billingInfo : list) {
        }
        C0149a c0149a = new C0149a(list, z4);
        this.f9580b = c0149a;
        this.a.save(c0149a);
    }
}
