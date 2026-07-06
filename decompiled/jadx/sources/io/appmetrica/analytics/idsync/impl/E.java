package io.appmetrica.analytics.idsync.impl;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public final class E {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9840b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9841c;

    public E(String str, long j2, int i4) {
        this.a = str;
        this.f9840b = j2;
        this.f9841c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e4 = (E) obj;
        return kotlin.jvm.internal.p.e(this.a, e4.a) && this.f9840b == e4.f9840b && this.f9841c == e4.f9841c;
    }

    public final int hashCode() {
        return A.a(this.f9841c) + ((androidx.privacysandbox.ads.adservices.topics.d.a(this.f9840b) + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return Application.s("\uf66f") + this.a + Application.s("\uf670") + this.f9840b + Application.s("\uf671") + z.b(this.f9841c) + ')';
    }
}
