package io.appmetrica.analytics.coreapi.internal.identifiers;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class SdkIdentifiers {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9720b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9721c;

    public SdkIdentifiers(String str, String str2, String str3) {
        this.a = str;
        this.f9720b = str2;
        this.f9721c = str3;
    }

    public static /* synthetic */ SdkIdentifiers copy$default(SdkIdentifiers sdkIdentifiers, String str, String str2, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = sdkIdentifiers.a;
        }
        if ((i4 & 2) != 0) {
            str2 = sdkIdentifiers.f9720b;
        }
        if ((i4 & 4) != 0) {
            str3 = sdkIdentifiers.f9721c;
        }
        return sdkIdentifiers.copy(str, str2, str3);
    }

    public final String component1() {
        return this.a;
    }

    public final String component2() {
        return this.f9720b;
    }

    public final String component3() {
        return this.f9721c;
    }

    public final SdkIdentifiers copy(String str, String str2, String str3) {
        return new SdkIdentifiers(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SdkIdentifiers)) {
            return false;
        }
        SdkIdentifiers sdkIdentifiers = (SdkIdentifiers) obj;
        return p.e(this.a, sdkIdentifiers.a) && p.e(this.f9720b, sdkIdentifiers.f9720b) && p.e(this.f9721c, sdkIdentifiers.f9721c);
    }

    public final String getDeviceId() {
        return this.f9720b;
    }

    public final String getDeviceIdHash() {
        return this.f9721c;
    }

    public final String getUuid() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f9720b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9721c;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return Application.s("\uf57d") + this.a + Application.s("\uf57e") + this.f9720b + Application.s("\uf57f") + this.f9721c + ')';
    }
}
