package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* loaded from: classes4.dex */
public final class H0 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10168b;

    /* renamed from: c, reason: collision with root package name */
    public final CounterConfigurationReporterType f10169c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10170d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10171e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10172f;

    public H0(String str, String str2, CounterConfigurationReporterType counterConfigurationReporterType, int i4, String str3, String str4) {
        this.a = str;
        this.f10168b = str2;
        this.f10169c = counterConfigurationReporterType;
        this.f10170d = i4;
        this.f10171e = str3;
        this.f10172f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H0)) {
            return false;
        }
        H0 h02 = (H0) obj;
        return kotlin.jvm.internal.p.e(this.a, h02.a) && kotlin.jvm.internal.p.e(this.f10168b, h02.f10168b) && this.f10169c == h02.f10169c && this.f10170d == h02.f10170d && kotlin.jvm.internal.p.e(this.f10171e, h02.f10171e) && kotlin.jvm.internal.p.e(this.f10172f, h02.f10172f);
    }

    public final int hashCode() {
        int hashCode = (this.f10171e.hashCode() + ((this.f10170d + ((this.f10169c.hashCode() + ((this.f10168b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f10172f;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return Application.s("\uf76a") + this.a + Application.s("\uf76b") + this.f10168b + Application.s("\uf76c") + this.f10169c + Application.s("\uf76d") + this.f10170d + Application.s("\uf76e") + this.f10171e + Application.s("\uf76f") + this.f10172f + ')';
    }
}
