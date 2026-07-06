package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.screenshot.impl.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0827n {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final long f12482b;

    public C0827n(H h4) {
        this(h4.b(), h4.a());
    }

    public C0827n(boolean z4, long j2) {
        this.a = z4;
        this.f12482b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.p.e(C0827n.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("ﾱ"));
        }
        C0827n c0827n = (C0827n) obj;
        return this.a == c0827n.a && this.f12482b == c0827n.f12482b;
    }

    public final int hashCode() {
        return androidx.privacysandbox.ads.adservices.topics.d.a(this.f12482b) + (androidx.privacysandbox.ads.adservices.topics.a.a(this.a) * 31);
    }

    public final String toString() {
        return Application.s("ﾲ") + this.a + Application.s("ﾳ") + this.f12482b + ')';
    }
}
