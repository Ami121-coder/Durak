package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.bd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0198bd {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10977b;

    public C0198bd(String str, boolean z4) {
        this.a = str;
        this.f10977b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0198bd)) {
            return false;
        }
        C0198bd c0198bd = (C0198bd) obj;
        return kotlin.jvm.internal.p.e(this.a, c0198bd.a) && this.f10977b == c0198bd.f10977b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        boolean z4 = this.f10977b;
        int i4 = z4;
        if (z4 != 0) {
            i4 = 1;
        }
        return hashCode + i4;
    }

    public final String toString() {
        return Application.s("\ufaec") + this.a + Application.s("\ufaed") + this.f10977b + ')';
    }
}
