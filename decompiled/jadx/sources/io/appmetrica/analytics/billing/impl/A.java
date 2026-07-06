package io.appmetrica.analytics.billing.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.billing.internal.config.BillingConfig;

/* loaded from: classes4.dex */
public final class A {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9565b;

    public A(int i4, int i5) {
        this.a = i4;
        this.f9565b = i5;
    }

    public A(BillingConfig billingConfig) {
        this(billingConfig.getSendFrequencySeconds(), billingConfig.getFirstCollectingInappMaxAgeSeconds());
    }

    public final String toString() {
        return Application.s("\uf500") + this.a + Application.s("\uf501") + this.f9565b + ')';
    }
}
