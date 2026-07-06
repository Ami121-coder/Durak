package io.appmetrica.analytics.coreapi.internal.model;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class SdkInfo {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9731b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9732c;

    public SdkInfo(String str, String str2, String str3) {
        this.a = str;
        this.f9731b = str2;
        this.f9732c = str3;
    }

    public static /* synthetic */ SdkInfo copy$default(SdkInfo sdkInfo, String str, String str2, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = sdkInfo.a;
        }
        if ((i4 & 2) != 0) {
            str2 = sdkInfo.f9731b;
        }
        if ((i4 & 4) != 0) {
            str3 = sdkInfo.f9732c;
        }
        return sdkInfo.copy(str, str2, str3);
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.f9731b;
    }

    public final String component3() {
        return this.f9732c;
    }

    public final SdkInfo copy(String str, String str2, String str3) {
        return new SdkInfo(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkInfo)) {
            return false;
        }
        SdkInfo sdkInfo = (SdkInfo) obj;
        return p.e(this.a, sdkInfo.a) && p.e(this.f9731b, sdkInfo.f9731b) && p.e(this.f9732c, sdkInfo.f9732c);
    }

    public final String getSdkBuildNumber() {
        return this.f9731b;
    }

    public final String getSdkBuildType() {
        return this.f9732c;
    }

    public final String getSdkVersionName() {
        return this.a;
    }

    public int hashCode() {
        return this.f9732c.hashCode() + ((this.f9731b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public String toString() {
        return Application.s("\uf592") + this.a + Application.s("\uf593") + this.f9731b + Application.s("\uf594") + this.f9732c + ')';
    }
}
