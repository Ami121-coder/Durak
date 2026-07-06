package io.appmetrica.analytics.billing.internal.config;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.billing.impl.s;

/* loaded from: classes4.dex */
public final class BillingConfig {
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final int f9634b;

    public BillingConfig() {
        this(new s().a, new s().f9586b);
    }

    public BillingConfig(int i4, int i5) {
        this.a = i4;
        this.f9634b = i5;
    }

    public final int getFirstCollectingInappMaxAgeSeconds() {
        return this.f9634b;
    }

    public final int getSendFrequencySeconds() {
        return this.a;
    }

    public String toString() {
        return Application.s("\uf518") + this.a + Application.s("\uf519") + this.f9634b + ')';
    }
}
