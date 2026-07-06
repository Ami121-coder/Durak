package io.appmetrica.analytics.billing.internal.config;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.billing.impl.t;

/* loaded from: classes4.dex */
public final class RemoteBillingConfig {
    private final boolean a;

    /* renamed from: b, reason: collision with root package name */
    private final BillingConfig f9635b;

    public RemoteBillingConfig() {
        this(new t().a, new BillingConfig());
    }

    public RemoteBillingConfig(boolean z4, BillingConfig billingConfig) {
        this.a = z4;
        this.f9635b = billingConfig;
    }

    public final BillingConfig getConfig() {
        return this.f9635b;
    }

    public final boolean getEnabled() {
        return this.a;
    }

    public String toString() {
        return Application.s("\uf51a") + this.a + Application.s("\uf51b") + this.f9635b + ')';
    }
}
