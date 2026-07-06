package io.appmetrica.analytics.identifiers.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class a {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9825b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f9826c;

    public a(String str, String str2, Boolean bool) {
        this.a = str;
        this.f9825b = str2;
        this.f9826c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.p.e(this.a, aVar.a) && kotlin.jvm.internal.p.e(this.f9825b, aVar.f9825b) && kotlin.jvm.internal.p.e(this.f9826c, aVar.f9826c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.f9825b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f9826c;
        return hashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return Application.s("\uf640") + this.a + Application.s("\uf641") + this.f9825b + Application.s("\uf642") + this.f9826c + ')';
    }
}
