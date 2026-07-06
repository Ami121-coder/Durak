package io.appmetrica.analytics.screenshot.impl;

import com.google.android.play.core.common.Application;
import java.util.List;

/* renamed from: io.appmetrica.analytics.screenshot.impl.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0824k {
    public final boolean a;

    /* renamed from: b, reason: collision with root package name */
    public final List f12474b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12475c;

    public C0824k(B b2) {
        this(b2.b(), b2.c(), b2.a());
    }

    public C0824k(boolean z4, List list, long j2) {
        this.a = z4;
        this.f12474b = list;
        this.f12475c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.p.e(C0824k.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException(Application.s("ﾤ"));
        }
        C0824k c0824k = (C0824k) obj;
        return this.a == c0824k.a && kotlin.jvm.internal.p.e(this.f12474b, c0824k.f12474b) && this.f12475c == c0824k.f12475c;
    }

    public final int hashCode() {
        return androidx.privacysandbox.ads.adservices.topics.d.a(this.f12475c) + ((this.f12474b.hashCode() + (androidx.privacysandbox.ads.adservices.topics.a.a(this.a) * 31)) * 31);
    }

    public final String toString() {
        return Application.s("ﾥ") + this.a + Application.s("ﾦ") + this.f12474b + Application.s("ﾧ") + this.f12475c + ')';
    }
}
