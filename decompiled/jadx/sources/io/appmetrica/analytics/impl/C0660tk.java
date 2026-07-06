package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig;
import io.appmetrica.analytics.modulesapi.internal.service.RemoteConfigMetaInfo;

/* renamed from: io.appmetrica.analytics.impl.tk, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0660tk implements ModuleRemoteConfig {
    public final SdkIdentifiers a;

    /* renamed from: b, reason: collision with root package name */
    public final RemoteConfigMetaInfo f12010b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12011c;

    public C0660tk(SdkIdentifiers sdkIdentifiers, RemoteConfigMetaInfo remoteConfigMetaInfo, Object obj) {
        this.a = sdkIdentifiers;
        this.f12010b = remoteConfigMetaInfo;
        this.f12011c = obj;
    }

    public static C0660tk a(C0660tk c0660tk, SdkIdentifiers sdkIdentifiers, RemoteConfigMetaInfo remoteConfigMetaInfo, Object obj, int i4, Object obj2) {
        if ((i4 & 1) != 0) {
            sdkIdentifiers = c0660tk.a;
        }
        if ((i4 & 2) != 0) {
            remoteConfigMetaInfo = c0660tk.f12010b;
        }
        if ((i4 & 4) != 0) {
            obj = c0660tk.f12011c;
        }
        c0660tk.getClass();
        return new C0660tk(sdkIdentifiers, remoteConfigMetaInfo, obj);
    }

    public final SdkIdentifiers a() {
        return this.a;
    }

    public final C0660tk a(SdkIdentifiers sdkIdentifiers, RemoteConfigMetaInfo remoteConfigMetaInfo, Object obj) {
        return new C0660tk(sdkIdentifiers, remoteConfigMetaInfo, obj);
    }

    public final RemoteConfigMetaInfo b() {
        return this.f12010b;
    }

    public final Object c() {
        return this.f12011c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0660tk)) {
            return false;
        }
        C0660tk c0660tk = (C0660tk) obj;
        return kotlin.jvm.internal.p.e(this.a, c0660tk.a) && kotlin.jvm.internal.p.e(this.f12010b, c0660tk.f12010b) && kotlin.jvm.internal.p.e(this.f12011c, c0660tk.f12011c);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig
    public final Object getFeaturesConfig() {
        return this.f12011c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig
    public final SdkIdentifiers getIdentifiers() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ModuleRemoteConfig
    public final RemoteConfigMetaInfo getRemoteConfigMetaInfo() {
        return this.f12010b;
    }

    public final int hashCode() {
        int hashCode = (this.f12010b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Object obj = this.f12011c;
        return hashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return Application.s("ﴷ") + this.a + Application.s("ﴸ") + this.f12010b + Application.s("ﴹ") + this.f12011c + ')';
    }
}
