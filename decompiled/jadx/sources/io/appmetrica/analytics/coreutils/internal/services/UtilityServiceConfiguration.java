package io.appmetrica.analytics.coreutils.internal.services;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.i;

/* loaded from: classes4.dex */
public final class UtilityServiceConfiguration {
    private final long a;

    /* renamed from: b, reason: collision with root package name */
    private final long f9783b;

    public UtilityServiceConfiguration() {
        this(0L, 0L, 3, null);
    }

    public UtilityServiceConfiguration(long j2, long j4) {
        this.a = j2;
        this.f9783b = j4;
    }

    public /* synthetic */ UtilityServiceConfiguration(long j2, long j4, int i4, i iVar) {
        this((i4 & 1) != 0 ? 0L : j2, (i4 & 2) != 0 ? 0L : j4);
    }

    public static /* synthetic */ UtilityServiceConfiguration copy$default(UtilityServiceConfiguration utilityServiceConfiguration, long j2, long j4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j2 = utilityServiceConfiguration.a;
        }
        if ((i4 & 2) != 0) {
            j4 = utilityServiceConfiguration.f9783b;
        }
        return utilityServiceConfiguration.copy(j2, j4);
    }

    public final long component1() {
        return this.a;
    }

    public final long component2() {
        return this.f9783b;
    }

    public final UtilityServiceConfiguration copy(long j2, long j4) {
        return new UtilityServiceConfiguration(j2, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UtilityServiceConfiguration)) {
            return false;
        }
        UtilityServiceConfiguration utilityServiceConfiguration = (UtilityServiceConfiguration) obj;
        return this.a == utilityServiceConfiguration.a && this.f9783b == utilityServiceConfiguration.f9783b;
    }

    public final long getInitialConfigTime() {
        return this.a;
    }

    public final long getLastUpdateConfigTime() {
        return this.f9783b;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.topics.d.a(this.f9783b) + (androidx.privacysandbox.ads.adservices.topics.d.a(this.a) * 31);
    }

    public String toString() {
        return Application.s("\uf5f1") + this.a + Application.s("\uf5f2") + this.f9783b + ')';
    }
}
