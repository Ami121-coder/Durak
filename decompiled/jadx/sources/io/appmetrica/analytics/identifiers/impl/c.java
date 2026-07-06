package io.appmetrica.analytics.identifiers.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;

/* loaded from: classes4.dex */
public final class c {
    public final IdentifierStatus a;

    /* renamed from: b, reason: collision with root package name */
    public final a f9827b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9828c;

    public c(IdentifierStatus identifierStatus, a aVar, String str) {
        this.a = identifierStatus;
        this.f9827b = aVar;
        this.f9828c = str;
    }

    public /* synthetic */ c(IdentifierStatus identifierStatus, a aVar, String str, int i4) {
        this(identifierStatus, (i4 & 2) != 0 ? null : aVar, (i4 & 4) != 0 ? null : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && kotlin.jvm.internal.p.e(this.f9827b, cVar.f9827b) && kotlin.jvm.internal.p.e(this.f9828c, cVar.f9828c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        a aVar = this.f9827b;
        int hashCode2 = (hashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str = this.f9828c;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return Application.s("\uf643") + this.a + Application.s("\uf644") + this.f9827b + Application.s("\uf645") + this.f9828c + ')';
    }
}
