package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;

/* loaded from: classes4.dex */
public final class G0 {
    public final NativeCrashSource a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10141b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10142c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10143d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10144e;

    /* renamed from: f, reason: collision with root package name */
    public final H0 f10145f;

    public G0(NativeCrashSource nativeCrashSource, String str, String str2, String str3, long j2, H0 h02) {
        this.a = nativeCrashSource;
        this.f10141b = str;
        this.f10142c = str2;
        this.f10143d = str3;
        this.f10144e = j2;
        this.f10145f = h02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G0)) {
            return false;
        }
        G0 g02 = (G0) obj;
        return this.a == g02.a && kotlin.jvm.internal.p.e(this.f10141b, g02.f10141b) && kotlin.jvm.internal.p.e(this.f10142c, g02.f10142c) && kotlin.jvm.internal.p.e(this.f10143d, g02.f10143d) && this.f10144e == g02.f10144e && kotlin.jvm.internal.p.e(this.f10145f, g02.f10145f);
    }

    public final int hashCode() {
        return this.f10145f.hashCode() + ((androidx.privacysandbox.ads.adservices.topics.d.a(this.f10144e) + ((this.f10143d.hashCode() + ((this.f10142c.hashCode() + ((this.f10141b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return Application.s("\uf756") + this.a + Application.s("\uf757") + this.f10141b + Application.s("\uf758") + this.f10142c + Application.s("\uf759") + this.f10143d + Application.s("\uf75a") + this.f10144e + Application.s("\uf75b") + this.f10145f + ')';
    }
}
