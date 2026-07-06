package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* loaded from: classes4.dex */
public final class Q3 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10485b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f10486c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10487d;

    /* renamed from: e, reason: collision with root package name */
    public final CounterConfigurationReporterType f10488e;

    public Q3(String str, String str2, Integer num, String str3, CounterConfigurationReporterType counterConfigurationReporterType) {
        this.a = str;
        this.f10485b = str2;
        this.f10486c = num;
        this.f10487d = str3;
        this.f10488e = counterConfigurationReporterType;
    }

    public static Q3 a(I3 i32) {
        return new Q3(i32.f10186b.getApiKey(), i32.a.a.getAsString(Application.s("郎")), i32.a.a.getAsInteger(Application.s("來")), i32.a.a.getAsString(Application.s("冷")), i32.f10186b.getReporterType());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Q3.class != obj.getClass()) {
            return false;
        }
        Q3 q32 = (Q3) obj;
        String str = this.a;
        if (str == null ? q32.a != null : !str.equals(q32.a)) {
            return false;
        }
        if (!this.f10485b.equals(q32.f10485b)) {
            return false;
        }
        Integer num = this.f10486c;
        if (num == null ? q32.f10486c != null : !num.equals(q32.f10486c)) {
            return false;
        }
        String str2 = this.f10487d;
        if (str2 == null ? q32.f10487d == null : str2.equals(q32.f10487d)) {
            return this.f10488e == q32.f10488e;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (this.f10485b.hashCode() + ((str != null ? str.hashCode() : 0) * 31)) * 31;
        Integer num = this.f10486c;
        int hashCode2 = (hashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f10487d;
        return this.f10488e.hashCode() + ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return Application.s("勞") + this.a + Application.s("擄") + this.f10485b + Application.s("櫓") + this.f10486c + Application.s("爐") + this.f10487d + Application.s("盧") + this.f10488e + '}';
    }
}
