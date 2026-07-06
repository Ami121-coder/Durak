package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import java.util.LinkedHashSet;

/* loaded from: classes4.dex */
public final class d {
    public final BillingClient a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f9643b = new LinkedHashSet();

    public d(BillingClient billingClient) {
        this.a = billingClient;
    }

    public final void a(Object obj) {
        this.f9643b.remove(obj);
        if (this.f9643b.size() == 0) {
            this.a.endConnection();
        }
    }
}
