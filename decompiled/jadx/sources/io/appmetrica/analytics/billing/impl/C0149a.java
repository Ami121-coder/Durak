package io.appmetrica.analytics.billing.impl;

import com.google.android.play.core.common.Application;
import java.util.List;

/* renamed from: io.appmetrica.analytics.billing.impl.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0149a {
    public final List a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9567b;

    public C0149a(List list, boolean z4) {
        this.a = list;
        this.f9567b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0149a)) {
            return false;
        }
        C0149a c0149a = (C0149a) obj;
        return kotlin.jvm.internal.p.e(this.a, c0149a.a) && this.f9567b == c0149a.f9567b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        boolean z4 = this.f9567b;
        int i4 = z4;
        if (z4 != 0) {
            i4 = 1;
        }
        return hashCode + i4;
    }

    public final String toString() {
        return Application.s("\uf504") + this.a + Application.s("\uf505") + this.f9567b + ')';
    }
}
