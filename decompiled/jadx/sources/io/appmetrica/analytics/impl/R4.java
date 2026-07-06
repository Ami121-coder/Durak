package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;

/* loaded from: classes4.dex */
public class R4 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10529b;

    public R4(String str, String str2) {
        this.a = str;
        this.f10529b = str2;
    }

    public final String a() {
        return ApiKeyUtils.createPartialApiKey(this.f10529b);
    }

    public final String b() {
        return this.f10529b;
    }

    public final String c() {
        return this.a;
    }

    public boolean d() {
        return false;
    }

    public String e() {
        return this.a + Application.s("壘") + ApiKeyUtils.createPartialApiKey(this.f10529b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        R4 r4 = (R4) obj;
        String str = this.a;
        if (str == null ? r4.a != null : !str.equals(r4.a)) {
            return false;
        }
        String str2 = this.f10529b;
        String str3 = r4.f10529b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f10529b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return this.a + Application.s("壘") + this.f10529b;
    }
}
