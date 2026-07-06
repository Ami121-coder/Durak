package io.appmetrica.analytics.coreapi.internal.model;

import com.google.android.play.core.common.Application;
import java.util.List;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class SdkEnvironment {
    private final AppVersionInfo a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9726b;

    /* renamed from: c, reason: collision with root package name */
    private final ScreenInfo f9727c;

    /* renamed from: d, reason: collision with root package name */
    private final SdkInfo f9728d;

    /* renamed from: e, reason: collision with root package name */
    private final String f9729e;

    /* renamed from: f, reason: collision with root package name */
    private final List f9730f;

    public SdkEnvironment(AppVersionInfo appVersionInfo, String str, ScreenInfo screenInfo, SdkInfo sdkInfo, String str2, List<String> list) {
        this.a = appVersionInfo;
        this.f9726b = str;
        this.f9727c = screenInfo;
        this.f9728d = sdkInfo;
        this.f9729e = str2;
        this.f9730f = list;
    }

    public static /* synthetic */ SdkEnvironment copy$default(SdkEnvironment sdkEnvironment, AppVersionInfo appVersionInfo, String str, ScreenInfo screenInfo, SdkInfo sdkInfo, String str2, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            appVersionInfo = sdkEnvironment.a;
        }
        if ((i4 & 2) != 0) {
            str = sdkEnvironment.f9726b;
        }
        String str3 = str;
        if ((i4 & 4) != 0) {
            screenInfo = sdkEnvironment.f9727c;
        }
        ScreenInfo screenInfo2 = screenInfo;
        if ((i4 & 8) != 0) {
            sdkInfo = sdkEnvironment.f9728d;
        }
        SdkInfo sdkInfo2 = sdkInfo;
        if ((i4 & 16) != 0) {
            str2 = sdkEnvironment.f9729e;
        }
        String str4 = str2;
        if ((i4 & 32) != 0) {
            list = sdkEnvironment.f9730f;
        }
        return sdkEnvironment.copy(appVersionInfo, str3, screenInfo2, sdkInfo2, str4, list);
    }

    public final AppVersionInfo component1() {
        return this.a;
    }

    public final String component2() {
        return this.f9726b;
    }

    public final ScreenInfo component3() {
        return this.f9727c;
    }

    public final SdkInfo component4() {
        return this.f9728d;
    }

    public final String component5() {
        return this.f9729e;
    }

    public final List<String> component6() {
        return this.f9730f;
    }

    public final SdkEnvironment copy(AppVersionInfo appVersionInfo, String str, ScreenInfo screenInfo, SdkInfo sdkInfo, String str2, List<String> list) {
        return new SdkEnvironment(appVersionInfo, str, screenInfo, sdkInfo, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkEnvironment)) {
            return false;
        }
        SdkEnvironment sdkEnvironment = (SdkEnvironment) obj;
        return p.e(this.a, sdkEnvironment.a) && p.e(this.f9726b, sdkEnvironment.f9726b) && p.e(this.f9727c, sdkEnvironment.f9727c) && p.e(this.f9728d, sdkEnvironment.f9728d) && p.e(this.f9729e, sdkEnvironment.f9729e) && p.e(this.f9730f, sdkEnvironment.f9730f);
    }

    public final String getAppFramework() {
        return this.f9726b;
    }

    public final AppVersionInfo getAppVersionInfo() {
        return this.a;
    }

    public final String getDeviceType() {
        return this.f9729e;
    }

    public final List<String> getLocales() {
        return this.f9730f;
    }

    public final ScreenInfo getScreenInfo() {
        return this.f9727c;
    }

    public final SdkInfo getSdkInfo() {
        return this.f9728d;
    }

    public int hashCode() {
        return this.f9730f.hashCode() + ((this.f9729e.hashCode() + ((this.f9728d.hashCode() + ((this.f9727c.hashCode() + ((this.f9726b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return Application.s("\uf58c") + this.a + Application.s("\uf58d") + this.f9726b + Application.s("\uf58e") + this.f9727c + Application.s("\uf58f") + this.f9728d + Application.s("\uf590") + this.f9729e + Application.s("\uf591") + this.f9730f + ')';
    }
}
