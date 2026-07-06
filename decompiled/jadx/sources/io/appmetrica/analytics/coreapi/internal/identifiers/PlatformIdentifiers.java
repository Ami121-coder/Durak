package io.appmetrica.analytics.coreapi.internal.identifiers;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class PlatformIdentifiers {
    private final SimpleAdvertisingIdGetter a;

    /* renamed from: b, reason: collision with root package name */
    private final AppSetIdProvider f9719b;

    public PlatformIdentifiers(SimpleAdvertisingIdGetter simpleAdvertisingIdGetter, AppSetIdProvider appSetIdProvider) {
        this.a = simpleAdvertisingIdGetter;
        this.f9719b = appSetIdProvider;
    }

    public static /* synthetic */ PlatformIdentifiers copy$default(PlatformIdentifiers platformIdentifiers, SimpleAdvertisingIdGetter simpleAdvertisingIdGetter, AppSetIdProvider appSetIdProvider, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            simpleAdvertisingIdGetter = platformIdentifiers.a;
        }
        if ((i4 & 2) != 0) {
            appSetIdProvider = platformIdentifiers.f9719b;
        }
        return platformIdentifiers.copy(simpleAdvertisingIdGetter, appSetIdProvider);
    }

    public final SimpleAdvertisingIdGetter component1() {
        return this.a;
    }

    public final AppSetIdProvider component2() {
        return this.f9719b;
    }

    public final PlatformIdentifiers copy(SimpleAdvertisingIdGetter simpleAdvertisingIdGetter, AppSetIdProvider appSetIdProvider) {
        return new PlatformIdentifiers(simpleAdvertisingIdGetter, appSetIdProvider);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlatformIdentifiers)) {
            return false;
        }
        PlatformIdentifiers platformIdentifiers = (PlatformIdentifiers) obj;
        return p.e(this.a, platformIdentifiers.a) && p.e(this.f9719b, platformIdentifiers.f9719b);
    }

    public final SimpleAdvertisingIdGetter getAdvIdentifiersProvider() {
        return this.a;
    }

    public final AppSetIdProvider getAppSetIdProvider() {
        return this.f9719b;
    }

    public int hashCode() {
        return this.f9719b.hashCode() + (this.a.hashCode() * 31);
    }

    public String toString() {
        return Application.s("\uf57b") + this.a + Application.s("\uf57c") + this.f9719b + ')';
    }
}
