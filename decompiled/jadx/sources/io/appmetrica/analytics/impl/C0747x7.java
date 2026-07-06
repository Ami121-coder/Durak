package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.x7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0747x7 {
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12157b;

    public C0747x7(long j2, int i4) {
        this.a = j2;
        this.f12157b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0747x7)) {
            return false;
        }
        C0747x7 c0747x7 = (C0747x7) obj;
        return this.a == c0747x7.a && this.f12157b == c0747x7.f12157b;
    }

    public final int hashCode() {
        return this.f12157b + (androidx.privacysandbox.ads.adservices.topics.d.a(this.a) * 31);
    }

    public final String toString() {
        return Application.s("\ufdd0") + this.a + Application.s("\ufdd1") + this.f12157b + ')';
    }
}
