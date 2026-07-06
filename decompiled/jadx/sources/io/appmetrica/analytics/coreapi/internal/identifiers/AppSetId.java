package io.appmetrica.analytics.coreapi.internal.identifiers;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class AppSetId {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final AppSetIdScope f9716b;

    public AppSetId(String str, AppSetIdScope appSetIdScope) {
        this.a = str;
        this.f9716b = appSetIdScope;
    }

    public static /* synthetic */ AppSetId copy$default(AppSetId appSetId, String str, AppSetIdScope appSetIdScope, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = appSetId.a;
        }
        if ((i4 & 2) != 0) {
            appSetIdScope = appSetId.f9716b;
        }
        return appSetId.copy(str, appSetIdScope);
    }

    public final String component1() {
        return this.a;
    }

    public final AppSetIdScope component2() {
        return this.f9716b;
    }

    public final AppSetId copy(String str, AppSetIdScope appSetIdScope) {
        return new AppSetId(str, appSetIdScope);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppSetId)) {
            return false;
        }
        AppSetId appSetId = (AppSetId) obj;
        return p.e(this.a, appSetId.a) && this.f9716b == appSetId.f9716b;
    }

    public final String getId() {
        return this.a;
    }

    public final AppSetIdScope getScope() {
        return this.f9716b;
    }

    public int hashCode() {
        String str = this.a;
        return this.f9716b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return Application.s("\uf56d") + this.a + Application.s("\uf56e") + this.f9716b + ')';
    }
}
