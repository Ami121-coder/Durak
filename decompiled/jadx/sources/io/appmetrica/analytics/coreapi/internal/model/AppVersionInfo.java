package io.appmetrica.analytics.coreapi.internal.model;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class AppVersionInfo {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9722b;

    public AppVersionInfo(String str, String str2) {
        this.a = str;
        this.f9722b = str2;
    }

    public static /* synthetic */ AppVersionInfo copy$default(AppVersionInfo appVersionInfo, String str, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = appVersionInfo.a;
        }
        if ((i4 & 2) != 0) {
            str2 = appVersionInfo.f9722b;
        }
        return appVersionInfo.copy(str, str2);
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.f9722b;
    }

    public final AppVersionInfo copy(String str, String str2) {
        return new AppVersionInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppVersionInfo)) {
            return false;
        }
        AppVersionInfo appVersionInfo = (AppVersionInfo) obj;
        return p.e(this.a, appVersionInfo.a) && p.e(this.f9722b, appVersionInfo.f9722b);
    }

    public final String getAppBuildNumber() {
        return this.f9722b;
    }

    public final String getAppVersionName() {
        return this.a;
    }

    public int hashCode() {
        return this.f9722b.hashCode() + (this.a.hashCode() * 31);
    }

    public String toString() {
        return Application.s("\uf586") + this.a + Application.s("\uf587") + this.f9722b + ')';
    }
}
